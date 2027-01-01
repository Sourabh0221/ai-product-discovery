package com.ai_product_discovery.ai_product_discovery.service.Impl;

import com.ai_product_discovery.ai_product_discovery.dto.AssistantResponse;
import com.ai_product_discovery.ai_product_discovery.dto.ProductSearchRequest;
import com.ai_product_discovery.ai_product_discovery.service.AiChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.compaction.ChatModelSummarizer;
import org.springframework.ai.session.compaction.TurnCountTrigger;
import org.springframework.ai.session.compaction.WindowCompactionStrategy;
import org.springframework.ai.template.st.StTemplateRenderer;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
@RequiredArgsConstructor
public class AiChatServiceImpl implements AiChatService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;
    private final ProductFilterBuilder productFilterBuilder;
    private final SessionService sessionService;
    private final ChatModel chatModel;




    @Override
    public AssistantResponse chatWithProductDiscoveryAssistant(ProductSearchRequest productSearchRequest) {

        int topK = productSearchRequest.getTopK() != null ? productSearchRequest.getTopK() : 5;
        double threshold = productSearchRequest.getSimilarityThreshold() != null
                ? productSearchRequest.getSimilarityThreshold()
                : 0.5;

        Filter.Expression expression = productFilterBuilder.build(productSearchRequest);

        SearchRequest searchRequest = SearchRequest.builder()
                .topK(topK)
                .similarityThreshold(threshold)
                .filterExpression(expression)
                .build();


        PromptTemplate customPromptTemplate = PromptTemplate.builder()
                .renderer(StTemplateRenderer.builder().startDelimiterToken('<').endDelimiterToken('>').build())
                .template("""
                                 <query>
                        
                                 Context information is below.
                        
                        ---------------------
                        <question_answer_context>
                        ---------------------
                        
                        Given the context information and no prior knowledge, answer the query.
                        
                        Follow these rules:
                        
                        1. If the answer is not in the context, just say that you don't know.
                        2. Avoid statements like "Based on the context..." or "The provided information...".
                        """)
                .build();

        QuestionAnswerAdvisor advisor =
                QuestionAnswerAdvisor.builder(vectorStore)
                        .promptTemplate(customPromptTemplate)
                        .searchRequest(searchRequest)
                        .build();


        var sessionAdvisors = SessionAdvisors.builder(sessionService)
                .compaction(
                        new TurnCountTrigger(20),
                        WindowCompactionStrategy.builder()
                                .lastTurns(10)
                                .summarizer(
                                        ChatModelSummarizer.builder(chatModel)
                                                .overlapSize(2)
                                                .build()
                                )
                                .build()
                )
                .build();

        String sessionId = productSearchRequest.getSessionId() != null
                ? productSearchRequest.getSessionId()
                : UUID.randomUUID().toString();

        return this.chatClient.prompt()
                .options(OpenAiChatOptions.builder().model("qwen2.5:0.5b"))
                .system("You are a product discovery assistant. Answer the user's question " +
                        "using only the product information provided in the context. " +
                        "If the context does not contain relevant products, say so.")
                .user(productSearchRequest.getQuery())
                .advisors(advisor)
                .advisors(sessionAdvisors)
                .advisors(SessionAdvisors.session(sessionId))
                .call()
                .entity(AssistantResponse.class);



    }

}

package com.ai_product_discovery.ai_product_discovery.service.Impl;

import com.ai_product_discovery.ai_product_discovery.dto.ProductSearchRequest;
import com.ai_product_discovery.ai_product_discovery.service.AiChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AiChatServiceImpl implements AiChatService {

    private final ChatClient chatClient;
    private final VectorStore vectorStore;
    private final ProductFilterBuilder productFilterBuilder;


    @Override
    public String chatWithProductDiscoveryAssistant(ProductSearchRequest productSearchRequest) {

        int topK = productSearchRequest.getTopK() != null ? productSearchRequest.getTopK() : 5;
        double threshold = productSearchRequest.getSimilarityThreshold() != null
                ? productSearchRequest.getSimilarityThreshold()
                : 0.5;

        Filter.Expression expression = productFilterBuilder.build(productSearchRequest);

        QuestionAnswerAdvisor advisor =
                QuestionAnswerAdvisor.builder(vectorStore)
                        .searchRequest(SearchRequest.builder()
                                .topK(topK)
                                .similarityThreshold(threshold)
                                .filterExpression(expression)
                                .build())
                        .build();

        return this.chatClient.prompt()
                .options(OpenAiChatOptions.builder().model("qwen3:4b"))
                .system("You are a product discovery assistant. Answer the user's question " +
                        "using only the product information provided in the context. " +
                        "If the context does not contain relevant products, say so.")
                .user(productSearchRequest.getQuery())
                .advisors(advisor)
                .call()
                .content();
    }
}

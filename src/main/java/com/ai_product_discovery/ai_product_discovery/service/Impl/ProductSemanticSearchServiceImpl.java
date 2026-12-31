package com.ai_product_discovery.ai_product_discovery.service.Impl;

import com.ai_product_discovery.ai_product_discovery.dto.ProductCreationResponse;
import com.ai_product_discovery.ai_product_discovery.dto.ProductSearchRequest;
import com.ai_product_discovery.ai_product_discovery.dto.ProductSearchResponse;
import com.ai_product_discovery.ai_product_discovery.entity.Product;
import com.ai_product_discovery.ai_product_discovery.repository.ProductRepo;
import com.ai_product_discovery.ai_product_discovery.service.ProductSemanticSearchService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.ai.vectorstore.filter.converter.PrintFilterExpressionConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductSemanticSearchServiceImpl implements ProductSemanticSearchService {

    private final VectorStore vectorStore;

    private final ProductRepo productRepo;
    private final ModelMapper modelMapper;

    @Value("${app.search.topk:1}")
    private int topK;

    @Value("${app.search.similarityThreshold}")
    private double similarityThreshold;

    private final ProductFilterBuilder productFilterBuilder;

    @Override
    public ProductSearchResponse semanticSearch(ProductSearchRequest productSearchRequest) {


        int topKValue = productSearchRequest.getTopK()==null?topK: productSearchRequest.getTopK();
        double threshold = productSearchRequest.getSimilarityThreshold() != null
                ? productSearchRequest.getSimilarityThreshold()
                : similarityThreshold;

        Filter.Expression expression = productFilterBuilder.build(productSearchRequest);

        SearchRequest searchRequest = SearchRequest.builder()
                .topK(topKValue)
                .query(productSearchRequest.getQuery())
                .filterExpression(expression)
                .similarityThreshold(threshold)
                .build();

        List<Document> documentList = vectorStore.similaritySearch(searchRequest);

        List<Long> productIds = documentList.stream()
                .map(this::getproductId)
                .toList();

        Map<Long, Product> productMap = productRepo.findAllById(productIds).stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));
        List<Product> productList = productIds.stream()
                .map(productMap::get)
                .filter(Objects::nonNull)
                .toList();

        String appliedFilters = expression != null
                ? new PrintFilterExpressionConverter().convertExpression(expression)
                : "";



        return ProductSearchResponse
                .builder()
                .query(productSearchRequest.getQuery()).topK(topKValue)
                .similarityThreshold(threshold)
                .results(
                        productList.stream().map(
                                product -> modelMapper.map(product, ProductCreationResponse.class)
                        ).toList())
                .appliedFilters(appliedFilters)
                .build();
    }

    private long getproductId(Document document) {

        return Long.parseLong(document.getMetadata().get("id").toString());
    }


}

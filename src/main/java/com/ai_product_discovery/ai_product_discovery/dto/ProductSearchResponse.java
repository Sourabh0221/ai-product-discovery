package com.ai_product_discovery.ai_product_discovery.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductSearchResponse {

    private String query;
    private Integer topK;
    private Double similarityThreshold;
    private String appliedFilters;
    private List<ProductCreationResponse> results;
}

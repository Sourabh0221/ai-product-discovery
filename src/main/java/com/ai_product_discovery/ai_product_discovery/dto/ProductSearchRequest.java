package com.ai_product_discovery.ai_product_discovery.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductSearchRequest {

    private String query;
    private Integer topK;
    private String category;
    private String brand;
    private Double similarityThreshold;
    private String sessionId;
}

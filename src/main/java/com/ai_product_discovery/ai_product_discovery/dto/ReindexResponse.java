package com.ai_product_discovery.ai_product_discovery.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReindexResponse {

    private int totalProducts;
    private int indexedProducts;
    private int failedProducts;
}

package com.ai_product_discovery.ai_product_discovery.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductReference {

    private Long productId;
    private String brand;
    private String name;

}

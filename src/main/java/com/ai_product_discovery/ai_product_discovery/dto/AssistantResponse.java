package com.ai_product_discovery.ai_product_discovery.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AssistantResponse {

    private String message;
    private List<ProductReference> resultsUsed;

}

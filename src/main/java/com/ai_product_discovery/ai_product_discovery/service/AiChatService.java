package com.ai_product_discovery.ai_product_discovery.service;

import com.ai_product_discovery.ai_product_discovery.dto.AssistantResponse;
import com.ai_product_discovery.ai_product_discovery.dto.ProductSearchRequest;

public interface AiChatService {

    AssistantResponse chatWithProductDiscoveryAssistant(ProductSearchRequest productSearchRequest);

}

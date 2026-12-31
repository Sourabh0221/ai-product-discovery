package com.ai_product_discovery.ai_product_discovery.controllers;

import com.ai_product_discovery.ai_product_discovery.dto.AssistantResponse;
import com.ai_product_discovery.ai_product_discovery.dto.ProductSearchRequest;
import com.ai_product_discovery.ai_product_discovery.service.AiChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
public class chatController {

    private final AiChatService aiChatService;

    @PostMapping
    public ResponseEntity<AssistantResponse> chat(@RequestBody ProductSearchRequest productSearchRequest) {
        return ResponseEntity.ok(aiChatService.chatWithProductDiscoveryAssistant(productSearchRequest));
    }
}

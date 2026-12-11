package com.legalaid.portal.controller;

import com.legalaid.portal.dto.ApiResponse;
import com.legalaid.portal.dto.ChatbotMessageRequest;
import com.legalaid.portal.dto.ChatbotMessageResponse;
import com.legalaid.portal.service.ChatbotService;
import com.legalaid.portal.util.PortalConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chatbot")
@Tag(name = "Chatbot", description = "Rule-based legal awareness chatbot (not AI)")
public class ChatbotController {

    private final ChatbotService chatbotService;

    public ChatbotController(ChatbotService chatbotService) {
        this.chatbotService = chatbotService;
    }

    @PostMapping("/message")
    @Operation(summary = "Match user message against database intent keywords")
    public ResponseEntity<ApiResponse<ChatbotMessageResponse>> handleMessage(
        @Valid @RequestBody ChatbotMessageRequest request
    ) {
        ChatbotMessageResponse payload = chatbotService.processMessage(request.getMessage());
        return ResponseEntity.ok(ApiResponse.okWithDisclaimer(
            PortalConstants.CHATBOT_ENGINE_NOTE,
            PortalConstants.GENERAL_DISCLAIMER,
            payload
        ));
    }
}

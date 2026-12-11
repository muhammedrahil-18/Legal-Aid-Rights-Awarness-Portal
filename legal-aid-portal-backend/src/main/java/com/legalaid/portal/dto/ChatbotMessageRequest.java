package com.legalaid.portal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ChatbotMessageRequest {

    @NotBlank(message = "Message cannot be empty")
    @Size(max = 300, message = "Message must not exceed 300 characters")
    private String message;

    public ChatbotMessageRequest() {
    }

    public ChatbotMessageRequest(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

package com.legalaid.portal.service;

import com.legalaid.portal.dto.ChatbotIntentDto;
import com.legalaid.portal.dto.ChatbotIntentRequest;
import com.legalaid.portal.dto.ChatbotMessageResponse;
import java.util.List;

/**
 * Abstraction for the portal chatbot assistant.
 * Currently backed by a deterministic rule-based keyword matcher (NOT AI),
 * behind an interface so an NLP/AI implementation can be plugged in later.
 */
public interface ChatbotService {

    ChatbotMessageResponse processMessage(String rawMessage);

    List<ChatbotIntentDto> getAllIntents();

    ChatbotIntentDto createIntent(ChatbotIntentRequest request);

    ChatbotIntentDto updateIntent(Long id, ChatbotIntentRequest request);

    void deleteIntent(Long id);
}

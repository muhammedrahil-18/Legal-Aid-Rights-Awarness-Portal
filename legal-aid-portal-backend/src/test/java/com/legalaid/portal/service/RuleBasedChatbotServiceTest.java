package com.legalaid.portal.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import com.legalaid.portal.dto.ChatbotMessageResponse;
import com.legalaid.portal.entity.ChatbotIntent;
import com.legalaid.portal.repository.ChatbotIntentRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RuleBasedChatbotServiceTest {

    @Mock
    private ChatbotIntentRepository intentRepository;

    @InjectMocks
    private RuleBasedChatbotServiceImpl chatbotService;

    @Test
    void returnsMatchingIntentAndDisclaimer() {
        ChatbotIntent nalsaIntent = new ChatbotIntent();
        nalsaIntent.setIntentName("nalsa_kslsa");
        nalsaIntent.setKeywords("nalsa, 15100, helpline");
        nalsaIntent.setResponseText("NALSA toll-free helpline is 15100.");
        nalsaIntent.setRelatedLinkLabel("Visit NALSA");
        nalsaIntent.setRelatedLinkUrl("https://nalsa.gov.in/");
        nalsaIntent.setExternalLink(true);

        when(intentRepository.findAll()).thenReturn(List.of(nalsaIntent));

        ChatbotMessageResponse response = chatbotService.processMessage("What is <b>NALSA</b>?");

        assertThat(response.isFallback()).isFalse();
        assertThat(response.getIntentMatched()).isEqualTo("nalsa_kslsa");
        assertThat(response.getResponse()).contains("15100");
        assertThat(response.getDisclaimer()).contains("not professional legal advice");
        assertThat(response.getLinks()).hasSize(1);
    }

    @Test
    void returnsFallbackWithOfficialLinksWhenNoIntentMatches() {
        when(intentRepository.findAll()).thenReturn(List.of());

        ChatbotMessageResponse response = chatbotService.processMessage("Random unrelated sentence");

        assertThat(response.isFallback()).isTrue();
        assertThat(response.getIntentMatched()).isEqualTo("fallback");
        assertThat(response.getLinks()).isNotEmpty();
        assertThat(response.getDisclaimer()).contains("not professional legal advice");
    }
}

package com.legalaid.portal.service;

import com.legalaid.portal.dto.ChatbotIntentDto;
import com.legalaid.portal.dto.ChatbotIntentRequest;
import com.legalaid.portal.dto.ChatbotMessageResponse;
import com.legalaid.portal.dto.LinkDto;
import com.legalaid.portal.entity.ChatbotIntent;
import com.legalaid.portal.exception.DuplicateResourceException;
import com.legalaid.portal.exception.ResourceNotFoundException;
import com.legalaid.portal.repository.ChatbotIntentRepository;
import com.legalaid.portal.util.DtoMapper;
import com.legalaid.portal.util.InputSanitizerUtil;
import com.legalaid.portal.util.PortalConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Rule-based keyword matching chatbot service (NOT AI).
 */
@Service
public class RuleBasedChatbotServiceImpl implements ChatbotService {

    private final ChatbotIntentRepository intentRepository;

    public RuleBasedChatbotServiceImpl(ChatbotIntentRepository intentRepository) {
        this.intentRepository = intentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public ChatbotMessageResponse processMessage(String rawMessage) {
        String cleanMessage = InputSanitizerUtil.sanitizeText(rawMessage, 300);
        String lowerMsg = cleanMessage.toLowerCase(Locale.ROOT);

        List<ChatbotIntent> intents = intentRepository.findAll();
        ChatbotIntent bestMatch = null;
        int bestScore = 0;

        for (ChatbotIntent intent : intents) {
            int score = 0;
            List<String> phrases = DtoMapper.splitCommaList(intent.getKeywords());
            for (String phrase : phrases) {
                String p = phrase.toLowerCase(Locale.ROOT);
                if (!p.isBlank() && lowerMsg.contains(p)) {
                    score += p.split("\\s+").length + 1;
                }
            }
            if (score > bestScore) {
                bestScore = score;
                bestMatch = intent;
            }
        }

        ChatbotMessageResponse response = new ChatbotMessageResponse();
        response.setDisclaimer(PortalConstants.GENERAL_DISCLAIMER);

        if (bestMatch != null && bestScore > 0) {
            response.setFallback(false);
            response.setIntentMatched(bestMatch.getIntentName());
            response.setResponse(bestMatch.getResponseText());
            List<LinkDto> links = new ArrayList<>();
            if (bestMatch.getRelatedLinkUrl() != null && !bestMatch.getRelatedLinkUrl().isBlank()) {
                String label = bestMatch.getRelatedLinkLabel() != null && !bestMatch.getRelatedLinkLabel().isBlank()
                    ? bestMatch.getRelatedLinkLabel()
                    : "Learn More";
                links.add(new LinkDto(label, bestMatch.getRelatedLinkUrl(), bestMatch.isExternalLink()));
            }
            response.setLinks(links);
        } else {
            response.setFallback(true);
            response.setIntentMatched("fallback");
            response.setResponse(
                "I could not match your question to a predefined topic in our rule-based guide. "
                + "Try rephrasing with keywords such as 'NALSA', 'free legal aid', 'fundamental rights', "
                + "'consumer rights', or 'RTI', or consult the verified official resources below."
            );
            response.setLinks(PortalConstants.OFFICIAL_RESOURCES);
        }

        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatbotIntentDto> getAllIntents() {
        return intentRepository.findAll().stream()
            .map(DtoMapper::toChatbotIntentDto)
            .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ChatbotIntentDto createIntent(ChatbotIntentRequest request) {
        if (intentRepository.existsByIntentName(request.getIntentName())) {
            throw new DuplicateResourceException("Intent already exists: " + request.getIntentName());
        }
        ChatbotIntent intent = new ChatbotIntent();
        applyRequest(intent, request);
        return DtoMapper.toChatbotIntentDto(intentRepository.save(intent));
    }

    @Override
    @Transactional
    public ChatbotIntentDto updateIntent(Long id, ChatbotIntentRequest request) {
        ChatbotIntent existing = intentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Chatbot intent not found with id: " + id));
        if (!existing.getIntentName().equals(request.getIntentName())
            && intentRepository.existsByIntentName(request.getIntentName())) {
            throw new DuplicateResourceException("Intent already exists: " + request.getIntentName());
        }
        applyRequest(existing, request);
        return DtoMapper.toChatbotIntentDto(intentRepository.save(existing));
    }

    @Override
    @Transactional
    public void deleteIntent(Long id) {
        if (!intentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Chatbot intent not found with id: " + id);
        }
        intentRepository.deleteById(id);
    }

    private void applyRequest(ChatbotIntent intent, ChatbotIntentRequest req) {
        intent.setIntentName(req.getIntentName().trim());
        intent.setKeywords(req.getKeywords().trim());
        intent.setResponseText(req.getResponseText().trim());
        intent.setRelatedLinkLabel(req.getRelatedLinkLabel() != null ? req.getRelatedLinkLabel().trim() : null);
        intent.setRelatedLinkUrl(req.getRelatedLinkUrl() != null ? req.getRelatedLinkUrl().trim() : null);
        intent.setExternalLink(req.isExternalLink());
    }
}

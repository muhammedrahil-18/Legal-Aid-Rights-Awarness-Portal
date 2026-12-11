package com.legalaid.portal.util;

import com.legalaid.portal.dto.CategoryDto;
import com.legalaid.portal.dto.ChatbotIntentDto;
import com.legalaid.portal.dto.FaqDto;
import com.legalaid.portal.dto.LegalAidInfoDto;
import com.legalaid.portal.dto.QuizOptionDto;
import com.legalaid.portal.dto.QuizQuestionDto;
import com.legalaid.portal.dto.ResourceDto;
import com.legalaid.portal.dto.RightsTopicDto;
import com.legalaid.portal.entity.Category;
import com.legalaid.portal.entity.ChatbotIntent;
import com.legalaid.portal.entity.Faq;
import com.legalaid.portal.entity.LegalAidInfo;
import com.legalaid.portal.entity.QuizQuestion;
import com.legalaid.portal.entity.Resource;
import com.legalaid.portal.entity.RightsTopic;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Centralised mapper converting JPA entities to public/admin DTOs.
 */
public final class DtoMapper {

    private DtoMapper() {
    }

    public static CategoryDto toCategoryDto(Category cat) {
        CategoryDto dto = new CategoryDto();
        dto.setNumericId(cat.getId());
        dto.setId(cat.getSlug());
        dto.setSlug(cat.getSlug());
        dto.setName(cat.getName());
        dto.setShortDesc(cat.getDescription());
        dto.setIcon(cat.getIcon());
        dto.setArticleRange(cat.getArticleRange());
        return dto;
    }

    public static RightsTopicDto toRightsTopicDto(RightsTopic topic) {
        RightsTopicDto dto = new RightsTopicDto();
        dto.setNumericId(topic.getId());
        dto.setId(topic.getSlug());
        dto.setSlug(topic.getSlug());
        dto.setCategoryId(topic.getCategory().getSlug());
        dto.setCategoryName(topic.getCategory().getName());
        dto.setFeatured(topic.isFeatured());
        dto.setVerified(topic.isVerified());
        dto.setTitle(topic.getTitle());
        dto.setSummary(topic.getSummary());
        dto.setExplanation(topic.getSimpleExplanation());
        dto.setLegalProvision(topic.getLegalProvision());
        dto.setPracticalAwareness(splitLines(topic.getAwarenessInfo()));
        dto.setOfficialSourceName(topic.getOfficialSourceName());
        dto.setOfficialSourceUrl(topic.getSourceUrl());
        dto.setKeywords(splitCommaList(topic.getKeywords()));
        dto.setCreatedAt(topic.getCreatedAt());
        dto.setUpdatedAt(topic.getUpdatedAt());
        return dto;
    }

    public static LegalAidInfoDto toLegalAidInfoDto(LegalAidInfo info) {
        LegalAidInfoDto dto = new LegalAidInfoDto();
        dto.setId(info.getId());
        dto.setTitle(info.getTitle());
        dto.setContent(info.getContent());
        dto.setSectionType(info.getSectionType());
        dto.setDisplayOrder(info.getDisplayOrder());
        dto.setSourceUrl(info.getSourceUrl());
        dto.setVerified(info.isVerified());
        return dto;
    }

    public static ResourceDto toResourceDto(Resource res) {
        ResourceDto dto = new ResourceDto();
        dto.setId(res.getId());
        dto.setOrganisationName(res.getOrganisationName());
        dto.setDescription(res.getDescription());
        dto.setWebsiteUrl(res.getWebsiteUrl());
        dto.setContactDetails(res.getContactDetails());
        dto.setResourceType(res.getResourceType());
        dto.setCategoryLabel(res.getCategoryLabel());
        dto.setVerified(res.isVerified());
        return dto;
    }

    public static FaqDto toFaqDto(Faq faq) {
        FaqDto dto = new FaqDto();
        dto.setId(faq.getId());
        dto.setQuestion(faq.getQuestion());
        dto.setAnswer(splitLines(faq.getAnswer()));
        dto.setCategory(faq.getCategory());
        dto.setCategoryLabel(faq.getCategoryLabel());
        dto.setFeatured(faq.isFeatured());
        dto.setDisplayOrder(faq.getDisplayOrder());
        return dto;
    }

    public static ChatbotIntentDto toChatbotIntentDto(ChatbotIntent intent) {
        ChatbotIntentDto dto = new ChatbotIntentDto();
        dto.setId(intent.getId());
        dto.setIntentName(intent.getIntentName());
        dto.setKeywords(intent.getKeywords());
        dto.setResponseText(intent.getResponseText());
        dto.setRelatedLinkLabel(intent.getRelatedLinkLabel());
        dto.setRelatedLinkUrl(intent.getRelatedLinkUrl());
        dto.setExternalLink(intent.isExternalLink());
        return dto;
    }

    public static QuizQuestionDto toQuizQuestionDto(QuizQuestion q) {
        QuizQuestionDto dto = new QuizQuestionDto();
        dto.setId(q.getId());
        dto.setQuestion(q.getQuestion());
        dto.setCategory(q.getCategory());
        dto.setOptions(q.getOptions().stream()
            .map(opt -> new QuizOptionDto(opt.getId(), opt.getOptionText()))
            .collect(Collectors.toList()));
        return dto;
    }

    public static List<String> splitLines(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        return Arrays.stream(text.split("\\r?\\n"))
            .map(String::trim)
            .filter(s -> !s.isEmpty())
            .collect(Collectors.toList());
    }

    public static List<String> splitCommaList(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        return Arrays.stream(text.split(","))
            .map(String::trim)
            .filter(s -> !s.isEmpty())
            .collect(Collectors.toList());
    }
}

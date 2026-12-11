package com.legalaid.portal.service;

import com.legalaid.portal.dto.SearchResponseDto;
import com.legalaid.portal.dto.SearchResultItemDto;
import com.legalaid.portal.entity.Category;
import com.legalaid.portal.entity.Faq;
import com.legalaid.portal.entity.LegalAidInfo;
import com.legalaid.portal.entity.Resource;
import com.legalaid.portal.entity.RightsTopic;
import com.legalaid.portal.entity.SearchLog;
import com.legalaid.portal.repository.CategoryRepository;
import com.legalaid.portal.repository.FaqRepository;
import com.legalaid.portal.repository.LegalAidInfoRepository;
import com.legalaid.portal.repository.ResourceRepository;
import com.legalaid.portal.repository.RightsTopicRepository;
import com.legalaid.portal.repository.SearchLogRepository;
import com.legalaid.portal.util.InputSanitizerUtil;
import com.legalaid.portal.util.KeywordMatcherUtil;
import com.legalaid.portal.util.PortalConstants;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Keyword-based search implementation (NOT AI).
 * Supports natural-language queries by stripping stop words and extracting keywords,
 * querying MySQL FULLTEXT indexes (or JPA parameterized queries in H2 test mode),
 * ranking results by keyword relevance, and logging anonymous search metrics.
 */
@Service
public class KeywordSearchServiceImpl implements SearchService {

    private final RightsTopicRepository rightsTopicRepository;
    private final CategoryRepository categoryRepository;
    private final LegalAidInfoRepository legalAidInfoRepository;
    private final ResourceRepository resourceRepository;
    private final FaqRepository faqRepository;
    private final SearchLogRepository searchLogRepository;

    @Value("${app.search.fulltext-enabled:true}")
    private boolean fulltextEnabled;

    public KeywordSearchServiceImpl(
        RightsTopicRepository rightsTopicRepository,
        CategoryRepository categoryRepository,
        LegalAidInfoRepository legalAidInfoRepository,
        ResourceRepository resourceRepository,
        FaqRepository faqRepository,
        SearchLogRepository searchLogRepository
    ) {
        this.rightsTopicRepository = rightsTopicRepository;
        this.categoryRepository = categoryRepository;
        this.legalAidInfoRepository = legalAidInfoRepository;
        this.resourceRepository = resourceRepository;
        this.faqRepository = faqRepository;
        this.searchLogRepository = searchLogRepository;
    }

    @Override
    @Transactional
    public SearchResponseDto search(String rawQuery) {
        String cleanQuery = InputSanitizerUtil.sanitizeText(rawQuery, 200);
        List<String> keywords = KeywordMatcherUtil.extractKeywords(cleanQuery);

        List<SearchResultItemDto> rightsResults = searchRights(cleanQuery, keywords);
        List<SearchResultItemDto> categoryResults = searchCategories(cleanQuery, keywords);
        List<SearchResultItemDto> legalAidResults = searchLegalAid(cleanQuery, keywords);
        List<SearchResultItemDto> resourceResults = searchResources(cleanQuery, keywords);
        List<SearchResultItemDto> faqResults = searchFaqs(cleanQuery, keywords);

        int total = rightsResults.size() + categoryResults.size() + legalAidResults.size()
            + resourceResults.size() + faqResults.size();

        // Store strictly anonymous search log (query + resultCount + timestamp only)
        if (!cleanQuery.isBlank()) {
            searchLogRepository.save(new SearchLog(cleanQuery, total));
        }

        SearchResponseDto response = new SearchResponseDto();
        response.setQuery(cleanQuery);
        response.setExtractedKeywords(keywords);
        response.setTotalResults(total);
        response.setSearchEngineNote(PortalConstants.SEARCH_ENGINE_NOTE);
        response.setDisclaimer(PortalConstants.GENERAL_DISCLAIMER);
        response.setRights(rightsResults);
        response.setCategories(categoryResults);
        response.setLegalAid(legalAidResults);
        response.setResources(resourceResults);
        response.setFaqs(faqResults);
        response.setOfficialResources(PortalConstants.OFFICIAL_RESOURCES);

        if (total == 0) {
            response.setHelpfulMessage(
                "No matching portal topics were found for \"" + cleanQuery + "\". "
                + "Try broader keywords such as 'Fundamental Rights', 'NALSA', 'Consumer', or 'RTI', "
                + "or consult the official government portals listed below."
            );
        } else {
            response.setHelpfulMessage("Found " + total + " matching informational item(s) across the portal.");
        }
        return response;
    }

    private List<SearchResultItemDto> searchRights(String rawQuery, List<String> keywords) {
        if (keywords.isEmpty()) {
            return List.of();
        }
        Map<Long, RightsTopic> unique = new LinkedHashMap<>();
        if (fulltextEnabled) {
            String ftQuery = KeywordMatcherUtil.toMySqlBooleanQuery(keywords);
            if (!ftQuery.isBlank()) {
                for (RightsTopic t : rightsTopicRepository.fullTextSearch(ftQuery)) {
                    unique.put(t.getId(), t);
                }
            }
        }
        for (String kw : keywords) {
            for (RightsTopic t : rightsTopicRepository.searchByKeyword(kw)) {
                unique.putIfAbsent(t.getId(), t);
            }
        }

        return unique.values().stream()
            .map(t -> {
                int score = KeywordMatcherUtil.scoreText(
                    rawQuery,
                    keywords,
                    t.getTitle() + " " + (t.getKeywords() != null ? t.getKeywords() : ""),
                    t.getSummary() + " " + t.getLegalProvision() + " " + t.getSimpleExplanation()
                );
                return new SearchResultItemDto(
                    "Legal Right",
                    t.getTitle(),
                    t.getSummary(),
                    "rights.html?topic=" + t.getSlug(),
                    t.getSlug(),
                    score
                );
            })
            .filter(item -> item.getRelevanceScore() > 0)
            .sorted(Comparator.comparingInt(SearchResultItemDto::getRelevanceScore).reversed())
            .limit(8)
            .collect(Collectors.toList());
    }

    private List<SearchResultItemDto> searchCategories(String rawQuery, List<String> keywords) {
        if (keywords.isEmpty()) {
            return List.of();
        }
        Map<Long, Category> unique = new LinkedHashMap<>();
        if (fulltextEnabled) {
            String ftQuery = KeywordMatcherUtil.toMySqlBooleanQuery(keywords);
            if (!ftQuery.isBlank()) {
                for (Category c : categoryRepository.fullTextSearch(ftQuery)) {
                    unique.put(c.getId(), c);
                }
            }
        }
        for (String kw : keywords) {
            for (Category c : categoryRepository.searchByKeyword(kw)) {
                unique.putIfAbsent(c.getId(), c);
            }
        }

        return unique.values().stream()
            .map(c -> {
                int score = KeywordMatcherUtil.scoreText(rawQuery, keywords, c.getName(), c.getDescription());
                return new SearchResultItemDto(
                    "Category",
                    c.getName(),
                    c.getDescription(),
                    "rights.html?category=" + c.getSlug(),
                    c.getSlug(),
                    score
                );
            })
            .filter(item -> item.getRelevanceScore() > 0)
            .sorted(Comparator.comparingInt(SearchResultItemDto::getRelevanceScore).reversed())
            .limit(5)
            .collect(Collectors.toList());
    }

    private List<SearchResultItemDto> searchLegalAid(String rawQuery, List<String> keywords) {
        if (keywords.isEmpty()) {
            return List.of();
        }
        Map<Long, LegalAidInfo> unique = new LinkedHashMap<>();
        if (fulltextEnabled) {
            String ftQuery = KeywordMatcherUtil.toMySqlBooleanQuery(keywords);
            if (!ftQuery.isBlank()) {
                for (LegalAidInfo l : legalAidInfoRepository.fullTextSearch(ftQuery)) {
                    unique.put(l.getId(), l);
                }
            }
        }
        for (String kw : keywords) {
            for (LegalAidInfo l : legalAidInfoRepository.searchByKeyword(kw)) {
                unique.putIfAbsent(l.getId(), l);
            }
        }

        return unique.values().stream()
            .map(l -> {
                int score = KeywordMatcherUtil.scoreText(rawQuery, keywords, l.getTitle(), l.getContent());
                String snippet = l.getContent().length() > 180
                    ? l.getContent().substring(0, 177) + "..."
                    : l.getContent();
                return new SearchResultItemDto(
                    "Free Legal Aid",
                    l.getTitle(),
                    snippet,
                    "legal-aid.html",
                    "legal-aid-" + l.getId(),
                    score
                );
            })
            .filter(item -> item.getRelevanceScore() > 0)
            .sorted(Comparator.comparingInt(SearchResultItemDto::getRelevanceScore).reversed())
            .limit(5)
            .collect(Collectors.toList());
    }

    private List<SearchResultItemDto> searchResources(String rawQuery, List<String> keywords) {
        if (keywords.isEmpty()) {
            return List.of();
        }
        Map<Long, Resource> unique = new LinkedHashMap<>();
        if (fulltextEnabled) {
            String ftQuery = KeywordMatcherUtil.toMySqlBooleanQuery(keywords);
            if (!ftQuery.isBlank()) {
                for (Resource r : resourceRepository.fullTextSearch(ftQuery)) {
                    unique.put(r.getId(), r);
                }
            }
        }
        for (String kw : keywords) {
            for (Resource r : resourceRepository.searchByKeyword(kw)) {
                unique.putIfAbsent(r.getId(), r);
            }
        }

        return unique.values().stream()
            .map(r -> {
                int score = KeywordMatcherUtil.scoreText(rawQuery, keywords, r.getOrganisationName(), r.getDescription());
                return new SearchResultItemDto(
                    "Official Resource",
                    r.getOrganisationName(),
                    r.getDescription(),
                    "resources.html",
                    "resource-" + r.getId(),
                    score
                );
            })
            .filter(item -> item.getRelevanceScore() > 0)
            .sorted(Comparator.comparingInt(SearchResultItemDto::getRelevanceScore).reversed())
            .limit(5)
            .collect(Collectors.toList());
    }

    private List<SearchResultItemDto> searchFaqs(String rawQuery, List<String> keywords) {
        if (keywords.isEmpty()) {
            return List.of();
        }
        Map<Long, Faq> unique = new LinkedHashMap<>();
        if (fulltextEnabled) {
            String ftQuery = KeywordMatcherUtil.toMySqlBooleanQuery(keywords);
            if (!ftQuery.isBlank()) {
                for (Faq f : faqRepository.fullTextSearch(ftQuery)) {
                    unique.put(f.getId(), f);
                }
            }
        }
        for (String kw : keywords) {
            for (Faq f : faqRepository.searchByKeyword(kw)) {
                unique.putIfAbsent(f.getId(), f);
            }
        }

        return unique.values().stream()
            .map(f -> {
                int score = KeywordMatcherUtil.scoreText(rawQuery, keywords, f.getQuestion(), f.getAnswer());
                String snippet = f.getAnswer().length() > 180
                    ? f.getAnswer().substring(0, 177) + "..."
                    : f.getAnswer();
                return new SearchResultItemDto(
                    "FAQ",
                    f.getQuestion(),
                    snippet,
                    "faq.html",
                    "faq-" + f.getId(),
                    score
                );
            })
            .filter(item -> item.getRelevanceScore() > 0)
            .sorted(Comparator.comparingInt(SearchResultItemDto::getRelevanceScore).reversed())
            .limit(5)
            .collect(Collectors.toList());
    }
}

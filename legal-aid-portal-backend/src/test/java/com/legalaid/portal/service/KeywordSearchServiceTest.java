package com.legalaid.portal.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.legalaid.portal.dto.SearchResponseDto;
import com.legalaid.portal.entity.Category;
import com.legalaid.portal.entity.RightsTopic;
import com.legalaid.portal.entity.SearchLog;
import com.legalaid.portal.repository.*;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

@ExtendWith(MockitoExtension.class)
class KeywordSearchServiceTest {

    @Mock private RightsTopicRepository rightsTopicRepository;
    @Mock private CategoryRepository categoryRepository;
    @Mock private LegalAidInfoRepository legalAidInfoRepository;
    @Mock private ResourceRepository resourceRepository;
    @Mock private FaqRepository faqRepository;
    @Mock private SearchLogRepository searchLogRepository;

    @InjectMocks
    private KeywordSearchServiceImpl searchService;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(searchService, "fulltextEnabled", false);
    }

    @Test
    void searchExtractsKeywordsAndReturnsMatchingRights() {
        Category cat = new Category();
        cat.setId(1L);
        cat.setName("Fundamental Rights");
        cat.setSlug("fundamental-rights");

        RightsTopic topic = new RightsTopic();
        topic.setId(10L);
        topic.setCategory(cat);
        topic.setTitle("Right to Equality & Non-Discrimination");
        topic.setSlug("fr-equality");
        topic.setSummary("Equality before the law under Articles 14 to 18.");
        topic.setSimpleExplanation("Prohibits unlawful discrimination.");
        topic.setLegalProvision("Articles 14-18");
        topic.setKeywords("equality, fundamental rights");

        when(rightsTopicRepository.searchByKeyword("fundamental")).thenReturn(List.of(topic));
        when(rightsTopicRepository.searchByKeyword("rights")).thenReturn(List.of(topic));
        when(categoryRepository.searchByKeyword(anyString())).thenReturn(List.of());
        when(legalAidInfoRepository.searchByKeyword(anyString())).thenReturn(List.of());
        when(resourceRepository.searchByKeyword(anyString())).thenReturn(List.of());
        when(faqRepository.searchByKeyword(anyString())).thenReturn(List.of());

        SearchResponseDto result = searchService.search("What are my fundamental rights?");

        assertThat(result.getExtractedKeywords()).containsExactly("fundamental", "rights");
        assertThat(result.getRights()).hasSize(1);
        assertThat(result.getRights().get(0).getTitle()).contains("Equality");
        assertThat(result.getDisclaimer()).contains("not professional legal advice");
        verify(searchLogRepository).save(any(SearchLog.class));
    }

    @Test
    void searchWithNoMatchesReturnsHelpfulMessageAndOfficialLinks() {
        when(rightsTopicRepository.searchByKeyword(anyString())).thenReturn(List.of());
        when(categoryRepository.searchByKeyword(anyString())).thenReturn(List.of());
        when(legalAidInfoRepository.searchByKeyword(anyString())).thenReturn(List.of());
        when(resourceRepository.searchByKeyword(anyString())).thenReturn(List.of());
        when(faqRepository.searchByKeyword(anyString())).thenReturn(List.of());

        SearchResponseDto result = searchService.search("unknownqueryxyz");

        assertThat(result.getTotalResults()).isZero();
        assertThat(result.getHelpfulMessage()).contains("No matching portal topics");
        assertThat(result.getOfficialResources()).isNotEmpty();
        assertThat(result.getDisclaimer()).contains("not professional legal advice");
    }
}

package com.legalaid.portal.service;

import com.legalaid.portal.dto.FaqDto;
import com.legalaid.portal.dto.FaqRequest;
import com.legalaid.portal.dto.PagedResponse;
import com.legalaid.portal.entity.Faq;
import com.legalaid.portal.exception.ResourceNotFoundException;
import com.legalaid.portal.repository.FaqRepository;
import com.legalaid.portal.util.DtoMapper;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FaqService {

    private final FaqRepository faqRepository;

    public FaqService(FaqRepository faqRepository) {
        this.faqRepository = faqRepository;
    }

    @Transactional(readOnly = true)
    public PagedResponse<FaqDto> getFaqs(String category, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        Page<Faq> pageData;
        if (category != null && !category.isBlank() && !"all".equalsIgnoreCase(category)) {
            pageData = faqRepository.findByCategoryIgnoreCaseOrderByDisplayOrderAscIdAsc(category.trim(), pageable);
        } else {
            pageData = faqRepository.findAllByOrderByDisplayOrderAscIdAsc(pageable);
        }
        List<FaqDto> items = pageData.getContent().stream()
            .map(DtoMapper::toFaqDto)
            .collect(Collectors.toList());
        return PagedResponse.fromPage(pageData, items);
    }

    @Transactional
    public FaqDto createFaq(FaqRequest request) {
        Faq faq = new Faq();
        applyRequest(faq, request);
        return DtoMapper.toFaqDto(faqRepository.save(faq));
    }

    @Transactional
    public FaqDto updateFaq(Long id, FaqRequest request) {
        Faq existing = faqRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("FAQ not found with id: " + id));
        applyRequest(existing, request);
        return DtoMapper.toFaqDto(faqRepository.save(existing));
    }

    @Transactional
    public void deleteFaq(Long id) {
        if (!faqRepository.existsById(id)) {
            throw new ResourceNotFoundException("FAQ not found with id: " + id);
        }
        faqRepository.deleteById(id);
    }

    private void applyRequest(Faq faq, FaqRequest req) {
        faq.setQuestion(req.getQuestion().trim());
        faq.setAnswer(req.getAnswer().trim());
        faq.setCategory(req.getCategory().trim());
        faq.setCategoryLabel(req.getCategoryLabel() != null ? req.getCategoryLabel().trim() : null);
        faq.setFeatured(req.isFeatured());
        faq.setDisplayOrder(req.getDisplayOrder());
    }
}

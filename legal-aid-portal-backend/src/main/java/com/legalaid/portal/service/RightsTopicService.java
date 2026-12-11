package com.legalaid.portal.service;

import com.legalaid.portal.dto.PagedResponse;
import com.legalaid.portal.dto.RightsTopicDto;
import com.legalaid.portal.dto.RightsTopicRequest;
import com.legalaid.portal.entity.Category;
import com.legalaid.portal.entity.RightsTopic;
import com.legalaid.portal.exception.DuplicateResourceException;
import com.legalaid.portal.exception.ResourceNotFoundException;
import com.legalaid.portal.repository.CategoryRepository;
import com.legalaid.portal.repository.RightsTopicRepository;
import com.legalaid.portal.util.DtoMapper;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RightsTopicService {

    private final RightsTopicRepository rightsTopicRepository;
    private final CategoryRepository categoryRepository;

    public RightsTopicService(RightsTopicRepository rightsTopicRepository, CategoryRepository categoryRepository) {
        this.rightsTopicRepository = rightsTopicRepository;
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
    public PagedResponse<RightsTopicDto> getRightsTopics(String categorySlug, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<RightsTopic> pageData;
        if (categorySlug != null && !categorySlug.isBlank() && !"all".equalsIgnoreCase(categorySlug)) {
            pageData = rightsTopicRepository.findByCategorySlug(categorySlug.trim(), pageable);
        } else {
            pageData = rightsTopicRepository.findAll(pageable);
        }
        List<RightsTopicDto> items = pageData.getContent().stream()
            .map(DtoMapper::toRightsTopicDto)
            .collect(Collectors.toList());
        return PagedResponse.fromPage(pageData, items);
    }

    @Transactional(readOnly = true)
    public RightsTopicDto getBySlug(String slug) {
        RightsTopic topic = rightsTopicRepository.findBySlug(slug)
            .orElseThrow(() -> new ResourceNotFoundException("Rights topic not found: " + slug));
        return DtoMapper.toRightsTopicDto(topic);
    }

    @Transactional
    public RightsTopicDto createRightsTopic(RightsTopicRequest request) {
        if (rightsTopicRepository.existsBySlug(request.getSlug())) {
            throw new DuplicateResourceException("Rights topic slug already exists: " + request.getSlug());
        }
        Category category = categoryRepository.findById(request.getCategoryId())
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + request.getCategoryId()));

        RightsTopic topic = new RightsTopic();
        applyRequest(topic, request, category);
        return DtoMapper.toRightsTopicDto(rightsTopicRepository.save(topic));
    }

    @Transactional
    public RightsTopicDto updateRightsTopic(Long id, RightsTopicRequest request) {
        RightsTopic existing = rightsTopicRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Rights topic not found with id: " + id));

        if (!existing.getSlug().equals(request.getSlug()) && rightsTopicRepository.existsBySlug(request.getSlug())) {
            throw new DuplicateResourceException("Rights topic slug already exists: " + request.getSlug());
        }
        Category category = categoryRepository.findById(request.getCategoryId())
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + request.getCategoryId()));

        applyRequest(existing, request, category);
        return DtoMapper.toRightsTopicDto(rightsTopicRepository.save(existing));
    }

    @Transactional
    public void deleteRightsTopic(Long id) {
        if (!rightsTopicRepository.existsById(id)) {
            throw new ResourceNotFoundException("Rights topic not found with id: " + id);
        }
        rightsTopicRepository.deleteById(id);
    }

    private void applyRequest(RightsTopic topic, RightsTopicRequest req, Category category) {
        topic.setCategory(category);
        topic.setTitle(req.getTitle().trim());
        topic.setSlug(req.getSlug().trim());
        topic.setSummary(req.getSummary().trim());
        topic.setSimpleExplanation(req.getSimpleExplanation().trim());
        topic.setLegalProvision(req.getLegalProvision().trim());
        topic.setAwarenessInfo(String.join("\n", req.getPracticalAwareness()));
        topic.setOfficialSourceName(req.getOfficialSourceName() != null ? req.getOfficialSourceName().trim() : null);
        String sourceUrl = req.getSourceUrl() != null && !req.getSourceUrl().isBlank() ? req.getSourceUrl().trim() : null;
        topic.setSourceUrl(sourceUrl);
        // Only allow verified=true when an official source URL is provided
        topic.setVerified(req.isVerified() && sourceUrl != null);
        topic.setFeatured(req.isFeatured());
        if (req.getKeywords() != null && !req.getKeywords().isEmpty()) {
            topic.setKeywords(String.join(", ", req.getKeywords()));
        } else {
            topic.setKeywords("");
        }
    }
}

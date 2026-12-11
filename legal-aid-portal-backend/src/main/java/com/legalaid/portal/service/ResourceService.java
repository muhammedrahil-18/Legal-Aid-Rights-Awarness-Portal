package com.legalaid.portal.service;

import com.legalaid.portal.dto.PagedResponse;
import com.legalaid.portal.dto.ResourceDto;
import com.legalaid.portal.dto.ResourceRequest;
import com.legalaid.portal.entity.Resource;
import com.legalaid.portal.exception.ResourceNotFoundException;
import com.legalaid.portal.repository.ResourceRepository;
import com.legalaid.portal.util.DtoMapper;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ResourceService {

    private final ResourceRepository resourceRepository;

    public ResourceService(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    @Transactional(readOnly = true)
    public PagedResponse<ResourceDto> getResources(String type, int page, int size) {
        PageRequest pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<Resource> pageData;
        if (type != null && !type.isBlank() && !"all".equalsIgnoreCase(type)) {
            pageData = resourceRepository.findByResourceTypeIgnoreCase(type.trim(), pageable);
        } else {
            pageData = resourceRepository.findAll(pageable);
        }
        List<ResourceDto> items = pageData.getContent().stream()
            .map(DtoMapper::toResourceDto)
            .collect(Collectors.toList());
        return PagedResponse.fromPage(pageData, items);
    }

    @Transactional
    public ResourceDto createResource(ResourceRequest request) {
        Resource resource = new Resource();
        applyRequest(resource, request);
        return DtoMapper.toResourceDto(resourceRepository.save(resource));
    }

    @Transactional
    public ResourceDto updateResource(Long id, ResourceRequest request) {
        Resource existing = resourceRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Resource not found with id: " + id));
        applyRequest(existing, request);
        return DtoMapper.toResourceDto(resourceRepository.save(existing));
    }

    @Transactional
    public void deleteResource(Long id) {
        if (!resourceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Resource not found with id: " + id);
        }
        resourceRepository.deleteById(id);
    }

    private void applyRequest(Resource resource, ResourceRequest req) {
        resource.setOrganisationName(req.getOrganisationName().trim());
        resource.setDescription(req.getDescription().trim());
        resource.setWebsiteUrl(req.getWebsiteUrl().trim());
        String contact = req.getContactDetails() != null && !req.getContactDetails().isBlank()
            ? req.getContactDetails().trim()
            : null;
        resource.setContactDetails(contact);
        resource.setResourceType(req.getResourceType().trim());
        resource.setCategoryLabel(req.getCategoryLabel() != null ? req.getCategoryLabel().trim() : null);
        // Verified only when an official website URL is present
        resource.setVerified(req.isVerified() && !resource.getWebsiteUrl().isBlank());
    }
}

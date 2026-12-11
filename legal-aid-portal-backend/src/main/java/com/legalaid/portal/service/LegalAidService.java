package com.legalaid.portal.service;

import com.legalaid.portal.dto.LegalAidInfoDto;
import com.legalaid.portal.dto.LegalAidInfoRequest;
import com.legalaid.portal.dto.LegalAidPageDto;
import com.legalaid.portal.dto.ResourceDto;
import com.legalaid.portal.entity.LegalAidInfo;
import com.legalaid.portal.exception.ResourceNotFoundException;
import com.legalaid.portal.repository.LegalAidInfoRepository;
import com.legalaid.portal.repository.ResourceRepository;
import com.legalaid.portal.util.DtoMapper;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LegalAidService {

    private final LegalAidInfoRepository legalAidInfoRepository;
    private final ResourceRepository resourceRepository;

    public LegalAidService(LegalAidInfoRepository legalAidInfoRepository, ResourceRepository resourceRepository) {
        this.legalAidInfoRepository = legalAidInfoRepository;
        this.resourceRepository = resourceRepository;
    }

    @Transactional(readOnly = true)
    public LegalAidPageDto getLegalAidOverview() {
        List<LegalAidInfoDto> all = legalAidInfoRepository.findAllByOrderByDisplayOrderAscIdAsc()
            .stream()
            .map(DtoMapper::toLegalAidInfoDto)
            .collect(Collectors.toList());

        LegalAidPageDto pageDto = new LegalAidPageDto();
        pageDto.setAllSections(all);
        pageDto.setOverviewSections(all.stream()
            .filter(i -> "what is".equalsIgnoreCase(i.getSectionType()) || "why important".equalsIgnoreCase(i.getSectionType()))
            .collect(Collectors.toList()));
        pageDto.setServicesCovered(all.stream()
            .filter(i -> "service covered".equalsIgnoreCase(i.getSectionType()))
            .map(LegalAidInfoDto::getContent)
            .collect(Collectors.toList()));
        pageDto.setEligibilitySection12(all.stream()
            .filter(i -> "eligibility".equalsIgnoreCase(i.getSectionType()))
            .collect(Collectors.toList()));
        pageDto.setApplicationSteps(all.stream()
            .filter(i -> "how to apply".equalsIgnoreCase(i.getSectionType()))
            .collect(Collectors.toList()));

        List<ResourceDto> authorities = resourceRepository
            .findByResourceTypeInIgnoreCase(List.of("national", "state"))
            .stream()
            .map(DtoMapper::toResourceDto)
            .collect(Collectors.toList());
        pageDto.setAuthorities(authorities);
        return pageDto;
    }

    @Transactional
    public LegalAidInfoDto createLegalAidInfo(LegalAidInfoRequest request) {
        LegalAidInfo info = new LegalAidInfo();
        applyRequest(info, request);
        return DtoMapper.toLegalAidInfoDto(legalAidInfoRepository.save(info));
    }

    @Transactional
    public LegalAidInfoDto updateLegalAidInfo(Long id, LegalAidInfoRequest request) {
        LegalAidInfo existing = legalAidInfoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Legal aid entry not found with id: " + id));
        applyRequest(existing, request);
        return DtoMapper.toLegalAidInfoDto(legalAidInfoRepository.save(existing));
    }

    @Transactional
    public void deleteLegalAidInfo(Long id) {
        if (!legalAidInfoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Legal aid entry not found with id: " + id);
        }
        legalAidInfoRepository.deleteById(id);
    }

    private void applyRequest(LegalAidInfo info, LegalAidInfoRequest req) {
        info.setTitle(req.getTitle().trim());
        info.setContent(req.getContent().trim());
        info.setSectionType(req.getSectionType().trim());
        info.setDisplayOrder(req.getDisplayOrder());
        String sourceUrl = req.getSourceUrl() != null && !req.getSourceUrl().isBlank() ? req.getSourceUrl().trim() : null;
        info.setSourceUrl(sourceUrl);
        info.setVerified(req.isVerified() && sourceUrl != null);
    }
}

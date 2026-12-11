package com.legalaid.portal.dto;

import java.util.List;

/**
 * Aggregated payload for GET /api/legal-aid matching the sections displayed on legal-aid.html.
 */
public class LegalAidPageDto {

    private List<LegalAidInfoDto> allSections;
    private List<LegalAidInfoDto> overviewSections;
    private List<String> servicesCovered;
    private List<LegalAidInfoDto> eligibilitySection12;
    private List<LegalAidInfoDto> applicationSteps;
    private List<ResourceDto> authorities;

    public LegalAidPageDto() {
    }

    public List<LegalAidInfoDto> getAllSections() {
        return allSections;
    }

    public void setAllSections(List<LegalAidInfoDto> allSections) {
        this.allSections = allSections;
    }

    public List<LegalAidInfoDto> getOverviewSections() {
        return overviewSections;
    }

    public void setOverviewSections(List<LegalAidInfoDto> overviewSections) {
        this.overviewSections = overviewSections;
    }

    public List<String> getServicesCovered() {
        return servicesCovered;
    }

    public void setServicesCovered(List<String> servicesCovered) {
        this.servicesCovered = servicesCovered;
    }

    public List<LegalAidInfoDto> getEligibilitySection12() {
        return eligibilitySection12;
    }

    public void setEligibilitySection12(List<LegalAidInfoDto> eligibilitySection12) {
        this.eligibilitySection12 = eligibilitySection12;
    }

    public List<LegalAidInfoDto> getApplicationSteps() {
        return applicationSteps;
    }

    public void setApplicationSteps(List<LegalAidInfoDto> applicationSteps) {
        this.applicationSteps = applicationSteps;
    }

    public List<ResourceDto> getAuthorities() {
        return authorities;
    }

    public void setAuthorities(List<ResourceDto> authorities) {
        this.authorities = authorities;
    }
}

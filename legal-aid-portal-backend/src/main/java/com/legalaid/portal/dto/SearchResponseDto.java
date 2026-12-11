package com.legalaid.portal.dto;

import java.util.List;

/**
 * Grouped search response DTO (keyword-based search, NOT AI).
 */
public class SearchResponseDto {

    private String query;
    private List<String> extractedKeywords;
    private int totalResults;
    private String searchEngineNote;
    private String disclaimer;
    private String helpfulMessage;
    private List<SearchResultItemDto> rights;
    private List<SearchResultItemDto> categories;
    private List<SearchResultItemDto> legalAid;
    private List<SearchResultItemDto> resources;
    private List<SearchResultItemDto> faqs;
    private List<LinkDto> officialResources;

    public SearchResponseDto() {
    }

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public List<String> getExtractedKeywords() {
        return extractedKeywords;
    }

    public void setExtractedKeywords(List<String> extractedKeywords) {
        this.extractedKeywords = extractedKeywords;
    }

    public int getTotalResults() {
        return totalResults;
    }

    public void setTotalResults(int totalResults) {
        this.totalResults = totalResults;
    }

    public String getSearchEngineNote() {
        return searchEngineNote;
    }

    public void setSearchEngineNote(String searchEngineNote) {
        this.searchEngineNote = searchEngineNote;
    }

    public String getDisclaimer() {
        return disclaimer;
    }

    public void setDisclaimer(String disclaimer) {
        this.disclaimer = disclaimer;
    }

    public String getHelpfulMessage() {
        return helpfulMessage;
    }

    public void setHelpfulMessage(String helpfulMessage) {
        this.helpfulMessage = helpfulMessage;
    }

    public List<SearchResultItemDto> getRights() {
        return rights;
    }

    public void setRights(List<SearchResultItemDto> rights) {
        this.rights = rights;
    }

    public List<SearchResultItemDto> getCategories() {
        return categories;
    }

    public void setCategories(List<SearchResultItemDto> categories) {
        this.categories = categories;
    }

    public List<SearchResultItemDto> getLegalAid() {
        return legalAid;
    }

    public void setLegalAid(List<SearchResultItemDto> legalAid) {
        this.legalAid = legalAid;
    }

    public List<SearchResultItemDto> getResources() {
        return resources;
    }

    public void setResources(List<SearchResultItemDto> resources) {
        this.resources = resources;
    }

    public List<SearchResultItemDto> getFaqs() {
        return faqs;
    }

    public void setFaqs(List<SearchResultItemDto> faqs) {
        this.faqs = faqs;
    }

    public List<LinkDto> getOfficialResources() {
        return officialResources;
    }

    public void setOfficialResources(List<LinkDto> officialResources) {
        this.officialResources = officialResources;
    }
}

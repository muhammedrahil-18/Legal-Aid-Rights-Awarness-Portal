package com.legalaid.portal.dto;

public class SearchResultItemDto {

    private String type;
    private String title;
    private String snippet;
    private String link;
    private String slug;
    private int relevanceScore;

    public SearchResultItemDto() {
    }

    public SearchResultItemDto(String type, String title, String snippet, String link, String slug, int relevanceScore) {
        this.type = type;
        this.title = title;
        this.snippet = snippet;
        this.link = link;
        this.slug = slug;
        this.relevanceScore = relevanceScore;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSnippet() {
        return snippet;
    }

    public void setSnippet(String snippet) {
        this.snippet = snippet;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public int getRelevanceScore() {
        return relevanceScore;
    }

    public void setRelevanceScore(int relevanceScore) {
        this.relevanceScore = relevanceScore;
    }
}

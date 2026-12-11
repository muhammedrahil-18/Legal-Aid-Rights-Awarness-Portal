package com.legalaid.portal.dto;

import java.time.Instant;
import java.util.List;

/**
 * Matches the frontend rightsTopics object shape (id/slug, categoryId, title, summary,
 * explanation, legalProvision, practicalAwareness, officialSourceName, officialSourceUrl, keywords, featured, verified).
 */
public class RightsTopicDto {

    private Long numericId;
    private String id;
    private String slug;
    private String categoryId;
    private String categoryName;
    private boolean featured;
    private boolean verified;
    private String title;
    private String summary;
    private String explanation;
    private String legalProvision;
    private List<String> practicalAwareness;
    private String officialSourceName;
    private String officialSourceUrl;
    private List<String> keywords;
    private Instant createdAt;
    private Instant updatedAt;

    public RightsTopicDto() {
    }

    public Long getNumericId() {
        return numericId;
    }

    public void setNumericId(Long numericId) {
        this.numericId = numericId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public boolean isFeatured() {
        return featured;
    }

    public void setFeatured(boolean featured) {
        this.featured = featured;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public String getLegalProvision() {
        return legalProvision;
    }

    public void setLegalProvision(String legalProvision) {
        this.legalProvision = legalProvision;
    }

    public List<String> getPracticalAwareness() {
        return practicalAwareness;
    }

    public void setPracticalAwareness(List<String> practicalAwareness) {
        this.practicalAwareness = practicalAwareness;
    }

    public String getOfficialSourceName() {
        return officialSourceName;
    }

    public void setOfficialSourceName(String officialSourceName) {
        this.officialSourceName = officialSourceName;
    }

    public String getOfficialSourceUrl() {
        return officialSourceUrl;
    }

    public void setOfficialSourceUrl(String officialSourceUrl) {
        this.officialSourceUrl = officialSourceUrl;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}

package com.legalaid.portal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;

public class RightsTopicRequest {

    @NotNull(message = "Category ID is required")
    private Long categoryId;

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    private String title;

    @NotBlank(message = "Slug is required")
    @Pattern(regexp = "^[a-z0-9-]+$", message = "Slug may contain only lowercase letters, digits, and hyphens")
    @Size(max = 140, message = "Slug must not exceed 140 characters")
    private String slug;

    @NotBlank(message = "Summary is required")
    @Size(max = 500, message = "Summary must not exceed 500 characters")
    private String summary;

    @NotBlank(message = "Simple explanation is required")
    private String simpleExplanation;

    @NotBlank(message = "Legal provision is required")
    @Size(max = 500, message = "Legal provision must not exceed 500 characters")
    private String legalProvision;

    @NotEmpty(message = "At least one awareness point is required")
    private List<@NotBlank(message = "Awareness point cannot be blank") String> practicalAwareness;

    @Size(max = 200, message = "Official source name must not exceed 200 characters")
    private String officialSourceName;

    @Pattern(regexp = "^$|^https?://.*", message = "Source URL must start with http:// or https://")
    @Size(max = 500, message = "Source URL must not exceed 500 characters")
    private String sourceUrl;

    private List<String> keywords;

    private boolean featured = false;

    private boolean verified = false;

    public RightsTopicRequest() {
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getSimpleExplanation() {
        return simpleExplanation;
    }

    public void setSimpleExplanation(String simpleExplanation) {
        this.simpleExplanation = simpleExplanation;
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

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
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
}

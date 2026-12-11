package com.legalaid.portal.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class LegalAidInfoRequest {

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    private String title;

    @NotBlank(message = "Content is required")
    private String content;

    @NotBlank(message = "Section type is required")
    @Pattern(
        regexp = "^(what is|why important|service covered|eligibility|how to apply)$",
        message = "Section type must be one of: what is, why important, service covered, eligibility, how to apply"
    )
    private String sectionType;

    @Min(value = 0, message = "Display order must be 0 or greater")
    private int displayOrder = 0;

    @Pattern(regexp = "^$|^https?://.*", message = "Source URL must start with http:// or https://")
    @Size(max = 500, message = "Source URL must not exceed 500 characters")
    private String sourceUrl;

    private boolean verified = false;

    public LegalAidInfoRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getSectionType() {
        return sectionType;
    }

    public void setSectionType(String sectionType) {
        this.sectionType = sectionType;
    }

    public int getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(int displayOrder) {
        this.displayOrder = displayOrder;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }
}

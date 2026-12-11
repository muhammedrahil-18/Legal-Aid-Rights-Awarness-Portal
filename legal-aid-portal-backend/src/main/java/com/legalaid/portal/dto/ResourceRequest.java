package com.legalaid.portal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ResourceRequest {

    @NotBlank(message = "Organisation name is required")
    @Size(max = 200, message = "Organisation name must not exceed 200 characters")
    private String organisationName;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "Website URL is required")
    @Pattern(regexp = "^https?://.*", message = "Website URL must start with http:// or https://")
    @Size(max = 500, message = "Website URL must not exceed 500 characters")
    private String websiteUrl;

    /**
     * Nullable: supply only when verified from an official government source.
     */
    private String contactDetails;

    @NotBlank(message = "Resource type is required")
    @Pattern(regexp = "^(national|state|government)$", message = "Resource type must be national, state, or government")
    private String resourceType;

    @Size(max = 120, message = "Category label must not exceed 120 characters")
    private String categoryLabel;

    private boolean verified = false;

    public ResourceRequest() {
    }

    public String getOrganisationName() {
        return organisationName;
    }

    public void setOrganisationName(String organisationName) {
        this.organisationName = organisationName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getWebsiteUrl() {
        return websiteUrl;
    }

    public void setWebsiteUrl(String websiteUrl) {
        this.websiteUrl = websiteUrl;
    }

    public String getContactDetails() {
        return contactDetails;
    }

    public void setContactDetails(String contactDetails) {
        this.contactDetails = contactDetails;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public String getCategoryLabel() {
        return categoryLabel;
    }

    public void setCategoryLabel(String categoryLabel) {
        this.categoryLabel = categoryLabel;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }
}

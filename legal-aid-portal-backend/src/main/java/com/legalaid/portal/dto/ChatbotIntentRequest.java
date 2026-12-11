package com.legalaid.portal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ChatbotIntentRequest {

    @NotBlank(message = "Intent name is required")
    @Size(max = 100, message = "Intent name must not exceed 100 characters")
    private String intentName;

    @NotBlank(message = "Keywords are required")
    @Size(max = 500, message = "Keywords must not exceed 500 characters")
    private String keywords;

    @NotBlank(message = "Response text is required")
    private String responseText;

    @Size(max = 120, message = "Related link label must not exceed 120 characters")
    private String relatedLinkLabel;

    @Size(max = 500, message = "Related link URL must not exceed 500 characters")
    private String relatedLinkUrl;

    private boolean externalLink = false;

    public ChatbotIntentRequest() {
    }

    public String getIntentName() {
        return intentName;
    }

    public void setIntentName(String intentName) {
        this.intentName = intentName;
    }

    public String getKeywords() {
        return keywords;
    }

    public void setKeywords(String keywords) {
        this.keywords = keywords;
    }

    public String getResponseText() {
        return responseText;
    }

    public void setResponseText(String responseText) {
        this.responseText = responseText;
    }

    public String getRelatedLinkLabel() {
        return relatedLinkLabel;
    }

    public void setRelatedLinkLabel(String relatedLinkLabel) {
        this.relatedLinkLabel = relatedLinkLabel;
    }

    public String getRelatedLinkUrl() {
        return relatedLinkUrl;
    }

    public void setRelatedLinkUrl(String relatedLinkUrl) {
        this.relatedLinkUrl = relatedLinkUrl;
    }

    public boolean isExternalLink() {
        return externalLink;
    }

    public void setExternalLink(boolean externalLink) {
        this.externalLink = externalLink;
    }
}

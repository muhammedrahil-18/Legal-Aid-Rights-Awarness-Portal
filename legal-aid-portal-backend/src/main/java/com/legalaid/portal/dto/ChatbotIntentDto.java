package com.legalaid.portal.dto;

public class ChatbotIntentDto {

    private Long id;
    private String intentName;
    private String keywords;
    private String responseText;
    private String relatedLinkLabel;
    private String relatedLinkUrl;
    private boolean externalLink;

    public ChatbotIntentDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

package com.legalaid.portal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "chatbot_intents")
public class ChatbotIntent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "intent_name", nullable = false, unique = true, length = 100)
    private String intentName;

    /**
     * Comma-separated keyword phrases used for rule-based matching.
     */
    @Column(nullable = false, length = 500)
    private String keywords;

    @Column(name = "response_text", nullable = false, columnDefinition = "TEXT")
    private String responseText;

    @Column(name = "related_link_label", length = 120)
    private String relatedLinkLabel;

    @Column(name = "related_link_url", length = 500)
    private String relatedLinkUrl;

    @Column(name = "external_link", nullable = false)
    private boolean externalLink = false;

    public ChatbotIntent() {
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

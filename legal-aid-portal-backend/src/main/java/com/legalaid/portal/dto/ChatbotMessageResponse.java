package com.legalaid.portal.dto;

import java.util.List;

/**
 * Response from the rule-based chatbot (NOT AI).
 * Always includes a general legal information disclaimer.
 */
public class ChatbotMessageResponse {

    private String intentMatched;
    private boolean fallback;
    private String response;
    private String disclaimer;
    private List<LinkDto> links;

    public ChatbotMessageResponse() {
    }

    public String getIntentMatched() {
        return intentMatched;
    }

    public void setIntentMatched(String intentMatched) {
        this.intentMatched = intentMatched;
    }

    public boolean isFallback() {
        return fallback;
    }

    public void setFallback(boolean fallback) {
        this.fallback = fallback;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public String getDisclaimer() {
        return disclaimer;
    }

    public void setDisclaimer(String disclaimer) {
        this.disclaimer = disclaimer;
    }

    public List<LinkDto> getLinks() {
        return links;
    }

    public void setLinks(List<LinkDto> links) {
        this.links = links;
    }
}

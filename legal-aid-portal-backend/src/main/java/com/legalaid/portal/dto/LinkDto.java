package com.legalaid.portal.dto;

public class LinkDto {

    private String label;
    private String href;
    private boolean external;

    public LinkDto() {
    }

    public LinkDto(String label, String href, boolean external) {
        this.label = label;
        this.href = href;
        this.external = external;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getHref() {
        return href;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public boolean isExternal() {
        return external;
    }

    public void setExternal(boolean external) {
        this.external = external;
    }
}

package com.legalaid.portal.dto;

/**
 * Matches the frontend category shape (id/slug, name, icon, shortDesc, articleRange).
 */
public class CategoryDto {

    private Long numericId;
    private String id;
    private String name;
    private String slug;
    private String shortDesc;
    private String icon;
    private String articleRange;

    public CategoryDto() {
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getShortDesc() {
        return shortDesc;
    }

    public void setShortDesc(String shortDesc) {
        this.shortDesc = shortDesc;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getArticleRange() {
        return articleRange;
    }

    public void setArticleRange(String articleRange) {
        this.articleRange = articleRange;
    }
}

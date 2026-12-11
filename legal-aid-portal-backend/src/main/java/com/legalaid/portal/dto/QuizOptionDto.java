package com.legalaid.portal.dto;

public class QuizOptionDto {

    private Long id;
    private String optionText;

    public QuizOptionDto() {
    }

    public QuizOptionDto(Long id, String optionText) {
        this.id = id;
        this.optionText = optionText;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOptionText() {
        return optionText;
    }

    public void setOptionText(String optionText) {
        this.optionText = optionText;
    }
}

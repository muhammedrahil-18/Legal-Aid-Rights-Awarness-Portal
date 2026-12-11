package com.legalaid.portal.dto;

import java.util.List;

/**
 * Public quiz question DTO (omits correct flag so answers are not leaked before submission).
 */
public class QuizQuestionDto {

    private Long id;
    private String question;
    private String category;
    private List<QuizOptionDto> options;

    public QuizQuestionDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<QuizOptionDto> getOptions() {
        return options;
    }

    public void setOptions(List<QuizOptionDto> options) {
        this.options = options;
    }
}

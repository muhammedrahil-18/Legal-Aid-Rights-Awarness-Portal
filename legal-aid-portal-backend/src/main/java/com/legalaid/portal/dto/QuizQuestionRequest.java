package com.legalaid.portal.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import java.util.List;

public class QuizQuestionRequest {

    @NotBlank(message = "Question text is required")
    @Size(max = 400, message = "Question must not exceed 400 characters")
    private String question;

    @NotBlank(message = "Explanation is required")
    private String explanation;

    @NotBlank(message = "Category is required")
    @Size(max = 100, message = "Category must not exceed 100 characters")
    private String category;

    @NotEmpty(message = "At least two options are required")
    @Size(min = 2, max = 6, message = "Provide between 2 and 6 options")
    @Valid
    private List<QuizOptionInput> options;

    public static class QuizOptionInput {
        @NotBlank(message = "Option text is required")
        @Size(max = 300, message = "Option text must not exceed 300 characters")
        private String optionText;

        private boolean correct;

        public String getOptionText() {
            return optionText;
        }

        public void setOptionText(String optionText) {
            this.optionText = optionText;
        }

        public boolean isCorrect() {
            return correct;
        }

        public void setCorrect(boolean correct) {
            this.correct = correct;
        }
    }

    public QuizQuestionRequest() {
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<QuizOptionInput> getOptions() {
        return options;
    }

    public void setOptions(List<QuizOptionInput> options) {
        this.options = options;
    }
}

package com.legalaid.portal.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class QuizSubmitRequest {

    @NotEmpty(message = "At least one answer is required")
    @Valid
    private List<AnswerEntry> answers;

    public static class AnswerEntry {
        @NotNull(message = "questionId is required")
        private Long questionId;

        @NotNull(message = "selectedOptionId is required")
        private Long selectedOptionId;

        public Long getQuestionId() {
            return questionId;
        }

        public void setQuestionId(Long questionId) {
            this.questionId = questionId;
        }

        public Long getSelectedOptionId() {
            return selectedOptionId;
        }

        public void setSelectedOptionId(Long selectedOptionId) {
            this.selectedOptionId = selectedOptionId;
        }
    }

    public List<AnswerEntry> getAnswers() {
        return answers;
    }

    public void setAnswers(List<AnswerEntry> answers) {
        this.answers = answers;
    }
}

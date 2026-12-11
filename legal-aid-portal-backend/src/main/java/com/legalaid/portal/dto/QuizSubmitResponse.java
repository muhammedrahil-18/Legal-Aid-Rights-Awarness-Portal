package com.legalaid.portal.dto;

import java.util.List;

public class QuizSubmitResponse {

    private int totalAnswered;
    private int correctCount;
    private String disclaimer;
    private List<QuestionFeedback> feedback;

    public static class QuestionFeedback {
        private Long questionId;
        private Long selectedOptionId;
        private Long correctOptionId;
        private boolean correct;
        private String explanation;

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

        public Long getCorrectOptionId() {
            return correctOptionId;
        }

        public void setCorrectOptionId(Long correctOptionId) {
            this.correctOptionId = correctOptionId;
        }

        public boolean isCorrect() {
            return correct;
        }

        public void setCorrect(boolean correct) {
            this.correct = correct;
        }

        public String getExplanation() {
            return explanation;
        }

        public void setExplanation(String explanation) {
            this.explanation = explanation;
        }
    }

    public int getTotalAnswered() {
        return totalAnswered;
    }

    public void setTotalAnswered(int totalAnswered) {
        this.totalAnswered = totalAnswered;
    }

    public int getCorrectCount() {
        return correctCount;
    }

    public void setCorrectCount(int correctCount) {
        this.correctCount = correctCount;
    }

    public String getDisclaimer() {
        return disclaimer;
    }

    public void setDisclaimer(String disclaimer) {
        this.disclaimer = disclaimer;
    }

    public List<QuestionFeedback> getFeedback() {
        return feedback;
    }

    public void setFeedback(List<QuestionFeedback> feedback) {
        this.feedback = feedback;
    }
}

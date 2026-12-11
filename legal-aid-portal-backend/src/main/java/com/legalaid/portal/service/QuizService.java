package com.legalaid.portal.service;

import com.legalaid.portal.dto.QuizQuestionDto;
import com.legalaid.portal.dto.QuizQuestionRequest;
import com.legalaid.portal.dto.QuizSubmitRequest;
import com.legalaid.portal.dto.QuizSubmitResponse;
import com.legalaid.portal.entity.QuizOption;
import com.legalaid.portal.entity.QuizQuestion;
import com.legalaid.portal.exception.BadRequestException;
import com.legalaid.portal.exception.ResourceNotFoundException;
import com.legalaid.portal.repository.QuizQuestionRepository;
import com.legalaid.portal.util.DtoMapper;
import com.legalaid.portal.util.PortalConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class QuizService {

    private final QuizQuestionRepository quizQuestionRepository;

    public QuizService(QuizQuestionRepository quizQuestionRepository) {
        this.quizQuestionRepository = quizQuestionRepository;
    }

    @Transactional(readOnly = true)
    public List<QuizQuestionDto> getQuestions(String category) {
        List<QuizQuestion> list = (category != null && !category.isBlank() && !"all".equalsIgnoreCase(category))
            ? quizQuestionRepository.findByCategoryIgnoreCase(category.trim())
            : quizQuestionRepository.findAll();

        return list.stream()
            .map(DtoMapper::toQuizQuestionDto)
            .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public QuizSubmitResponse submitAnswers(QuizSubmitRequest request) {
        List<QuizSubmitResponse.QuestionFeedback> feedbackList = new ArrayList<>();
        int correctCount = 0;

        for (QuizSubmitRequest.AnswerEntry entry : request.getAnswers()) {
            QuizQuestion question = quizQuestionRepository.findById(entry.getQuestionId())
                .orElseThrow(() -> new ResourceNotFoundException("Quiz question not found: " + entry.getQuestionId()));

            QuizOption correctOption = question.getOptions().stream()
                .filter(QuizOption::isCorrect)
                .findFirst()
                .orElseThrow(() -> new BadRequestException("Question has no configured correct option"));

            boolean isSelectedValid = question.getOptions().stream()
                .anyMatch(opt -> opt.getId().equals(entry.getSelectedOptionId()));
            if (!isSelectedValid) {
                throw new BadRequestException("Selected option " + entry.getSelectedOptionId()
                    + " does not belong to question " + question.getId());
            }

            boolean isCorrect = correctOption.getId().equals(entry.getSelectedOptionId());
            if (isCorrect) {
                correctCount++;
            }

            QuizSubmitResponse.QuestionFeedback fb = new QuizSubmitResponse.QuestionFeedback();
            fb.setQuestionId(question.getId());
            fb.setSelectedOptionId(entry.getSelectedOptionId());
            fb.setCorrectOptionId(correctOption.getId());
            fb.setCorrect(isCorrect);
            fb.setExplanation(question.getExplanation());
            feedbackList.add(fb);
        }

        QuizSubmitResponse response = new QuizSubmitResponse();
        response.setTotalAnswered(request.getAnswers().size());
        response.setCorrectCount(correctCount);
        response.setDisclaimer(PortalConstants.GENERAL_DISCLAIMER);
        response.setFeedback(feedbackList);
        return response;
    }

    @Transactional
    public QuizQuestionDto createQuestion(QuizQuestionRequest request) {
        validateSingleCorrectOption(request);
        QuizQuestion q = new QuizQuestion();
        applyRequest(q, request);
        return DtoMapper.toQuizQuestionDto(quizQuestionRepository.save(q));
    }

    @Transactional
    public QuizQuestionDto updateQuestion(Long id, QuizQuestionRequest request) {
        validateSingleCorrectOption(request);
        QuizQuestion existing = quizQuestionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Quiz question not found with id: " + id));
        existing.getOptions().clear();
        applyRequest(existing, request);
        return DtoMapper.toQuizQuestionDto(quizQuestionRepository.save(existing));
    }

    @Transactional
    public void deleteQuestion(Long id) {
        if (!quizQuestionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Quiz question not found with id: " + id);
        }
        quizQuestionRepository.deleteById(id);
    }

    private void validateSingleCorrectOption(QuizQuestionRequest request) {
        long correctCount = request.getOptions().stream()
            .filter(QuizQuestionRequest.QuizOptionInput::isCorrect)
            .count();
        if (correctCount != 1) {
            throw new BadRequestException("Exactly one option must be marked as correct");
        }
    }

    private void applyRequest(QuizQuestion q, QuizQuestionRequest request) {
        q.setQuestion(request.getQuestion().trim());
        q.setExplanation(request.getExplanation().trim());
        q.setCategory(request.getCategory().trim());
        for (QuizQuestionRequest.QuizOptionInput optInput : request.getOptions()) {
            QuizOption opt = new QuizOption();
            opt.setOptionText(optInput.getOptionText().trim());
            opt.setCorrect(optInput.isCorrect());
            q.addOption(opt);
        }
    }
}

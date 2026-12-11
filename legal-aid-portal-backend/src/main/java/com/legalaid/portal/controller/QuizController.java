package com.legalaid.portal.controller;

import com.legalaid.portal.dto.ApiResponse;
import com.legalaid.portal.dto.QuizQuestionDto;
import com.legalaid.portal.dto.QuizSubmitRequest;
import com.legalaid.portal.dto.QuizSubmitResponse;
import com.legalaid.portal.service.QuizService;
import com.legalaid.portal.util.PortalConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/quiz")
@Tag(name = "Quiz", description = "Educational legal awareness quiz")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping
    @Operation(summary = "List awareness quiz questions")
    public ResponseEntity<ApiResponse<List<QuizQuestionDto>>> listQuizQuestions(
        @RequestParam(required = false) String category
    ) {
        return ResponseEntity.ok(ApiResponse.okWithDisclaimer(
            "Quiz questions retrieved",
            PortalConstants.GENERAL_DISCLAIMER,
            quizService.getQuestions(category)
        ));
    }

    @PostMapping("/submit")
    @Operation(summary = "Evaluate submitted quiz answers and return awareness explanations")
    public ResponseEntity<ApiResponse<QuizSubmitResponse>> evaluateQuiz(
        @Valid @RequestBody QuizSubmitRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.okWithDisclaimer(
            "Quiz evaluated",
            PortalConstants.GENERAL_DISCLAIMER,
            quizService.submitAnswers(request)
        ));
    }
}

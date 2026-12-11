package com.legalaid.portal.controller;

import com.legalaid.portal.dto.*;
import com.legalaid.portal.service.ChatbotService;
import com.legalaid.portal.service.FaqService;
import com.legalaid.portal.service.QuizService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Admin - Engagement", description = "JWT-protected CRUD endpoints for FAQs, chatbot intents, and quiz questions")
public class AdminEngagementController {

    private final FaqService faqService;
    private final ChatbotService chatbotService;
    private final QuizService quizService;

    public AdminEngagementController(FaqService faqService, ChatbotService chatbotService, QuizService quizService) {
        this.faqService = faqService;
        this.chatbotService = chatbotService;
        this.quizService = quizService;
    }

    @PostMapping("/faqs")
    @Operation(summary = "Create an FAQ entry")
    public ResponseEntity<ApiResponse<FaqDto>> createFaq(@Valid @RequestBody FaqRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.ok("FAQ created", faqService.createFaq(req)));
    }

    @PutMapping("/faqs/{id}")
    @Operation(summary = "Update an FAQ entry")
    public ResponseEntity<ApiResponse<FaqDto>> updateFaq(@PathVariable Long id, @Valid @RequestBody FaqRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("FAQ updated", faqService.updateFaq(id, req)));
    }

    @DeleteMapping("/faqs/{id}")
    @Operation(summary = "Delete an FAQ entry")
    public ResponseEntity<ApiResponse<Void>> deleteFaq(@PathVariable Long id) {
        faqService.deleteFaq(id);
        return ResponseEntity.ok(ApiResponse.ok("FAQ deleted", null));
    }

    @GetMapping("/chatbot-intents")
    @Operation(summary = "List all rule-based chatbot intents")
    public ResponseEntity<ApiResponse<List<ChatbotIntentDto>>> listIntents() {
        return ResponseEntity.ok(ApiResponse.ok("Chatbot intents retrieved", chatbotService.getAllIntents()));
    }

    @PostMapping("/chatbot-intents")
    @Operation(summary = "Create a chatbot intent")
    public ResponseEntity<ApiResponse<ChatbotIntentDto>> createIntent(@Valid @RequestBody ChatbotIntentRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.ok("Chatbot intent created", chatbotService.createIntent(req)));
    }

    @PutMapping("/chatbot-intents/{id}")
    @Operation(summary = "Update a chatbot intent")
    public ResponseEntity<ApiResponse<ChatbotIntentDto>> updateIntent(@PathVariable Long id, @Valid @RequestBody ChatbotIntentRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Chatbot intent updated", chatbotService.updateIntent(id, req)));
    }

    @DeleteMapping("/chatbot-intents/{id}")
    @Operation(summary = "Delete a chatbot intent")
    public ResponseEntity<ApiResponse<Void>> deleteIntent(@PathVariable Long id) {
        chatbotService.deleteIntent(id);
        return ResponseEntity.ok(ApiResponse.ok("Chatbot intent deleted", null));
    }

    @PostMapping("/quiz")
    @Operation(summary = "Create a quiz question")
    public ResponseEntity<ApiResponse<QuizQuestionDto>> createQuiz(@Valid @RequestBody QuizQuestionRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.ok("Quiz question created", quizService.createQuestion(req)));
    }

    @PutMapping("/quiz/{id}")
    @Operation(summary = "Update a quiz question")
    public ResponseEntity<ApiResponse<QuizQuestionDto>> updateQuiz(@PathVariable Long id, @Valid @RequestBody QuizQuestionRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Quiz question updated", quizService.updateQuestion(id, req)));
    }

    @DeleteMapping("/quiz/{id}")
    @Operation(summary = "Delete a quiz question")
    public ResponseEntity<ApiResponse<Void>> deleteQuiz(@PathVariable Long id) {
        quizService.deleteQuestion(id);
        return ResponseEntity.ok(ApiResponse.ok("Quiz question deleted", null));
    }
}

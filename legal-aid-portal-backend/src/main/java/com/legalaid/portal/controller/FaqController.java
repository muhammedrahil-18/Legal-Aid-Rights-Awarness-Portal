package com.legalaid.portal.controller;

import com.legalaid.portal.dto.ApiResponse;
import com.legalaid.portal.dto.FaqDto;
import com.legalaid.portal.dto.PagedResponse;
import com.legalaid.portal.service.FaqService;
import com.legalaid.portal.util.PortalConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/faqs")
@Validated
@Tag(name = "FAQ", description = "Public FAQ endpoints")
public class FaqController {

    private final FaqService faqService;

    public FaqController(FaqService faqService) {
        this.faqService = faqService;
    }

    @GetMapping
    @Operation(summary = "List FAQs filtered optionally by category")
    public ResponseEntity<ApiResponse<PagedResponse<FaqDto>>> listFaqs(
        @RequestParam(required = false) String category,
        @RequestParam(defaultValue = "0") @Min(0) int page,
        @RequestParam(defaultValue = "20") @Min(1) @Max(50) int size
    ) {
        PagedResponse<FaqDto> paged = faqService.getFaqs(category, page, size);
        return ResponseEntity.ok(ApiResponse.okWithDisclaimer(
            "FAQs retrieved",
            PortalConstants.GENERAL_DISCLAIMER,
            paged
        ));
    }
}

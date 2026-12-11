package com.legalaid.portal.controller;

import com.legalaid.portal.dto.ApiResponse;
import com.legalaid.portal.dto.PagedResponse;
import com.legalaid.portal.dto.RightsTopicDto;
import com.legalaid.portal.service.RightsTopicService;
import com.legalaid.portal.util.PortalConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rights")
@Validated
@Tag(name = "Know Your Rights", description = "Public legal-rights awareness topics")
public class RightsTopicController {

    private final RightsTopicService rightsTopicService;

    public RightsTopicController(RightsTopicService rightsTopicService) {
        this.rightsTopicService = rightsTopicService;
    }

    @GetMapping
    @Operation(summary = "List legal-rights topics, optionally filtered by category slug")
    public ResponseEntity<ApiResponse<PagedResponse<RightsTopicDto>>> getRightsTopics(
        @RequestParam(required = false) String category,
        @RequestParam(defaultValue = "0") @Min(0) int page,
        @RequestParam(defaultValue = "20") @Min(1) @Max(50) int size
    ) {
        PagedResponse<RightsTopicDto> result = rightsTopicService.getRightsTopics(category, page, size);
        return ResponseEntity.ok(ApiResponse.okWithDisclaimer(
            "Rights topics fetched successfully",
            PortalConstants.GENERAL_DISCLAIMER,
            result
        ));
    }

    @GetMapping("/{slug}")
    @Operation(summary = "Get a single legal-rights topic by slug")
    public ResponseEntity<ApiResponse<RightsTopicDto>> getBySlug(@PathVariable String slug) {
        RightsTopicDto dto = rightsTopicService.getBySlug(slug);
        return ResponseEntity.ok(ApiResponse.okWithDisclaimer(
            "Rights topic fetched successfully",
            PortalConstants.GENERAL_DISCLAIMER,
            dto
        ));
    }
}

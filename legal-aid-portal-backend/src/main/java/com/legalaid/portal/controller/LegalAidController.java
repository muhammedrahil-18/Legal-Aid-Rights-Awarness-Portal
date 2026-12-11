package com.legalaid.portal.controller;

import com.legalaid.portal.dto.ApiResponse;
import com.legalaid.portal.dto.LegalAidPageDto;
import com.legalaid.portal.service.LegalAidService;
import com.legalaid.portal.util.PortalConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/legal-aid")
@Tag(name = "Free Legal Aid", description = "General information about free legal aid under Indian law")
public class LegalAidController {

    private final LegalAidService legalAidService;

    public LegalAidController(LegalAidService legalAidService) {
        this.legalAidService = legalAidService;
    }

    @GetMapping
    @Operation(summary = "Get structured free legal-aid overview, Section 12 info, steps, and authorities")
    public ResponseEntity<ApiResponse<LegalAidPageDto>> getLegalAidInfo() {
        LegalAidPageDto data = legalAidService.getLegalAidOverview();
        return ResponseEntity.ok(ApiResponse.okWithDisclaimer(
            "Legal aid information fetched successfully",
            PortalConstants.GENERAL_DISCLAIMER,
            data
        ));
    }
}

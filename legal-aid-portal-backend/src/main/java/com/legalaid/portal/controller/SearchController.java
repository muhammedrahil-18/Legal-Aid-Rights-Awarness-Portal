package com.legalaid.portal.controller;

import com.legalaid.portal.dto.ApiResponse;
import com.legalaid.portal.dto.SearchResponseDto;
import com.legalaid.portal.service.SearchService;
import com.legalaid.portal.util.PortalConstants;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/search")
@Validated
@Tag(name = "Search", description = "Keyword search endpoint (not AI)")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping
    @Operation(summary = "Keyword search across rights, categories, legal aid, resources, and FAQs")
    public ResponseEntity<ApiResponse<SearchResponseDto>> searchPortal(
        @RequestParam("q") @NotBlank(message = "Query parameter q is required") @Size(max = 200) String q
    ) {
        SearchResponseDto result = searchService.search(q);
        return ResponseEntity.ok(ApiResponse.okWithDisclaimer(
            result.getHelpfulMessage(),
            PortalConstants.GENERAL_DISCLAIMER,
            result
        ));
    }
}

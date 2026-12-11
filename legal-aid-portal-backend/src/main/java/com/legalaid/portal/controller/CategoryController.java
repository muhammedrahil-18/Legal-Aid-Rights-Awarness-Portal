package com.legalaid.portal.controller;

import com.legalaid.portal.dto.ApiResponse;
import com.legalaid.portal.dto.CategoryDto;
import com.legalaid.portal.dto.PagedResponse;
import com.legalaid.portal.service.CategoryService;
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
@RequestMapping("/api/categories")
@Validated
@Tag(name = "Categories", description = "Public legal-rights categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    @Operation(summary = "List legal-rights categories with pagination")
    public ResponseEntity<ApiResponse<PagedResponse<CategoryDto>>> getCategories(
        @RequestParam(defaultValue = "0") @Min(0) int page,
        @RequestParam(defaultValue = "20") @Min(1) @Max(50) int size
    ) {
        PagedResponse<CategoryDto> result = categoryService.getCategories(page, size);
        return ResponseEntity.ok(ApiResponse.okWithDisclaimer(
            "Categories fetched successfully",
            PortalConstants.GENERAL_DISCLAIMER,
            result
        ));
    }
}

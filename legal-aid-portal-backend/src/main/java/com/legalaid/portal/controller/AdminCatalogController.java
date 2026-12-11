package com.legalaid.portal.controller;

import com.legalaid.portal.dto.*;
import com.legalaid.portal.service.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@Tag(name = "Admin - Catalog", description = "JWT-protected CRUD endpoints for categories, rights, legal aid, and resources")
public class AdminCatalogController {

    private final CategoryService categoryService;
    private final RightsTopicService rightsTopicService;
    private final LegalAidService legalAidService;
    private final ResourceService resourceService;

    public AdminCatalogController(
        CategoryService categoryService,
        RightsTopicService rightsTopicService,
        LegalAidService legalAidService,
        ResourceService resourceService
    ) {
        this.categoryService = categoryService;
        this.rightsTopicService = rightsTopicService;
        this.legalAidService = legalAidService;
        this.resourceService = resourceService;
    }

    @PostMapping("/categories")
    @Operation(summary = "Create a rights category")
    public ResponseEntity<ApiResponse<CategoryDto>> createCategory(@Valid @RequestBody CategoryRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.ok("Category created", categoryService.createCategory(req)));
    }

    @PutMapping("/categories/{id}")
    @Operation(summary = "Update a rights category")
    public ResponseEntity<ApiResponse<CategoryDto>> updateCategory(@PathVariable Long id, @Valid @RequestBody CategoryRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Category updated", categoryService.updateCategory(id, req)));
    }

    @DeleteMapping("/categories/{id}")
    @Operation(summary = "Delete a rights category")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok(ApiResponse.ok("Category deleted", null));
    }

    @PostMapping("/rights")
    @Operation(summary = "Create a rights topic")
    public ResponseEntity<ApiResponse<RightsTopicDto>> createRight(@Valid @RequestBody RightsTopicRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.ok("Rights topic created", rightsTopicService.createRightsTopic(req)));
    }

    @PutMapping("/rights/{id}")
    @Operation(summary = "Update a rights topic")
    public ResponseEntity<ApiResponse<RightsTopicDto>> updateRight(@PathVariable Long id, @Valid @RequestBody RightsTopicRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Rights topic updated", rightsTopicService.updateRightsTopic(id, req)));
    }

    @DeleteMapping("/rights/{id}")
    @Operation(summary = "Delete a rights topic")
    public ResponseEntity<ApiResponse<Void>> deleteRight(@PathVariable Long id) {
        rightsTopicService.deleteRightsTopic(id);
        return ResponseEntity.ok(ApiResponse.ok("Rights topic deleted", null));
    }

    @PostMapping("/legal-aid")
    @Operation(summary = "Create a legal-aid info section")
    public ResponseEntity<ApiResponse<LegalAidInfoDto>> createLegalAid(@Valid @RequestBody LegalAidInfoRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.ok("Legal aid section created", legalAidService.createLegalAidInfo(req)));
    }

    @PutMapping("/legal-aid/{id}")
    @Operation(summary = "Update a legal-aid info section")
    public ResponseEntity<ApiResponse<LegalAidInfoDto>> updateLegalAid(@PathVariable Long id, @Valid @RequestBody LegalAidInfoRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Legal aid section updated", legalAidService.updateLegalAidInfo(id, req)));
    }

    @DeleteMapping("/legal-aid/{id}")
    @Operation(summary = "Delete a legal-aid info section")
    public ResponseEntity<ApiResponse<Void>> deleteLegalAid(@PathVariable Long id) {
        legalAidService.deleteLegalAidInfo(id);
        return ResponseEntity.ok(ApiResponse.ok("Legal aid section deleted", null));
    }

    @PostMapping("/resources")
    @Operation(summary = "Create an official resource")
    public ResponseEntity<ApiResponse<ResourceDto>> createResource(@Valid @RequestBody ResourceRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.ok("Resource created", resourceService.createResource(req)));
    }

    @PutMapping("/resources/{id}")
    @Operation(summary = "Update an official resource")
    public ResponseEntity<ApiResponse<ResourceDto>> updateResource(@PathVariable Long id, @Valid @RequestBody ResourceRequest req) {
        return ResponseEntity.ok(ApiResponse.ok("Resource updated", resourceService.updateResource(id, req)));
    }

    @DeleteMapping("/resources/{id}")
    @Operation(summary = "Delete an official resource")
    public ResponseEntity<ApiResponse<Void>> deleteResource(@PathVariable Long id) {
        resourceService.deleteResource(id);
        return ResponseEntity.ok(ApiResponse.ok("Resource deleted", null));
    }
}

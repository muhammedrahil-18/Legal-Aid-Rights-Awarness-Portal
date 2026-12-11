package com.legalaid.portal.controller;

import com.legalaid.portal.dto.ApiResponse;
import com.legalaid.portal.dto.PagedResponse;
import com.legalaid.portal.dto.ResourceDto;
import com.legalaid.portal.service.ResourceService;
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
@RequestMapping("/api/resources")
@Validated
@Tag(name = "Contact & Resources", description = "Official Indian government and statutory legal portals")
public class ResourceController {

    private final ResourceService resourceService;

    public ResourceController(ResourceService resourceService) {
        this.resourceService = resourceService;
    }

    @GetMapping
    @Operation(summary = "List official resources, optionally filtered by resource type (national, state, government)")
    public ResponseEntity<ApiResponse<PagedResponse<ResourceDto>>> getResources(
        @RequestParam(required = false) String type,
        @RequestParam(defaultValue = "0") @Min(0) int page,
        @RequestParam(defaultValue = "20") @Min(1) @Max(50) int size
    ) {
        PagedResponse<ResourceDto> result = resourceService.getResources(type, page, size);
        return ResponseEntity.ok(ApiResponse.okWithDisclaimer(
            "Official resources fetched successfully",
            PortalConstants.GENERAL_DISCLAIMER,
            result
        ));
    }
}

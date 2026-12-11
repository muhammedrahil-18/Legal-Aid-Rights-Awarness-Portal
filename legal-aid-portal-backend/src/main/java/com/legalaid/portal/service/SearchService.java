package com.legalaid.portal.service;

import com.legalaid.portal.dto.SearchResponseDto;

public interface SearchService {

    /**
     * Performs keyword-based search across rights, categories, legal aid, resources, and FAQs.
     * NOTE: Uses deterministic keyword matching (NOT AI).
     */
    SearchResponseDto search(String rawQuery);
}

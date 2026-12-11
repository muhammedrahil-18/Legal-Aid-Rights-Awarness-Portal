package com.legalaid.portal.util;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * Utility for keyword extraction, stop-word removal, and simple relevance scoring.
 * IMPORTANT: This implements deterministic keyword matching, NOT AI or machine learning.
 */
public final class KeywordMatcherUtil {

    private static final Pattern NON_ALPHANUMERIC = Pattern.compile("[^a-z0-9\\s]");

    private static final Set<String> STOP_WORDS = Set.of(
        "what", "are", "is", "my", "how", "can", "i", "get", "find", "tell",
        "me", "about", "the", "a", "an", "in", "of", "for", "to", "on", "with",
        "do", "does", "who", "where", "when", "why", "which", "was", "were",
        "be", "been", "being", "have", "has", "had", "will", "would", "could",
        "should", "please", "explain", "india", "indian", "and", "or", "if",
        "from", "by", "that", "this", "there", "their", "your", "you", "it"
    );

    private KeywordMatcherUtil() {
    }

    /**
     * Extracts meaningful lowercase keywords from natural-language questions
     * such as "How can I get free legal aid?" -> ["free", "legal", "aid"].
     */
    public static List<String> extractKeywords(String input) {
        if (input == null || input.isBlank()) {
            return List.of();
        }
        String normalized = NON_ALPHANUMERIC.matcher(input.toLowerCase(Locale.ROOT)).replaceAll(" ").trim();
        String[] parts = normalized.split("\\s+");

        Set<String> uniqueKeywords = new LinkedHashSet<>();
        for (String part : parts) {
            if (part.length() > 1 && !STOP_WORDS.contains(part)) {
                uniqueKeywords.add(part);
            }
        }

        // If every word was a stop word (unlikely, e.g. short query), fall back to non-empty tokens
        if (uniqueKeywords.isEmpty()) {
            for (String part : parts) {
                if (part.length() > 1) {
                    uniqueKeywords.add(part);
                }
            }
        }
        return new ArrayList<>(uniqueKeywords);
    }

    /**
     * Builds a safe MySQL BOOLEAN MODE FULLTEXT query string (e.g. "free* legal* aid*")
     * from already-sanitized alphanumeric keywords.
     */
    public static String toMySqlBooleanQuery(List<String> keywords) {
        if (keywords == null || keywords.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (String kw : keywords) {
            String safe = NON_ALPHANUMERIC.matcher(kw.toLowerCase(Locale.ROOT)).replaceAll("");
            if (safe.length() >= 2) {
                if (!sb.isEmpty()) {
                    sb.append(' ');
                }
                sb.append(safe).append('*');
            }
        }
        return sb.toString();
    }

    /**
     * Computes a simple weighted relevance score for a candidate record.
     */
    public static int scoreText(String rawQuery, List<String> keywords, String primaryText, String secondaryText) {
        String normalizedQuery = rawQuery == null ? "" : rawQuery.toLowerCase(Locale.ROOT).trim();
        String primary = primaryText == null ? "" : primaryText.toLowerCase(Locale.ROOT);
        String secondary = secondaryText == null ? "" : secondaryText.toLowerCase(Locale.ROOT);

        int score = 0;
        if (normalizedQuery.length() >= 3) {
            if (primary.contains(normalizedQuery)) {
                score += 15;
            }
            if (secondary.contains(normalizedQuery)) {
                score += 6;
            }
        }

        for (String kw : keywords) {
            if (primary.contains(kw)) {
                score += 6;
            }
            if (secondary.contains(kw)) {
                score += 3;
            }
        }
        return score;
    }
}

package com.legalaid.portal.util;

import java.util.regex.Pattern;

/**
 * Sanitises untrusted user input (search queries, chatbot messages) by stripping
 * HTML tags, control characters, and collapsing excessive whitespace.
 */
public final class InputSanitizerUtil {

    private static final Pattern HTML_TAG_PATTERN = Pattern.compile("<[^>]*>");
    private static final Pattern CONTROL_CHAR_PATTERN = Pattern.compile("[\\p{Cntrl}&&[^\r\n\t]]");
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");

    private InputSanitizerUtil() {
    }

    public static String sanitizeText(String input, int maxLength) {
        if (input == null) {
            return "";
        }
        String cleaned = HTML_TAG_PATTERN.matcher(input).replaceAll(" ");
        cleaned = CONTROL_CHAR_PATTERN.matcher(cleaned).replaceAll("");
        cleaned = WHITESPACE_PATTERN.matcher(cleaned).replaceAll(" ").trim();
        if (maxLength > 0 && cleaned.length() > maxLength) {
            cleaned = cleaned.substring(0, maxLength).trim();
        }
        return cleaned;
    }
}

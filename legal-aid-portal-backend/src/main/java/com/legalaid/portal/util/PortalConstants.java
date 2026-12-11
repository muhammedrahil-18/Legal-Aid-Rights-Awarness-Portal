package com.legalaid.portal.util;

import com.legalaid.portal.dto.LinkDto;
import java.util.List;

public final class PortalConstants {

    private PortalConstants() {
    }

    public static final String GENERAL_DISCLAIMER =
        "General legal information and awareness only — this response is not professional legal advice, "
        + "does not determine legal eligibility, and does not provide legal representation.";

    public static final String SEARCH_ENGINE_NOTE =
        "Keyword-based database search (not AI). Always verify legal provisions on official portals.";

    public static final String CHATBOT_ENGINE_NOTE =
        "Rule-based keyword matching assistant (not AI).";

    public static final List<LinkDto> OFFICIAL_RESOURCES = List.of(
        new LinkDto("NALSA (National Legal Services Authority)", "https://nalsa.gov.in/", true),
        new LinkDto("Karnataka State Legal Services Authority (KSLSA)", "https://karnataka.nalsa.gov.in/", true),
        new LinkDto("India Code (Official Acts Repository)", "https://www.indiacode.nic.in/", true),
        new LinkDto("Department of Justice (Government of India)", "https://doj.gov.in/", true)
    );
}

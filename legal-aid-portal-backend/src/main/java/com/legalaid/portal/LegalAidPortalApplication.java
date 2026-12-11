package com.legalaid.portal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Legal Aid & Rights Awareness Portal REST API.
 * Serves general legal information and awareness resources for citizens in India.
 */
@SpringBootApplication
public class LegalAidPortalApplication {

    public static void main(String[] args) {
        SpringApplication.run(LegalAidPortalApplication.class, args);
    }
}

package com.legalaid.portal.repository;

import com.legalaid.portal.entity.ChatbotIntent;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatbotIntentRepository extends JpaRepository<ChatbotIntent, Long> {

    Optional<ChatbotIntent> findByIntentName(String intentName);

    boolean existsByIntentName(String intentName);
}

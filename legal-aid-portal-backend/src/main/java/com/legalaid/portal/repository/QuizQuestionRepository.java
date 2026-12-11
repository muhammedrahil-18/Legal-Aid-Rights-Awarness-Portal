package com.legalaid.portal.repository;

import com.legalaid.portal.entity.QuizQuestion;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizQuestionRepository extends JpaRepository<QuizQuestion, Long> {

    List<QuizQuestion> findByCategoryIgnoreCase(String category);
}

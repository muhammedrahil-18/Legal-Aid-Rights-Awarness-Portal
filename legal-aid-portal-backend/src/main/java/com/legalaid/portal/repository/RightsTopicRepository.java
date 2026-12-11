package com.legalaid.portal.repository;

import com.legalaid.portal.entity.RightsTopic;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RightsTopicRepository extends JpaRepository<RightsTopic, Long> {

    Optional<RightsTopic> findBySlug(String slug);

    boolean existsBySlug(String slug);

    Page<RightsTopic> findByCategorySlug(String categorySlug, Pageable pageable);

    @Query("SELECT r FROM RightsTopic r WHERE LOWER(r.title) LIKE LOWER(CONCAT('%', :kw, '%')) "
         + "OR LOWER(r.summary) LIKE LOWER(CONCAT('%', :kw, '%')) "
         + "OR LOWER(r.simpleExplanation) LIKE LOWER(CONCAT('%', :kw, '%')) "
         + "OR LOWER(r.legalProvision) LIKE LOWER(CONCAT('%', :kw, '%')) "
         + "OR LOWER(r.keywords) LIKE LOWER(CONCAT('%', :kw, '%'))")
    List<RightsTopic> searchByKeyword(@Param("kw") String keyword);

    @Query(
        value = "SELECT * FROM rights_topics "
              + "WHERE MATCH(title, summary, simple_explanation, legal_provision, keywords) "
              + "AGAINST(:booleanQuery IN BOOLEAN MODE)",
        nativeQuery = true
    )
    List<RightsTopic> fullTextSearch(@Param("booleanQuery") String booleanQuery);
}

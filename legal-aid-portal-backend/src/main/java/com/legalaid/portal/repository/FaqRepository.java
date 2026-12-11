package com.legalaid.portal.repository;

import com.legalaid.portal.entity.Faq;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface FaqRepository extends JpaRepository<Faq, Long> {

    Page<Faq> findAllByOrderByDisplayOrderAscIdAsc(Pageable pageable);

    Page<Faq> findByCategoryIgnoreCaseOrderByDisplayOrderAscIdAsc(String category, Pageable pageable);

    @Query("SELECT f FROM Faq f WHERE LOWER(f.question) LIKE LOWER(CONCAT('%', :kw, '%')) "
         + "OR LOWER(f.answer) LIKE LOWER(CONCAT('%', :kw, '%'))")
    List<Faq> searchByKeyword(@Param("kw") String keyword);

    @Query(
        value = "SELECT * FROM faqs WHERE MATCH(question, answer) AGAINST(:booleanQuery IN BOOLEAN MODE)",
        nativeQuery = true
    )
    List<Faq> fullTextSearch(@Param("booleanQuery") String booleanQuery);
}

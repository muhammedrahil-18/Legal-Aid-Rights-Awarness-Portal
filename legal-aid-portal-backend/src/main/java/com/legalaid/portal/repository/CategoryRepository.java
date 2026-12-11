package com.legalaid.portal.repository;

import com.legalaid.portal.entity.Category;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findBySlug(String slug);

    boolean existsBySlug(String slug);

    @Query("SELECT c FROM Category c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :kw, '%')) "
         + "OR LOWER(c.description) LIKE LOWER(CONCAT('%', :kw, '%'))")
    List<Category> searchByKeyword(@Param("kw") String keyword);

    @Query(
        value = "SELECT * FROM categories WHERE MATCH(name, description) AGAINST(:booleanQuery IN BOOLEAN MODE)",
        nativeQuery = true
    )
    List<Category> fullTextSearch(@Param("booleanQuery") String booleanQuery);
}

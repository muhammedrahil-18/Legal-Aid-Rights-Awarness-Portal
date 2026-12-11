package com.legalaid.portal.repository;

import com.legalaid.portal.entity.Resource;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ResourceRepository extends JpaRepository<Resource, Long> {

    Page<Resource> findByResourceTypeIgnoreCase(String resourceType, Pageable pageable);

    List<Resource> findByResourceTypeInIgnoreCase(List<String> resourceTypes);

    @Query("SELECT r FROM Resource r WHERE LOWER(r.organisationName) LIKE LOWER(CONCAT('%', :kw, '%')) "
         + "OR LOWER(r.description) LIKE LOWER(CONCAT('%', :kw, '%'))")
    List<Resource> searchByKeyword(@Param("kw") String keyword);

    @Query(
        value = "SELECT * FROM resources WHERE MATCH(organisation_name, description) AGAINST(:booleanQuery IN BOOLEAN MODE)",
        nativeQuery = true
    )
    List<Resource> fullTextSearch(@Param("booleanQuery") String booleanQuery);
}

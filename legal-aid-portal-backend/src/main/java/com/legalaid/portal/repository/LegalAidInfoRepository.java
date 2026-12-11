package com.legalaid.portal.repository;

import com.legalaid.portal.entity.LegalAidInfo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LegalAidInfoRepository extends JpaRepository<LegalAidInfo, Long> {

    List<LegalAidInfo> findAllByOrderByDisplayOrderAscIdAsc();

    List<LegalAidInfo> findBySectionTypeOrderByDisplayOrderAscIdAsc(String sectionType);

    @Query("SELECT l FROM LegalAidInfo l WHERE LOWER(l.title) LIKE LOWER(CONCAT('%', :kw, '%')) "
         + "OR LOWER(l.content) LIKE LOWER(CONCAT('%', :kw, '%'))")
    List<LegalAidInfo> searchByKeyword(@Param("kw") String keyword);

    @Query(
        value = "SELECT * FROM legal_aid_info WHERE MATCH(title, content) AGAINST(:booleanQuery IN BOOLEAN MODE)",
        nativeQuery = true
    )
    List<LegalAidInfo> fullTextSearch(@Param("booleanQuery") String booleanQuery);
}

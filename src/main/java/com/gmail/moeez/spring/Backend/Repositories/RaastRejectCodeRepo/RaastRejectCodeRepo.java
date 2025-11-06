package com.gmail.moeez.spring.Backend.Repositories.RaastRejectCodeRepo;

import com.gmail.moeez.spring.Backend.Models.RaastRejectCode.RaastRejectCode;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
/**
 * Created by Samreen Koondhar on 23/10/2025.
 */
@Transactional
@Repository
public interface RaastRejectCodeRepo extends JpaRepository<RaastRejectCode, Long> {

    @Query("select rrc from RaastRejectCode rrc " +
            "WHERE (:systemRespCodeFilter is null or UPPER(rrc.systemRespCode) LIKE UPPER(CONCAT('%', :systemRespCodeFilter, '%'))) " +
            "AND (:codeFilter is null or UPPER(rrc.code) LIKE UPPER(CONCAT('%', :codeFilter, '%'))) " +
            "AND (:descriptionFilter is null or UPPER(rrc.description) LIKE UPPER(CONCAT('%', :descriptionFilter, '%'))) " +
            "order by rrc.id desc"
    )
    List<RaastRejectCode> findRaastRejectCodesByAllFilters(
            @Param("systemRespCodeFilter") String systemRespCodeFilter,
            @Param("codeFilter") String codeFilter,
            @Param("descriptionFilter") String descriptionFilter,
            Pageable pageable);

    @Query("select count(rrc) from RaastRejectCode rrc " +
            "WHERE (:systemRespCodeFilter is null or UPPER(rrc.systemRespCode) LIKE UPPER(CONCAT('%', :systemRespCodeFilter, '%'))) " +
            "AND (:codeFilter is null or UPPER(rrc.code) LIKE UPPER(CONCAT('%', :codeFilter, '%'))) " +
            "AND (:descriptionFilter is null or UPPER(rrc.description) LIKE UPPER(CONCAT('%', :descriptionFilter, '%'))) "
    )
    Integer countRaastRejectCodesByAllFilters(
            @Param("systemRespCodeFilter") String systemRespCodeFilter,
            @Param("codeFilter") String codeFilter,
            @Param("descriptionFilter") String descriptionFilter);

    // --- Bulk Export/Download Method Added by Samreen Koondhar on 05/11/2025 ---
    @Query("select rrc from RaastRejectCode rrc " +
            "WHERE (:systemRespCodeFilter is null or UPPER(rrc.systemRespCode) LIKE UPPER(CONCAT('%', :systemRespCodeFilter, '%'))) " +
            "AND (:codeFilter is null or UPPER(rrc.code) LIKE UPPER(CONCAT('%', :codeFilter, '%'))) " +
            "AND (:descriptionFilter is null or UPPER(rrc.description) LIKE UPPER(CONCAT('%', :descriptionFilter, '%'))) " +
            "order by rrc.id desc"
    )
    List<RaastRejectCode> findAllForDownload(
            @Param("systemRespCodeFilter") String systemRespCodeFilter,
            @Param("codeFilter") String codeFilter,
            @Param("descriptionFilter") String descriptionFilter);
    // end ------------------------------------------------------------------------
}
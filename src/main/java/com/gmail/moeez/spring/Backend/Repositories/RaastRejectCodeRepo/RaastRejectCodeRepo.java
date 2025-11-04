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

    // NOTE: Aapke purane methods (findRaastRejectCodesBySearchKey aur countRaastRejectCodesBySearchKey)
    // ko naye methods se replace kar diya gaya hai, taaki RaastRejectCodeImplementation ke naye calls
    // (findRaastRejectCodesByAllFilters aur countRaastRejectCodesByAllFilters) ko support mil sake.

    // 1. Filtering aur Paging ke liye method
    // Teenon fields par alag-alag filters lagane ke liye query update ki gayi hai.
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


    // 2. Counting ke liye method
    @Query("select count(rrc) from RaastRejectCode rrc " +
            "WHERE (:systemRespCodeFilter is null or UPPER(rrc.systemRespCode) LIKE UPPER(CONCAT('%', :systemRespCodeFilter, '%'))) " +
            "AND (:codeFilter is null or UPPER(rrc.code) LIKE UPPER(CONCAT('%', :codeFilter, '%'))) " +
            "AND (:descriptionFilter is null or UPPER(rrc.description) LIKE UPPER(CONCAT('%', :descriptionFilter, '%'))) "
    )
    Integer countRaastRejectCodesByAllFilters(
            @Param("systemRespCodeFilter") String systemRespCodeFilter,
            @Param("codeFilter") String codeFilter,
            @Param("descriptionFilter") String descriptionFilter);
}
package com.gmail.moeez.spring.Backend.Repositories.RaastAccessTokenRepository;

import com.gmail.moeez.spring.Backend.Models.RaastAccessToken.RaastAccessToken;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Created By Samreen Koondhar on 2025/10/1.
 */

@Transactional
@Repository
public interface RaastAccessTokenRepository extends JpaRepository<RaastAccessToken, Long> {

    @Query("SELECT r FROM RaastAccessToken r " +
            "WHERE (:createdDateStart IS NULL OR r.createdDate >= :createdDateStart) " +
            "AND (:createdDateEnd IS NULL OR r.createdDate <= :createdDateEnd) " +
            "AND (:createdTimeStart IS NULL OR r.createdTime >= :createdTimeStart) " +
            "AND (:createdTimeEnd IS NULL OR r.createdTime <= :createdTimeEnd) " +
            "AND (:isExpired IS NULL OR r.isExpired = :isExpired) " +
            "ORDER BY r.id DESC"
    )
    List<RaastAccessToken> findRaastAccessTokensByFilters(
            @Param("createdDateStart") Long createdDateStart,
            @Param("createdDateEnd") Long createdDateEnd,
            @Param("createdTimeStart") Long createdTimeStart,
            @Param("createdTimeEnd") Long createdTimeEnd,
            @Param("isExpired") Integer isExpired,
            Pageable pageable);

    @Query("SELECT COUNT(r) FROM RaastAccessToken r " +
            "WHERE (:createdDateStart IS NULL OR r.createdDate >= :createdDateStart) " +
            "AND (:createdDateEnd IS NULL OR r.createdDate <= :createdDateEnd) " +
            "AND (:createdTimeStart IS NULL OR r.createdTime >= :createdTimeStart) " +
            "AND (:createdTimeEnd IS NULL OR r.createdTime <= :createdTimeEnd) " +
            "AND (:isExpired IS NULL OR r.isExpired = :isExpired) "
    )
    Integer countRaastAccessTokensByFilters(
            @Param("createdDateStart") Long createdDateStart,
            @Param("createdDateEnd") Long createdDateEnd,
            @Param("createdTimeStart") Long createdTimeStart,
            @Param("createdTimeEnd") Long createdTimeEnd,
            @Param("isExpired") Integer isExpired);

    // --- BULK DOWNLOAD METHOD Added by Samreen koondhar on 05/11/2025 ---

    @Query("SELECT r FROM RaastAccessToken r " +
            "WHERE (:createdDateStart IS NULL OR r.createdDate >= :createdDateStart) " +
            "AND (:createdDateEnd IS NULL OR r.createdDate <= :createdDateEnd) " +
            "AND (:createdTimeStart IS NULL OR r.createdTime >= :createdTimeStart) " +
            "AND (:createdTimeEnd IS NULL OR r.createdTime <= :createdTimeEnd) " +
            "AND (:isExpired IS NULL OR r.isExpired = :isExpired) " +
            "ORDER BY r.id DESC"
    )
    List<RaastAccessToken> findAllForDownload(
            @Param("createdDateStart") Long createdDateStart,
            @Param("createdDateEnd") Long createdDateEnd,
            @Param("createdTimeStart") Long createdTimeStart,
            @Param("createdTimeEnd") Long createdTimeEnd,
            @Param("isExpired") Integer isExpired
    );

    // end ------------------------------------------------------------------
}
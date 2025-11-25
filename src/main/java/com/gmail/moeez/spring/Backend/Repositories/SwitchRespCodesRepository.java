package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SwitchRespCodesRepository extends JpaRepository<SwitchRespCodes, Long> {

    // --- Query 1: findAllSwitchRespCodes (with filters) ---
    @Query("select switchRespCodes from SwitchRespCodes switchRespCodes " +
            " where ((:displayName is null or lower(switchRespCodes.displayName) like lower (concat('%', :displayName, '%')))" +
            "and (:englishDescription is null or lower(switchRespCodes.description) like lower (concat('%', :englishDescription, '%')))" +
            // Removed: "and (:frenchDescription is null or lower(switchRespCodes.fraDescription) like lower (concat('%', :frenchDescription, '%')))" +
            "and (:code is null or switchRespCodes.code=:code))"
    )
    List<SwitchRespCodes> findAllSwitchRespCodes(@Param("displayName") String displayName,
                                                 @Param("code") String code,
                                                 @Param("englishDescription") String englishDescription,
                                                 // Removed: @Param("frenchDescription") String frenchDescription,
                                                 Pageable pageable);


    // --- Query 2: countAllBy (with filters) ---
    @Query("select count(switchRespCodes) from SwitchRespCodes switchRespCodes " +
            " where ((:displayName is null or lower(switchRespCodes.displayName) like lower (concat('%', :displayName, '%')))" +
            "and (:englishDescription is null or lower(switchRespCodes.description) like lower (concat('%', :englishDescription, '%')))" +
            // Removed: "and (:frenchDescription is null or lower(switchRespCodes.fraDescription) like lower (concat('%', :frenchDescription, '%')))" +
            "and (:code is null or switchRespCodes.code=:code))"
    )
    Integer countAllBy(@Param("displayName") String displayName,
                       @Param("code") String code,
                       @Param("englishDescription") String englishDescription); // Removed: @Param("frenchDescription") String frenchDescription


    @Query("select switchRespCodes from SwitchRespCodes switchRespCodes " +
            " where (:codeOrDescription is null or lower(switchRespCodes.description) like lower(concat('%', :codeOrDescription, '%')))" +
            "or (:codeOrDescription is null or switchRespCodes.code = :codeOrDescription)" +
            "or (:codeOrDescription is null or concat(switchRespCodes.code,' - ',switchRespCodes.description) =:codeOrDescription)"
//            "or switchRespCodes.code = :codeOrDescription " +
    )
    List<SwitchRespCodes> findAllSwitchRespCodes(@Param("codeOrDescription") String codeOrDescription, Pageable pageable);

    @Query("select count(switchRespCodes) from SwitchRespCodes switchRespCodes " +
            " where (:codeOrDescription is null or lower(switchRespCodes.description) like lower(concat('%', :codeOrDescription, '%')))" +
            "or (:codeOrDescription is null or switchRespCodes.code = :codeOrDescription)" +
            "or (:codeOrDescription is null or concat(switchRespCodes.code,' - ',switchRespCodes.description) =:codeOrDescription)"
//            "or switchRespCodes.code = :codeOrDescription " +
    )
    Integer countAllBy(@Param("codeOrDescription") String codeOrDescription);


    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen koondhar 06/11/2025----START ---

    @Query("select switchRespCodes from SwitchRespCodes switchRespCodes " +
            " where ((:displayName is null or lower(switchRespCodes.displayName) like lower (concat('%', :displayName, '%')))" +
            "and (:englishDescription is null or lower(switchRespCodes.description) like lower (concat('%', :englishDescription, '%')))" +
            "and (:code is null or switchRespCodes.code=:code))"
    )
    List<SwitchRespCodes> findAllForDownload(@Param("displayName") String displayName,
                                             @Param("code") String code,
                                             @Param("englishDescription") String englishDescription); // Pageable removed for bulk export
    // --- BULK EXPORT/DOWNLOAD METHOD Added by Samreen koondhar 06/11/2025----END ---

}
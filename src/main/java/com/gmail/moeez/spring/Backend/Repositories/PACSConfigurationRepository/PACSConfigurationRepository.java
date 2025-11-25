package com.gmail.moeez.spring.Backend.Repositories.PACSConfigurationRepository;


import com.gmail.moeez.spring.Backend.Models.PACSConfiguration.PACSConfiguration;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Samreen Koondhar on 2025/09/29.
 */
@Transactional
@Repository
public interface PACSConfigurationRepository extends JpaRepository<PACSConfiguration, Long> {

    List<PACSConfiguration> findAll();

    @Query("select entity from PACSConfiguration entity " +
            " where (:reqType is null or lower(entity.reqType) like concat('%',lower(:reqType),'%'))" +
            " and (:origMsgType is null or lower(entity.origMsgType) like concat('%',lower(:origMsgType),'%'))" +
            " and (:tranStatus is null or lower(entity.tranStatus) like concat('%',lower(:tranStatus),'%'))" +
            " and (:reasonCode is null or lower(entity.reasonCode) like concat('%',lower(:reasonCode),'%'))" +
            " and (:isEnabled is null or entity.isEnabled = :isEnabled)" +
            " and (:actionRevert is null or entity.actionRevert = :actionRevert)" +
            " order by entity.id desc"
    )
    List<PACSConfiguration> findAllPACSConfig(@Param("reqType") String reqType,
                                              @Param("origMsgType") String origMsgType,
                                              @Param("tranStatus") String tranStatus,
                                              @Param("reasonCode") String reasonCode,
                                              @Param("isEnabled") Integer isEnabled,
                                              @Param("actionRevert") Integer actionRevert,
                                              Pageable pageable);

    @Query("select count(entity) from PACSConfiguration entity " +
            " where (:reqType is null or lower(entity.reqType) like concat('%',lower(:reqType),'%'))" +
            " and (:origMsgType is null or lower(entity.origMsgType) like concat('%',lower(:origMsgType),'%'))" +
            " and (:tranStatus is null or lower(entity.tranStatus) like concat('%',lower(:tranStatus),'%'))" +
            " and (:reasonCode is null or lower(entity.reasonCode) like concat('%',lower(:reasonCode),'%'))" +
            " and (:isEnabled is null or entity.isEnabled = :isEnabled)" +
            " and (:actionRevert is null or entity.actionRevert = :actionRevert)"
    )
    Integer countAllBy(@Param("reqType") String reqType,
                       @Param("origMsgType") String origMsgType,
                       @Param("tranStatus") String tranStatus,
                       @Param("reasonCode") String reasonCode,
                       @Param("isEnabled") Integer isEnabled,
                       @Param("actionRevert") Integer actionRevert);

    // --- Bulk Export/Download Method Added by Samreen Koondhar on 05/11/2025 ---
    @Query("select entity from PACSConfiguration entity " +
            " where (:reqType is null or lower(entity.reqType) like concat('%',lower(:reqType),'%'))" +
            " and (:origMsgType is null or lower(entity.origMsgType) like concat('%',lower(:origMsgType),'%'))" +
            " and (:tranStatus is null or lower(entity.tranStatus) like concat('%',lower(:tranStatus),'%'))" +
            " and (:reasonCode is null or lower(entity.reasonCode) like concat('%',lower(:reasonCode),'%'))" +
            " and (:isEnabled is null or entity.isEnabled = :isEnabled)" +
            " and (:actionRevert is null or entity.actionRevert = :actionRevert)" +
            " order by entity.id desc"
    )
    List<PACSConfiguration> findAllPACSConfigForDownload(
            @Param("reqType") String reqType,
            @Param("origMsgType") String origMsgType,
            @Param("tranStatus") String tranStatus,
            @Param("reasonCode") String reasonCode,
            @Param("isEnabled") Integer isEnabled,
            @Param("actionRevert") Integer actionRevert);
    // end ------------------------------------------------------------------------

    PACSConfiguration findByReqType(String reqType);
}
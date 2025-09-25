package com.gmail.moeez.spring.Backend.Repositories;

//        import com.gmail.moeez.spring.Backend.Models.CMS.DeviceBindMakerCheckerHistory;

import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Transactional
@Repository
public interface MWCustDeviceBindLogRepository extends JpaRepository<MWCustDeviceBindLog, Long> {

    List<MWCustDeviceBindLog> findAll();

    @Query("select entity from MWCustDeviceBindLog entity where entity.deviceId in :deviceIds")
    List<MWCustDeviceBindLog> findByDeviceIds(@Param("deviceIds") List<Long> deviceIds);

    @Modifying
    @Query("delete from MWCustDeviceBindLog entity where entity.deviceId.id = :deviceId")
    void deleteByDeviceId(@Param("deviceId") Long deviceId);



    @Query("select entity from MWCustDeviceBindLog entity " +
            "where (:createFromDate is null or entity.createDate >= :createFromDate) " +
            "and (:createToDate is null or entity.createDate <= :createToDate) " +
            "and (:status is null or lower(entity.status) like concat('%', lower(:status), '%')) " +
            "and (:customerId is null or str(entity.customerId.id) like concat('%', :customerId, '%')) "
    )
    List<MWCustDeviceBindLog> findAllCustDeviceBindLog(
            @Param("createFromDate") LocalDate createFromDate,
            @Param("createToDate") LocalDate createToDate,
            @Param("status") String status,
            @Param("customerId") String customerId,
            Pageable pageable
    );

    @Query("select count(entity) from MWCustDeviceBindLog entity " +
            "where (:createFromDate is null or entity.createDate >= :createFromDate) " +
            "and (:createToDate is null or entity.createDate <= :createToDate) " +
            "and (:status is null or lower(entity.status) like concat('%', lower(:status), '%')) " +
            "and (:customerId is null or str(entity.customerId.id) like concat('%', :customerId, '%')) "
    )
    Integer countAllBy(
            @Param("createFromDate") LocalDate createFromDate,
            @Param("createToDate") LocalDate createToDate,
            @Param("status") String status,
            @Param("customerId") String customerId
    );

}

package com.gmail.moeez.spring.Backend.Repositories;

//        import com.gmail.moeez.spring.Backend.Models.CMS.DeviceBindMakerCheckerHistory;

import com.gmail.moeez.spring.Backend.Models.Customer.CustomerConfig;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceDeleteMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface MWCustDeviceLogRepository extends JpaRepository<MWCustDeviceLog, Long> {



    @Query("select entity from MWCustDeviceLog entity where entity.customerId = :customerId")
    List<MWCustDeviceLog> findByCustomerId(@Param("customerId") Long customerId);

    @Query("select entity from MWCustDeviceLog entity where entity.id = :id ")
    MWCustDeviceLog findByDevice(@Param("id") Long id);

    @Query("SELECT DISTINCT d FROM MWCustDeviceLog d ORDER BY d.deviceModel ASC")
    List<MWCustDeviceLog> findDistinctDevices();

    @Query("SELECT COUNT(DISTINCT d.deviceId) FROM MWCustDeviceLog d")
    Integer countDistinctDevices();

    ////// added by fatima 18/6/25 /////////
    @Query("select entity from MWCustDeviceLog entity " +
            "where (:deviceId is null or lower(entity.deviceId) like concat('%', lower(:deviceId), '%')) " +
            "and (:customerId is null or entity.customerId.id = :customerId) " +
            "order by entity.id desc")
    List<MWCustDeviceLog> findAllDeviceLogs(@Param("deviceId") String deviceId,
                                            @Param("customerId") Long customerId,
                                            Pageable pageable);

    @Query("select count(entity) from MWCustDeviceLog entity " +
            "where (:deviceId is null or lower(entity.deviceId) like concat('%', lower(:deviceId), '%')) " +
            "and (:customerId is null or entity.customerId.id = :customerId)")
    Integer countAllDeviceLogs(@Param("deviceId") String deviceId,
                               @Param("customerId") Long customerId);

    ////// added by fatima 18/6/25 /////////

}

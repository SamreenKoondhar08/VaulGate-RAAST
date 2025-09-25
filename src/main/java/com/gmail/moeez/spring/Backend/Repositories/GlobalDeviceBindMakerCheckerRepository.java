package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceDeleteMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.GlobalDeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface GlobalDeviceBindMakerCheckerRepository extends JpaRepository<GlobalDeviceBindMakerCheckerHistory, Long> {

    @Query("select entity from GlobalDeviceBindMakerCheckerHistory entity WHERE" +
            "(entity.checkerStatus = '0') AND" +
            "(entity.makerUsername <> :name)")


//    )

    List<GlobalDeviceBindMakerCheckerHistory> findGlobalDeviceBindMCH(@Param("name")String name);

    @Query("select count(entity) from GlobalDeviceBindMakerCheckerHistory entity WHERE" +
            "(entity.checkerStatus = '0') AND" +
            "(entity.makerUsername <> :name)")



    Integer countGlobalDeviceBindMCH(@Param("name")String name);

    @Query("select entity from GlobalDeviceBindMakerCheckerHistory entity WHERE" +
            "(entity.checkerStatus = '0') "

    )

    GlobalDeviceBindMakerCheckerHistory findGlobalDeviceBindPendingChecker();

}

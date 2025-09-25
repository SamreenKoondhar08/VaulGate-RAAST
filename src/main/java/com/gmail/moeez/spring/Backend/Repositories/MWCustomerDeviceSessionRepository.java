package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerDeviceSessionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface MWCustomerDeviceSessionRepository extends JpaRepository<MWCustomerDeviceSessionLog, Long> {


    @Query("Select entity from MWCustomerDeviceSessionLog entity where entity.isExpired = false")
    List<MWCustomerDeviceSessionLog> findAllActiveSession();

    @Query("Select entity from MWCustomerDeviceSessionLog entity where entity.isExpired = false and entity.customer = :customer")
    List<MWCustomerDeviceSessionLog> findIsCustomerActive(@Param("customer")MWCustomer customer);

  //  @Query("select count(entity) from MWCustomerDeviceSessionLog entity WHERE entity.isExpired = false ")
   @Query ("select  count(entity) from MWCustomerDeviceSessionLog entity where entity.expiredatetime>=sysdate and entity.isExpired=false")
//  @Query ("select  count(entity) from MWCustomerDeviceSessionLog entity where entity.expiredatetime>=to_char(sysdate,'yyyyMMddHH24miss') and entity.isExpired=false")
    Integer countAllCustomerLogin();


}

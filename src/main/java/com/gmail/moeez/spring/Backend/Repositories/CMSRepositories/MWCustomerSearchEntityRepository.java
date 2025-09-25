package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindLog;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindMakerCheckerHistory;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface MWCustomerSearchEntityRepository extends JpaRepository<MWCustomerSearchEntity, Long> {

    List<MWCustomerSearchEntity> findAll();
    long count();

    /////////////////////////////////////////////////////////////////////////////////////////////////////////
    /*
    Customer page filter queries
     */

    @Query("select entity from MWCustomerSearchEntity entity " +
            "WHERE" +
            "(:firstname is null or lower(entity.firstname) like lower(concat('%', :firstname,'%')))" +
            "and (:lastname is null or lower(entity.lastname) like lower(concat('%', :lastname, '%')))" +
            "and (:cnic is null or entity.cnic = :cnic)" +
            "and (:MobileNumber is null or entity.MobileNumber = :MobileNumber)" +
            "and (:customerStatus is null or entity.Status = :customerStatus)" +
            "and (:firstLogin is null or entity.firstLogin = :firstLogin)" +
            "and (:isMigrated is null or entity.isMigrated = :isMigrated)" +
            "and (:isMigrateActive is null or entity.isMigratedActive = :isMigrateActive)" +

            "and (:hasWallet is null or entity.hasWallet = :hasWallet)" +
            "and (:migrateBalanceEnabled is null or entity.migrateBalanceEnabled = :migrateBalanceEnabled)" +
            " order by entity.id desc"
    )
    List<MWCustomerSearchEntity> findByFilterCriteria(
            @Param("firstname") String firstname,
            @Param("lastname") String lastname,
            @Param("cnic") String cnic,
            @Param("customerStatus") String customerStatus,
            @Param("isMigrateActive") String isMigrateActive,
            @Param("isMigrated") String isMigrated,
            @Param("firstLogin") String firstLogin,
            @Param("MobileNumber") String MobileNumber,
            @Param("hasWallet") String hasWallet,
            @Param("migrateBalanceEnabled") String migrateBalanceEnabled,
            Pageable sort
    );


    @Query("select entity from MWCustomerSearchEntity entity " +
            "WHERE" +

            " (:MobileNumber is null or entity.MobileNumber = :MobileNumber)" +

            " order by entity.id desc"
    )
    List<MWCustomerSearchEntity> findByNumber(

            @Param("MobileNumber") String MobileNumber,
            Pageable sort
    );
//    huz
//    @Query("select entity from MWCustomerSearchEntity entity " +
//            "WHERE" +
//            " (:MobileNumber is null or entity.MobileNumber = :MobileNumber)" +
//            " order by entity.id desc")
//    List<MWCustomerSearchEntity> findDevices(
//
//            @Param("MobileNumber") String MobileNumber,
//            Pageable sort
//    );
//    x-huz-x

    @Query("SELECT entity FROM MWCustomerSearchEntity entity " +
            "WHERE (:MobileNumber IS NULL OR entity.MobileNumber = :MobileNumber) " +
            "AND NOT EXISTS ( " +
            "  SELECT d FROM DeviceBindMakerCheckerHistory d " +
            "  WHERE d.mobileNo = entity.MobileNumber " +
            ") " +
            "ORDER BY entity.id DESC")

    List<MWCustomerSearchEntity> findByNumberJoin(
            @Param("MobileNumber") String mobileNumber,
            Pageable pageable
    );





    @Query("select count(entity) from MWCustomerSearchEntity entity " +
            "WHERE" +
            "(:firstname is null or lower(entity.firstname) like lower(concat('%', :firstname,'%')))" +
            "and (:lastname is null or lower(entity.lastname) like lower(concat('%', :lastname, '%')))" +
            "and (:cnic is null or entity.cnic = :cnic)" +
            "and (:MobileNumber is null or entity.MobileNumber = :MobileNumber)" +
            "and (:customerStatus is null or entity.Status = :customerStatus)" +
            "and (:firstLogin is null or entity.firstLogin = :firstLogin)" +
            "and (:isMigrated is null or entity.isMigrated = :isMigrated)" +
            "and (:isMigrateActive is null or entity.isMigratedActive = :isMigrateActive)" +
            "and (:hasWallet is null or entity.hasWallet = :hasWallet)" +
            "and (:migrateBalanceEnabled is null or entity.migrateBalanceEnabled = :migrateBalanceEnabled)"
//            + "and entity.customerType = 'CUSTOMER'"
    )
    Integer countFindByFilterCriteria(
            @Param("firstname") String firstname,
            @Param("lastname") String lastname,
            @Param("cnic") String cnic,
            @Param("customerStatus") String customerStatus,
            @Param("isMigrateActive") String isMigrateActive,
            @Param("isMigrated") String isMigrated,
            @Param("firstLogin") String firstLogin,
            @Param("MobileNumber") String MobileNumber,
            @Param("hasWallet") String hasWallet,
            @Param("migrateBalanceEnabled") String migrateBalanceEnabled
    );

    @Query("select count(entity) from MWCustomerSearchEntity entity " +
            "WHERE" +

            " (:MobileNumber is null or entity.MobileNumber = :MobileNumber)"
//            + "and entity.customerType = 'CUSTOMER'"
    )
    Integer countFindByNumber(

            @Param("MobileNumber") String MobileNumber

    );

//    @Query("select bindLog from MWCustDeviceBindLog bindLog " +
//            "join bindLog.deviceId device " +
//            "join device.customerId customer " +
//            "where entity.mobileNumber = :mobileNumber")
//    List<MWCustDeviceBindLog> findDevices(@Param("mobileNumber") String mobileNumber, Pageable pageable);



}

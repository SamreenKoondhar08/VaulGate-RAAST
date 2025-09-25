package com.gmail.moeez.spring.Backend.Repositories;

//        import com.gmail.moeez.spring.Backend.Models.CMS.DeviceDeleteMakerCheckerHistory;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceDeleteMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface DeviceDeleteRepository extends JpaRepository<DeviceDeleteMakerCheckerHistory, Long> {


    @Query("select entity from DeviceDeleteMakerCheckerHistory entity WHERE" +
            " (:MobileNumber is null or entity.mobileNo = :MobileNumber) and" +
            "(entity.maker_id = '1') and" +
            "(entity.checkerstatus is null)"
//            +
//            " order by entity.id desc"
    )
    List<DeviceDeleteMakerCheckerHistory> findByNumberCheckerFilter(

            @Param("MobileNumber") String MobileNumber
//            Pageable sort
    );
    @Query("select count(entity) from DeviceDeleteMakerCheckerHistory entity WHERE" +
            " (:MobileNumber is null or entity.mobileNo = :MobileNumber) and" +
            "(entity.maker_id = '1')")
    Integer countFindNumberCheckerFilter(@Param("MobileNumber") String MobileNumber);


    @Query("select entity from DeviceDeleteMakerCheckerHistory entity where entity.customerID = :customerId")
    DeviceDeleteMakerCheckerHistory findByNumberChecker(@Param("customerId") String customerId);

    @Query("select entity from DeviceDeleteMakerCheckerHistory entity where entity.customerID = :customerId " +
            "and (:deviceId is null or entity.deviceId = :deviceId)" +
            "and (entity.checkerstatus is null)")

    DeviceDeleteMakerCheckerHistory findByDeviceId(@Param("customerId") String customerId,
                                                   MWCustDeviceLog deviceId);

    @Query("select entity from MWCustDeviceLog entity where entity.id = :id ")

    MWCustDeviceLog findByDevice(@Param("id") Long id);


//    @Modifying
//    @Query("update DeviceDeleteMakerCheckerHistory entity set entity.maker_id= null where entity.id = :id")
//
//
//    int update(Long id);

    //    @Query("select entity from MWCustomer entity where entity.id = :userId")
//    MWCustomer findCustomerViaUserId(@Param("userId") String userId);
//
//    Integer countAllBy(@Param("userId") String userId);

//    List<DeviceDeleteMakerCheckerHistory> findAll();
//
//    @Query("select entity from DeviceDeleteMakerCheckerHistory entity " +
//            " where (:usernameOrFirstName is null or lower(concat(entity.firstname,' ',entity.lastname)) like concat('%', lower(:usernameOrFirstName), '%'))" +
//            " or (:usernameOrFirstName is null or lower(entity.username) like concat('%', lower(:usernameOrFirstName), '%'))" +
//            " or (:usernameOrFirstName is null or entity.MobileNumber =:usernameOrFirstName)"
//    )
//    List<DeviceDeleteMakerCheckerHistory> findCustomerViaUserId(@Param("userId") String userId, Pageable pageable);


//    @Query("select count(entity) from DeviceDeleteMakerCheckerHistory entity " +
//            " where (:usernameOrFirstName is null or lower(concat(entity.firstname,' ',entity.lastname)) like concat('%', lower(:usernameOrFirstName), '%'))" +
//            " or (:usernameOrFirstName is null or lower(entity.username) like concat('%', lower(:usernameOrFirstName), '%'))" +
//            " or (:usernameOrFirstName is null or entity.MobileNumber =:usernameOrFirstName)"
//    )

//
//
//    //////////////////////////////////////////////////////////////////////
//
//    @Query("select entity from DeviceDeleteMakerCheckerHistory entity " +
//            " where " +
//            " entity.isMigratedActive= '1'" +
//            " and ((:usernameOrFirstName is null or lower(concat(entity.firstname,' ',entity.lastname)) like concat('%', lower(:usernameOrFirstName), '%'))" +
//            " or (:usernameOrFirstName is null or lower(entity.username) like concat('%', lower(:usernameOrFirstName), '%'))" +
//            " or (:usernameOrFirstName is null or entity.MobileNumber =:usernameOrFirstName))"
//    )
//    List<DeviceDeleteMakerCheckerHistory> findAllDeviceDeleteMakerCheckerHistoryIsMigratedActive(@Param("usernameOrFirstName") String usernameOrFirstName, Pageable pageable);



//////////////////////////////////////////////////////////////////////////////////////////////


}

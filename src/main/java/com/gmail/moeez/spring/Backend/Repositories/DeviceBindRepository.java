package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.CustomerSendSecurityQuestionsHistory;
//        import com.gmail.moeez.spring.Backend.Models.CMS.DeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindMakerCheckerHistory;
//        import com.gmail.moeez.spring.Backend.Models.CMS.DeviceBindMakerCheckerHistorySearchEntity;
import com.gmail.moeez.spring.Backend.Models.User.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Transactional
@Repository
public interface DeviceBindRepository extends JpaRepository<DeviceBindMakerCheckerHistory, Long> {


        @Query("select entity from DeviceBindMakerCheckerHistory entity WHERE " +
                "(:MobileNumber is null or entity.mobileNo = :MobileNumber) and " +
                "(entity.maker_id = '1')  and " +
                "(entity.checkerstatus is null)")
            //                "(entity.checkerstatus <> '1')")
          //  "(entity.checkerstatus != '1')")


    List<DeviceBindMakerCheckerHistory> findByNumberCheckerFilter(

            @Param("MobileNumber") String MobileNumber
//            Pageable sort
    );
    @Query("select count(entity) from DeviceBindMakerCheckerHistory entity WHERE" +
            " (:MobileNumber is null or entity.mobileNo = :MobileNumber) and" +
            "(entity.maker_id = '1')")
    Integer countFindNumberCheckerFilter(@Param("MobileNumber") String MobileNumber);


//    @Query("select entity from DeviceBindMakerCheckerHistory entity where entity.mobileNo = :mobilenumber"
//            and entity.checkerstatus is null or =  '1')
    @Query("select entity from DeviceBindMakerCheckerHistory entity where entity.mobileNo = :mobilenumber " +
            "and (entity.checkerstatus is null or entity.checkerstatus = '0')")
    DeviceBindMakerCheckerHistory findByNumberChecker(@Param("mobilenumber") String mobilenumber);

//    @Modifying
//    @Query("update DeviceBindMakerCheckerHistory entity set entity.maker_id= null where entity.id = :id")
//
//
//    int update(Long id);

    //    @Query("select entity from MWCustomer entity where entity.id = :userId")
//    MWCustomer findCustomerViaUserId(@Param("userId") String userId);
//
//    Integer countAllBy(@Param("userId") String userId);

//    List<DeviceBindMakerCheckerHistory> findAll();
//
//    @Query("select entity from DeviceBindMakerCheckerHistory entity " +
//            " where (:usernameOrFirstName is null or lower(concat(entity.firstname,' ',entity.lastname)) like concat('%', lower(:usernameOrFirstName), '%'))" +
//            " or (:usernameOrFirstName is null or lower(entity.username) like concat('%', lower(:usernameOrFirstName), '%'))" +
//            " or (:usernameOrFirstName is null or entity.MobileNumber =:usernameOrFirstName)"
//    )
//    List<DeviceBindMakerCheckerHistory> findCustomerViaUserId(@Param("userId") String userId, Pageable pageable);


//    @Query("select count(entity) from DeviceBindMakerCheckerHistory entity " +
//            " where (:usernameOrFirstName is null or lower(concat(entity.firstname,' ',entity.lastname)) like concat('%', lower(:usernameOrFirstName), '%'))" +
//            " or (:usernameOrFirstName is null or lower(entity.username) like concat('%', lower(:usernameOrFirstName), '%'))" +
//            " or (:usernameOrFirstName is null or entity.MobileNumber =:usernameOrFirstName)"
//    )

//
//
//    //////////////////////////////////////////////////////////////////////
//
//    @Query("select entity from DeviceBindMakerCheckerHistory entity " +
//            " where " +
//            " entity.isMigratedActive= '1'" +
//            " and ((:usernameOrFirstName is null or lower(concat(entity.firstname,' ',entity.lastname)) like concat('%', lower(:usernameOrFirstName), '%'))" +
//            " or (:usernameOrFirstName is null or lower(entity.username) like concat('%', lower(:usernameOrFirstName), '%'))" +
//            " or (:usernameOrFirstName is null or entity.MobileNumber =:usernameOrFirstName))"
//    )
//    List<DeviceBindMakerCheckerHistory> findAllDeviceBindMakerCheckerHistoryIsMigratedActive(@Param("usernameOrFirstName") String usernameOrFirstName, Pageable pageable);



//////////////////////////////////////////////////////////////////////////////////////////////


}

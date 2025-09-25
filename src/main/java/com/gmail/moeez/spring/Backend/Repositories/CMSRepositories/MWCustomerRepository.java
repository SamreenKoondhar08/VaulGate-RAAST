package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindLog;
import com.gmail.moeez.spring.Backend.Models.CMS.CustomerSendSecurityQuestionsHistory;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
import com.gmail.moeez.spring.Backend.Models.User.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Transactional
@Repository
public interface MWCustomerRepository extends JpaRepository<MWCustomer, Long> {

    List<MWCustomer> findAll();

    @Query("select entity from MWCustomer entity " +
            " where (:usernameOrFirstName is null or lower(concat(entity.firstname,' ',entity.lastname)) like concat('%', lower(:usernameOrFirstName), '%'))" +
            " or (:usernameOrFirstName is null or lower(entity.username) like concat('%', lower(:usernameOrFirstName), '%'))" +
            " or (:usernameOrFirstName is null or entity.MobileNumber =:usernameOrFirstName)"
    )
    List<MWCustomer> findAllMWCustomer(@Param("usernameOrFirstName") String usernameOrFirstName, Pageable pageable);

    @Query("select count(entity) from MWCustomer entity " +
            " where (:usernameOrFirstName is null or lower(concat(entity.firstname,' ',entity.lastname)) like concat('%', lower(:usernameOrFirstName), '%'))" +
            " or (:usernameOrFirstName is null or lower(entity.username) like concat('%', lower(:usernameOrFirstName), '%'))" +
            " or (:usernameOrFirstName is null or entity.MobileNumber =:usernameOrFirstName)"
    )
    Integer countAllBy(@Param("usernameOrFirstName") String usernameOrFirstName);


    //////////////////////////////////////////////////////////////////////

    @Query("select entity from MWCustomer entity " +
            " where " +
            " entity.isMigratedActive= '1'" +
            " and ((:usernameOrFirstName is null or lower(concat(entity.firstname,' ',entity.lastname)) like concat('%', lower(:usernameOrFirstName), '%'))" +
            " or (:usernameOrFirstName is null or lower(entity.username) like concat('%', lower(:usernameOrFirstName), '%'))" +
            " or (:usernameOrFirstName is null or entity.MobileNumber =:usernameOrFirstName))"
    )
    List<MWCustomer> findAllMWCustomerIsMigratedActive(@Param("usernameOrFirstName") String usernameOrFirstName, Pageable pageable);

    @Query("select count(entity) from MWCustomer entity " +
            " where " +
            " entity.isMigratedActive= '1'" +
            " and ((:usernameOrFirstName is null or lower(concat(entity.firstname,' ',entity.lastname)) like concat('%', lower(:usernameOrFirstName), '%'))" +
            " or (:usernameOrFirstName is null or lower(entity.username) like concat('%', lower(:usernameOrFirstName), '%'))" +
            " or (:usernameOrFirstName is null or entity.MobileNumber =:usernameOrFirstName))"
    )
    Integer countAllMWCustomerIsMigratedActiveBy(@Param("usernameOrFirstName") String usernameOrFirstName);


    @Query("select entity from MWCustomer entity where" +
            " (:customer is null or entity = :customer)" +
            " and (:mobilenumber is null or entity.MobileNumber = :mobilenumber )" +
            " and (:kycstatus is null or entity.KYCStatus.id = :kycstatus)" +
            " and (entity.id in (select mwSession.customer.id from MWCustomerDeviceSessionLog mwSession where mwSession.customer is not null))"
    )
    List<MWCustomer> findAllCustomersLocations(@Param("customer") MWCustomer customer,@Param("mobilenumber") String mobilenumber, @Param("kycstatus") Long kycstatus);

    @Query("select entity from MWCustomer entity where" +
            " (:customer is null or entity = :customer)" +
            " and (:mobilenumber is null or entity.MobileNumber = :mobilenumber )" +
            " and (:kycstatus is null or entity.KYCStatus.id = :kycstatus)" +
            " and (entity.id in (select mwSession.customer.id from MWCustomerDeviceSessionLog mwSession where mwSession.customer is not null and mwSession.isExpired = true ))"
    )
    List<MWCustomer> findAllCustomersLocationsOffline(@Param("customer") MWCustomer customer,@Param("mobilenumber") String mobilenumber, @Param("kycstatus") Long kycstatus);

    @Query("select entity from MWCustomer entity inner join MWCustomerDeviceSessionLog mwsession on entity.id = mwsession.customer.id" +
            " where mwsession.isExpired = false and" +
            " (:customer is null or entity = :customer)" +
            " and (:mobilenumber is null or entity.MobileNumber = :mobilenumber )" +
            " and (:kycstatus is null or entity.KYCStatus.id = :kycstatus)"
    )
    List<MWCustomer> findAllCustomersLocationsOnline(@Param("customer") MWCustomer customer,@Param("mobilenumber") String mobilenumber, @Param("kycstatus") Long kycstatus);

    @Query("select entity from MWCustomer entity where entity.MobileNumber = :mobilenumber")
    MWCustomer findMWCustomerByMobileNumber(@Param("mobilenumber") String mobilenumber);



    ////////////////////////// Huzaifa Added on 16/05/2024 //////////////////////////////



    @Query("select entity from MWCustomer entity where entity.id=:id")
    MWCustomer findThroughIdValue(@Param("id")long id);

//    @Query("select bindLog from MWCustDeviceBindLog bindLog " +
//            "join bindLog.deviceId device " +
//            "join device.customerId customer " +
//            "where customer.mobileNumber = :mobileNumber")
//    List<MWCustDeviceBindLog> findCustomerDeviceBindings(@Param("mobileNumber") String mobileNumber);



    ////////////////////////// Babar Added on 14/9/2022 //////////////////////////////


    //////////////////////////////////////////////////////////////////////////////////////////////
    /*
    Note: Customer Send Security Questions History List
     */

    @Query("select entity from CustomerSendSecurityQuestionsHistory entity "
            + " WHERE" +
            " (:user is null or entity.user = :user)" +

            "and (:secretQuestionSendFromDate is null  or entity.secretQuestionSendDate >= :secretQuestionSendFromDate)" +
            "and (:secretQuestionSendToDate is null  or entity.secretQuestionSendDate < :secretQuestionSendToDate)" +
            "and (:mwCustomer is null or entity.mwCustomer = :mwCustomer)" +
            "order by entity.id desc "

    )List<CustomerSendSecurityQuestionsHistory> findCustomerSendSecurityQuestionsHistoryByFilter(
            @Param("user") User user,
            @Param("secretQuestionSendFromDate") LocalDateTime secretQuestionSendFromDate,
            @Param("secretQuestionSendToDate") LocalDateTime secretQuestionSendToDate,
            @Param("mwCustomer") MWCustomerSearchEntity mwCustomer,
            Pageable sort
    );

    @Query("select count(entity) from CustomerSendSecurityQuestionsHistory entity "
            + " WHERE" +
            " (:user is null or entity.user = :user)" +
            "and (:secretQuestionSendFromDate is null  or entity.secretQuestionSendDate >= :secretQuestionSendFromDate)" +
            "and (:secretQuestionSendToDate is null  or entity.secretQuestionSendDate < :secretQuestionSendToDate)" +
            "and (:mwCustomer is null or entity.mwCustomer = :mwCustomer)" +
            "order by entity.id desc "

    )Integer countFindCustomerSendSecurityQuestionsHistoryByFilter(
            @Param("user") User user,
            @Param("secretQuestionSendFromDate") LocalDateTime secretQuestionSendFromDate,
            @Param("secretQuestionSendToDate") LocalDateTime secretQuestionSendToDate,
            @Param("mwCustomer") MWCustomerSearchEntity mwCustomer
    );

//    @Query("select entity from MWCustomer entity where entity.id = :userId")
//    MWCustomer findCustomerViaUserId(@Param("userId") String userId);
//
//    Integer countAllViaId(@Param("userId") String userId);
//////////////////////////////////////////////////////////////////////////////////////////////


    @Query("SELECT entity FROM MWCustomer entity " +
            "WHERE (:mobileNumber IS NULL OR entity.MobileNumber = :mobileNumber)")
    List<MWCustomer> findByMobileNumber(@Param("mobileNumber") String mobileNumber);

//    @Query("SELECT bindLog FROM MWCustDeviceBindLog bindLog " +
//            "JOIN bindLog.deviceId device " +
//            "JOIN device.customerId customer " +
//            "WHERE bindLog.customerId = :customerSearchEntity"
//    )
//    List<MWCustDeviceBindLog> findByCustomerId(@Param("customerSearchEntity") MWCustomer customerSearchEntity);

    @Query("SELECT count(bindLog) FROM MWCustDeviceBindLog bindLog " +
            "JOIN bindLog.deviceId device " +
            "WHERE bindLog.customerId = :customerSearchEntity ")
    Integer countDevice(@Param("customerSearchEntity") MWCustomerSearchEntity customerSearchEntity);
//    List<MWCustDeviceBindLog> findByCustomerId(@Param("customerSearchEntity") MWCustomer customerSearchEntity);

    @Query("SELECT bindLog FROM MWCustDeviceBindLog bindLog " +
            "JOIN bindLog.deviceId device " +
            "WHERE bindLog.customerId = :customerSearchEntity ")
    List<MWCustDeviceBindLog> findByCustomerEntity(@Param("customerSearchEntity") MWCustomerSearchEntity customerSearchEntity);
//    @Query("SELECT deviceLog FROM MWCustDeviceLog deviceLog " +
//            "WHERE deviceLog.deviceId IN :deviceIds")
//    List<MWCustDeviceLog> findByDeviceIds(@Param("deviceIds") List<Long> deviceIds);
    //////////////// added by Fatima 18/6/25 ///////////////
    @Query("SELECT c FROM MWCustomerSearchEntity c WHERE c.MobileNumber = :mobileNumber")
    MWCustomerSearchEntity findByMobile(@Param("mobileNumber") String mobileNumber);

    @Query("SELECT c FROM MWCustomerSearchEntity c WHERE c.MobileNumber LIKE %:mobileNumber%")
    MWCustomerSearchEntity findByMobileLike(@Param("mobileNumber") String mobileNumber);

    //////////////// added by Fatima 18/6/25 ///////////////




}

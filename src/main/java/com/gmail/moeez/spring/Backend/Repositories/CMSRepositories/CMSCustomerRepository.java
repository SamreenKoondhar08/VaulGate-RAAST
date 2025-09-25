package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.services.EnumCaptions;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Transactional
@Repository
public interface CMSCustomerRepository extends JpaRepository<CMSCustomer, Long> {

    @Query("select cmsCustomer from CMSCustomer cmsCustomer where cmsCustomer.firstname like %?1 and cmsCustomer.customerType='CUSTOMER'")
    List<CMSCustomer> findByFirstnameLike(String chars);

    @Query("select cmsCustomer from CMSCustomer cmsCustomer where cmsCustomer.CustomerId=:CustomerId and cmsCustomer.customerType='CUSTOMER'")
    CMSCustomer findCUSTOMERByCustomerId(@Param("CustomerId") String CustomerId);

    @Query("select cmsCustomer from CMSCustomer cmsCustomer where cmsCustomer.customerType='CUSTOMER'")
    List<CMSCustomer> findAllCUSTOMER();

    @Query("select cmsCustomer from CMSCustomer cmsCustomer " +
            "WHERE" +
            " (:firstname is null or cmsCustomer.firstname like concat('%', :firstname,'%'))" +
            "and (:lastName is null or cmsCustomer.lastname like concat('%', :lastName, '%'))" +
            "and (:identificationType is null or cmsCustomer.identificationType = :identificationType)" +
            "and (:cnic is null or cmsCustomer.cnic = :cnic)" +
            "and (:EmailId is null or cmsCustomer.EmailId like concat('%', :EmailId, '%'))" +
            "and (:MobileNumber is null or cmsCustomer.MobileNumber = :MobileNumber)" +
            "and cmsCustomer.customerType='CUSTOMER'"
//            "and ((:pwdChangeDateFrom is null or :pwdChangeDateTo is null) or cmsCustomer.passwordChangeDate between :pwdChangeDateFrom and :pwdChangeDateTo)"
    )
    List<CMSCustomer> findByCriteria(@Param("firstname") String firstname,
                                     @Param("lastName") String lastName,
                                     @Param("identificationType") String identificationType,
                                     @Param("cnic") String cnic,
                                     @Param("EmailId") String EmailId,
                                     @Param("MobileNumber") String MobileNumber
//                                         @Param("pwdChangeDateFrom") String pwdChangeDateFrom,
//                                         @Param("pwdChangeDateTo") String pwdChangeDateTo
//                                     , Sort sort
                                         );

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    Sorted KYC MONITORING QUERIES

    @Query("select cmsCustomer from CMSCustomer cmsCustomer " +
            "WHERE" +
            " (:firstname is null or cmsCustomer.firstname like concat('%', :firstname,'%'))" +
            "and (:lastName is null or cmsCustomer.lastname like concat('%', :lastName, '%'))" +
            "and (:identificationType is null or cmsCustomer.identificationType = :identificationType)" +
            "and (:cnic is null or cmsCustomer.cnic = :cnic)" +
            "and (:EmailId is null or cmsCustomer.EmailId like concat('%', :EmailId, '%'))" +
            "and (:MobileNumber is null or cmsCustomer.MobileNumber = :MobileNumber)" +
            "and cmsCustomer.customerType='CUSTOMER'"
//            "and ((:pwdChangeDateFrom is null or :pwdChangeDateTo is null) or cmsCustomer.passwordChangeDate between :pwdChangeDateFrom and :pwdChangeDateTo)"
    )
    List<CMSCustomer> findByFilterCriteria(
            @Param("firstname") String firstname,
            @Param("lastName") String lastName,
            @Param("identificationType") String identificationType,
            @Param("cnic") String cnic,
            @Param("EmailId") String EmailId,
            @Param("MobileNumber") String MobileNumber,
            Pageable sort
    );

    @Query("select count(cmsCustomer) from CMSCustomer cmsCustomer " +
            "WHERE" +
            " (:firstname is null or cmsCustomer.firstname like concat('%', :firstname,'%'))" +
            "and (:lastName is null or cmsCustomer.lastname like concat('%', :lastName, '%'))" +
            "and (:identificationType is null or cmsCustomer.identificationType = :identificationType)" +
            "and (:cnic is null or cmsCustomer.cnic = :cnic)" +
            "and (:EmailId is null or cmsCustomer.EmailId like concat('%', :EmailId, '%'))" +
            "and (:MobileNumber is null or cmsCustomer.MobileNumber = :MobileNumber)" +
            "and cmsCustomer.customerType='CUSTOMER'"
    )
    Integer countFindByFilterCriteria(
            @Param("firstname") String firstname,
            @Param("lastName") String lastName,
            @Param("identificationType") String identificationType,
            @Param("cnic") String cnic,
            @Param("EmailId") String EmailId,
            @Param("MobileNumber") String MobileNumber
    );


    ///////////////////////////////////////////////////////////////////////////////////////
    List<CMSCustomer> findAll();

    @Query("select cmsCustomer from CMSCustomer cmsCustomer " +
            " where (:customerIdOrFirstName is null or lower(cmsCustomer.firstname) like lower(concat('%', :customerIdOrFirstName, '%'))" +
//            "or cmsCustomer.CustomerId = :customerIdOrFirstName " +
            ")"
    )
    List<CMSCustomer> findAllCMSCustomer(@Param("customerIdOrFirstName") String customerIdOrFirstName, Pageable pageable);

    @Query("select count(cmsCustomer) from CMSCustomer cmsCustomer " +
            " where (:customerIdOrFirstName is null or lower(cmsCustomer.firstname) like lower(concat('%', :customerIdOrFirstName, '%'))" +
//            "or cmsCustomer.CustomerId = :customerIdOrFirstName " +
            ")"
    )
    Integer countAllBy(@Param("customerIdOrFirstName") String customerIdOrFirstName);

    ///////////////////////////////////////////////////////////////////////////////////////
    ///////////////////////////////////////////////////////////////////////////////////////
//    Dashboard queries

//    Integer countAllByCreateDateBetweenAndCustomerType(
//            @Param("createDateStart") Date createDateStart,
//            @Param("createDateEnd") Date createDateEnd,
//            @Param("customerType") String customerType
//    );
//
//    Integer countAllByCreateDateBetweenAndCustomerTypeAndRegistrationType(
//            @Param("createDateStart") Date createDateStart,
//            @Param("createDateEnd") Date createDateEnd,
//            @Param("customerType") String customerType,
//            @Param("registrationType") String registrationType
//    );



    @Query("select count(cmsCustomer) from CMSCustomer cmsCustomer " +
            "WHERE " +
            "cmsCustomer.createDate >= :fromDate and cmsCustomer.createDate < :toDate " +
            "and cmsCustomer.registrationType in ('0', '1') " +
            "and cmsCustomer.customerType='CUSTOMER'"
    )
    Integer countAllByCreateDate(
            @Param("fromDate") LocalDateTime fromDate,
            @Param("toDate") LocalDateTime toDate
            );


    @Query("select count(cmsCustomer) from CMSCustomer cmsCustomer " +
            "WHERE " +
            "cmsCustomer.createDate >= :fromDate and cmsCustomer.createDate < :toDate and " +
            " cmsCustomer.registrationType = :registrationType " +
            "and cmsCustomer.customerType='CUSTOMER'"
    )
    Integer countAllRegistrationsByCreateDateAndRegistrationType(
            @Param("fromDate") LocalDateTime fromDate,
            @Param("toDate") LocalDateTime toDate,
            @Param("registrationType") String registrationType
    );


}

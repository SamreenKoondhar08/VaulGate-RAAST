package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSEMICustomer;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CMSEMICustomerRepository extends JpaRepository<CMSEMICustomer, Long> {

    @Query("select cmsEMICustomer from CMSEMICustomer cmsEMICustomer where cmsEMICustomer.firstname like %?1 ")
    List<CMSEMICustomer> findByFirstnameLike(String chars);

    @Query("select cmsEMICustomer from CMSEMICustomer cmsEMICustomer where cmsEMICustomer.customerId=:CustomerId ")
    CMSEMICustomer findByCustomerId(@Param("CustomerId") String CustomerId);

    @Query("select cmsEMICustomer from CMSEMICustomer cmsEMICustomer ")
    List<CMSEMICustomer> findAll();

    @Query("select cmsEMICustomer from CMSEMICustomer cmsEMICustomer " +
            "WHERE" +
            " (:customerId is null or cmsEMICustomer.customerId = :customerId)" +
            "and (:firstName is null or cmsEMICustomer.firstname like concat('%', :firstName,'%'))" +
            "and (:lastName is null or cmsEMICustomer.lastName like concat('%', :lastName, '%'))" +
            "and (:cnic is null or cmsEMICustomer.cnic = :cnic)" +
            "and (:passport is null or cmsEMICustomer.passport = :passport)" +
            "and (:drivingLicense is null or cmsEMICustomer.drivingLicense = :drivingLicense)" +
            "and (:EmailId is null or cmsEMICustomer.EmailId like concat('%', :EmailId, '%'))" +
            "and (:mobileNumber is null or cmsEMICustomer.mobileNumber = :mobileNumber)"
    )
    List<CMSEMICustomer> findByFilterCriteria(
            @Param("customerId") String customerId,
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("cnic") String cnic,
            @Param("passport") String passport,
            @Param("drivingLicense") String drivingLicense,
            @Param("EmailId") String EmailId,
            @Param("mobileNumber") String mobileNumber,
            Pageable sort
    );

    @Query("select count(cmsEMICustomer) from CMSEMICustomer cmsEMICustomer " +
            "WHERE" +
            " (:customerId is null or cmsEMICustomer.customerId = :customerId)" +
            "and (:firstName is null or cmsEMICustomer.firstname like concat('%', :firstName,'%'))" +
            "and (:lastName is null or cmsEMICustomer.lastName like concat('%', :lastName, '%'))" +
            "and (:cnic is null or cmsEMICustomer.cnic = :cnic)" +
            "and (:passport is null or cmsEMICustomer.passport = :passport)" +
            "and (:drivingLicense is null or cmsEMICustomer.drivingLicense = :drivingLicense)" +
            "and (:EmailId is null or cmsEMICustomer.EmailId like concat('%', :EmailId, '%'))" +
            "and (:mobileNumber is null or cmsEMICustomer.mobileNumber = :mobileNumber)"
    )
    Integer countFindByFilterCriteria(
            @Param("customerId") String customerId,
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("cnic") String cnic,
            @Param("passport") String passport,
            @Param("drivingLicense") String drivingLicense,
            @Param("EmailId") String EmailId,
            @Param("mobileNumber") String mobileNumber
    );

    ///////////////////////////////////////////////////////////////////////////////////////
//    List<CMSEMICustomer> findAll();

    @Query("select cmsemiCustomer from CMSEMICustomer cmsemiCustomer " +
            " where (:emiCustomerIdOrFirstName is null or lower(cmsemiCustomer.firstname) like lower(concat('%', :emiCustomerIdOrFirstName, '%'))" +
//            "or cmsemiCustomer.customerId = :emiCustomerIdOrFirstName " +
            ")"
    )
    List<CMSEMICustomer> findAllCMSEMICustomer(@Param("emiCustomerIdOrFirstName") String emiCustomerIdOrFirstName, Pageable pageable);

    @Query("select count(cmsemiCustomer) from CMSEMICustomer cmsemiCustomer " +
            " where (:emiCustomerIdOrFirstName is null or lower(cmsemiCustomer.firstname) like lower(concat('%', :emiCustomerIdOrFirstName, '%'))" +
//            "or cmsemiCustomer.customerId = :emiCustomerIdOrFirstName " +
            ")"
    )
    Integer countAllBy(@Param("emiCustomerIdOrFirstName") String emiCustomerIdOrFirstName);
}

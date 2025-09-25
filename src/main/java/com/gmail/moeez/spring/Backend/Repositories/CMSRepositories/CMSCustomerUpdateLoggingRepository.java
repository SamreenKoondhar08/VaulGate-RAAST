package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomerUpdateLogging;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CMSCustomerUpdateLoggingRepository extends JpaRepository<CMSCustomerUpdateLogging, Long> {

    @Query("select cmsCustomerUpdateLogging from CMSCustomerUpdateLogging cmsCustomerUpdateLogging " +
            "where cmsCustomerUpdateLogging.cmsCustomer=:cmsCustomer ")
    CMSCustomerUpdateLogging findByCustomer(@Param("cmsCustomer") CMSCustomer cmsCustomer);

    @Query("select cmsCustomerUpdateLogging from CMSCustomerUpdateLogging cmsCustomerUpdateLogging " +
            "where cmsCustomerUpdateLogging.cmsCustomer=:cmsCustomer " +
            "and cmsCustomerUpdateLogging.id = " +
                "(select max(cmsCustomerUpdateLogging2.id) from CMSCustomerUpdateLogging cmsCustomerUpdateLogging2 " +
                "where cmsCustomerUpdateLogging.cmsCustomer=:cmsCustomer )")
    CMSCustomerUpdateLogging findLatestByCustomer(@Param("cmsCustomer") CMSCustomer cmsCustomer);

//    @Query("select cmsCustomerUpdateLogging from CMSCustomerUpdateLogging cmsCustomerUpdateLogging " +
//            "where cmsCustomerUpdateLogging.cmsCustomer=:cmsCustomer " +
//            "and cmsCustomerUpdateLogging.id = " +
//            "(select max(TO_DATE(cmsCustomerUpdateLogging2.updateDateTime,'YYYYMMSSHHMISS')) from CMSCustomerUpdateLogging cmsCustomerUpdateLogging2 " +
//            "where cmsCustomerUpdateLogging.cmsCustomer=:cmsCustomer )")
//    CMSCustomerUpdateLogging findLatestByCustomer(@Param("cmsCustomer") CMSCustomer cmsCustomer);




    @Query("select cmsCustomerUpdateLogging from CMSCustomerUpdateLogging cmsCustomerUpdateLogging " +
            "where cmsCustomerUpdateLogging.cmsCustomer=:cmsCustomer order by cmsCustomerUpdateLogging.id desc ")
    List<CMSCustomerUpdateLogging> findListByCustomer(@Param("cmsCustomer") CMSCustomer cmsCustomer);

    @Query("select cmsCustomerUpdateLogging from CMSCustomerUpdateLogging cmsCustomerUpdateLogging ")
    List<CMSCustomerUpdateLogging> findAll();

//    @Modifying
//    @Query(value = "insert into Users (name, age, email, status) values (:name, :age, :email, :status)",
//            nativeQuery = true)
//    void insertCMSCustomerUpdateLogging(@Param("name") String name, @Param("age") Integer age,
//                    @Param("status") Integer status, @Param("email") String email);

}

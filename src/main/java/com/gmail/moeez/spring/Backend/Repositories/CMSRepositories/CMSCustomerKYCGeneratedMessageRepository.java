package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomerKYCGeneratedMessage;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CMSCustomerKYCGeneratedMessageRepository extends JpaRepository<CMSCustomerKYCGeneratedMessage, Long> {

    @Query("select cmsCustomerKYCGeneratedMessage from CMSCustomerKYCGeneratedMessage cmsCustomerKYCGeneratedMessage " +
            "where cmsCustomerKYCGeneratedMessage.id=:id ")
    List<CMSCustomerKYCGeneratedMessage> findByID(@Param("id") Long id);

    List<CMSCustomerKYCGeneratedMessage> findAll();

    @Query("select cmsCustomerKYCGeneratedMessage from CMSCustomerKYCGeneratedMessage cmsCustomerKYCGeneratedMessage ")
    List<CMSCustomerKYCGeneratedMessage> findAllCMSCustomerKYCGeneratedMessage(Pageable pageable);

    Integer countAllBy();
}

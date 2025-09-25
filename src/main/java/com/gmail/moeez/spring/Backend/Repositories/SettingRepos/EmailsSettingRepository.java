package com.gmail.moeez.spring.Backend.Repositories.SettingRepos;


import com.gmail.moeez.spring.Backend.Models.Emails.EmailsConfig;
import com.gmail.moeez.spring.Backend.Models.SettingModels.EmailsSetting;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface EmailsSettingRepository extends JpaRepository<EmailsSetting, Long> {

    @Query("Select entity from EmailsSetting entity where :customerType is null or entity.customer_type = :customerType  ")
    List<EmailsSetting> findAllEmailsSettings( @Param("customerType")String customerType,
                                             Pageable pageable);

    @Query("select Count(entity) from EmailsSetting entity where :customerType is null or entity.customer_type = :customerType")
    Integer countAll(@Param("customerType") String customerType);
}

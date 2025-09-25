package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSAccount;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSAccountType;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CMSAccountTypeRepository extends JpaRepository<CMSAccountType, Long> {

    List<CMSAccountType> findAll();

    @Query("select cmsAccountType from CMSAccountType cmsAccountType ")
    List<CMSAccountType> findAllCMSAccountType(Pageable pageable);
}

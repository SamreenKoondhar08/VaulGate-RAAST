package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSAccount;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CMSAccountRepository extends JpaRepository<CMSAccount, Long> {

    @Query("select cmsAccount from CMSAccount cmsAccount " +
            "where cmsAccount.CustomerID=:cmsCustomerId ")
    List<CMSAccount> findByCustomerId(@Param("cmsCustomerId") String cmsCustomerId);

    @Query("select cmsAccount from CMSAccount cmsAccount ")
    List<CMSAccount> findAll();

    @Modifying(flushAutomatically = true)
    @Query("update CMSAccount cmsAccount set cmsAccount.product = :cmsUSDProduct " +
            "where cmsAccount.CustomerID = :cmsCustomerId " +
            "and cmsAccount.Currency= '840'")
    Integer saveUSDCMSAccountsByCustomerId(@Param("cmsCustomerId") String cmsCustomerId, @Param("cmsUSDProduct") CMSProduct cmsUSDProduct);

    @Modifying(flushAutomatically = true)
    @Query("update CMSAccount cmsAccount set cmsAccount.product = :cmsUSDProduct " +
            "where cmsAccount.CustomerID = :cmsCustomerId " +
            "and cmsAccount.Currency= '976'")
    Integer saveCDFCMSAccountsByCustomerId(@Param("cmsCustomerId") String cmsCustomerId, @Param("cmsUSDProduct") CMSProduct cmsUSDProduct);


}

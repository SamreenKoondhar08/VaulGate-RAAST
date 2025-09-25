package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomerNotificationConfiguration;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import com.gmail.moeez.spring.Backend.Models.User.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Transactional
@Repository
public interface CMSCustomerNotificationConfigurationRepository extends JpaRepository<CMSCustomerNotificationConfiguration, Long> {

    @Query("select cmsCustomerNotificationConfiguration from CMSCustomerNotificationConfiguration cmsCustomerNotificationConfiguration ")
    List<CMSCustomerNotificationConfiguration> findAllCMSCustomerNotificationConfiguration(Pageable pageable);

    Integer countAllBy();



    @Query("select cmsCustomerNotificationConfiguration from CMSCustomerNotificationConfiguration cmsCustomerNotificationConfiguration " +
            "WHERE" +
            " (:configurationName is null or cmsCustomerNotificationConfiguration.configurationName = :configurationName)" +
            "and (:user is null or cmsCustomerNotificationConfiguration.user = :user)" +
            "and (:notificationType is null or cmsCustomerNotificationConfiguration.notificationType =:notificationType)" +

//            "and ((:createDateFrom is null or :createDateTo is null) or "
//            + "cmsCustomerNotificationConfiguration.createdDate between :createDateFrom and :createDateTo)" +

            "and ((:createDateFrom is null or :createDateTo is null) or "
            + "(cmsCustomerNotificationConfiguration.createdDate >= :createDateFrom " +
            "   and cmsCustomerNotificationConfiguration.createdDate < :createDateTo))" +

            "order by cmsCustomerNotificationConfiguration.id desc "
    )
    List<CMSCustomerNotificationConfiguration> findByFilterCriteria(
            @Param("configurationName") String configurationName,
            @Param("user") User user,
            @Param("notificationType") String notificationType,
            @Param("createDateFrom") LocalDateTime createDateFrom,
            @Param("createDateTo") LocalDateTime createDateTo,
            Pageable sort
    );

    @Query("select count(cmsCustomerNotificationConfiguration) from CMSCustomerNotificationConfiguration cmsCustomerNotificationConfiguration " +
            "WHERE" +
            " (:configurationName is null or cmsCustomerNotificationConfiguration.configurationName = :configurationName)" +
            "and (:user is null or cmsCustomerNotificationConfiguration.user = :user)" +
            "and (:notificationType is null or cmsCustomerNotificationConfiguration.notificationType =:notificationType)" +

//            "and ((:createDateFrom is null or :createDateTo is null) or "
//            + "cmsCustomerNotificationConfiguration.createdDate between :createDateFrom and :createDateTo)" +

            "and ((:createDateFrom is null or :createDateTo is null) or "
            + "(cmsCustomerNotificationConfiguration.createdDate >= :createDateFrom " +
            "   and cmsCustomerNotificationConfiguration.createdDate < :createDateTo))" +

            "order by cmsCustomerNotificationConfiguration.id desc "

    )
    Integer countFindByFilterCriteria(
            @Param("configurationName") String configurationName,
            @Param("user") User user,
            @Param("notificationType") String notificationType,
            @Param("createDateFrom") LocalDateTime createDateFrom,
            @Param("createDateTo") LocalDateTime createDateTo
    );


    Integer countDistinctByConfigurationName(@Param("configurationName") String configurationName);
}

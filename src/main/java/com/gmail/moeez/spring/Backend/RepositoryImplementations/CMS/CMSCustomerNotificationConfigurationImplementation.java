package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomerNotificationConfiguration;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSEMICustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerNotificationConfigurationRepository;
import com.gmail.moeez.spring.Backend.Repositories.UserRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Service
public class CMSCustomerNotificationConfigurationImplementation {
    @Autowired
    private CMSCustomerNotificationConfigurationRepository cmsCustomerNotificationConfigurationRepository;


    public CMSCustomerNotificationConfigurationImplementation() {
    }

    public CMSCustomerNotificationConfigurationImplementation(CMSCustomerNotificationConfigurationRepository cmsCustomerNotificationConfigurationRepository) {
        this.cmsCustomerNotificationConfigurationRepository = cmsCustomerNotificationConfigurationRepository;
    }

    public List<CMSCustomerNotificationConfiguration> findCMSCustomerNotificationConfigurationByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("configurationName") String configurationName,
            @Param("user") User user,
            @Param("notificationType") String notificationType,
            @Param("createDateFrom") LocalDateTime createDateFrom,
            @Param("createDateTo") LocalDateTime createDateTo
    ){
//        Pageable pageable = new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)));
        return this.cmsCustomerNotificationConfigurationRepository.findByFilterCriteria(
                configurationName,
                user,
                notificationType,
                createDateFrom,
                createDateTo,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFindCMSCustomerNotificationConfigurationByFilterCriteria(
            @Param("configurationName") String configurationName,
            @Param("user") User user,
            @Param("notificationType") String notificationType,
            @Param("createDateFrom") LocalDateTime createDateFrom,
            @Param("createDateTo") LocalDateTime createDateTo
    ){
        return this.cmsCustomerNotificationConfigurationRepository.countFindByFilterCriteria(
                configurationName,
                user,
                notificationType,
                createDateFrom,
                createDateTo
        );

    }

    public CMSCustomerNotificationConfiguration save(CMSCustomerNotificationConfiguration cmsCustomerNotificationConfiguration){
        return this.cmsCustomerNotificationConfigurationRepository.save(cmsCustomerNotificationConfiguration);
    }


    public Integer countDistinctByConfigurationName(@Param("configurationName") String configurationName){
        return this.cmsCustomerNotificationConfigurationRepository.countDistinctByConfigurationName(configurationName);
    }
}

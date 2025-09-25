package com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications;

import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsLogs;
import com.gmail.moeez.spring.Backend.Repositories.NotificationsRepository.NotificationConfigRepository;
import com.gmail.moeez.spring.Backend.Repositories.NotificationsRepository.NotificationsLogsRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 4/1/2020.
 */
@Service
public class NotificationsConfigImplementation {

    @Autowired
    private NotificationConfigRepository notificationConfigRepository;

    public NotificationsConfigImplementation(NotificationConfigRepository notificationConfigRepository) {
        this.notificationConfigRepository = notificationConfigRepository;
    }

    public List<NotificationsConfig> findAllNotificationConfigs(){
        return this.notificationConfigRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<NotificationsConfig> findAllNotificationConfigs(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("customerType")String customerType
    ){

        return this.notificationConfigRepository.findAllNotificationsConfig(customerType,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAll(@Param("customerType")String customerType){
        return this.notificationConfigRepository.countAllBy(customerType);
    }

    public NotificationsConfig save(NotificationsConfig notificationsConfig){
        return this.notificationConfigRepository.save(notificationsConfig);
    }

    public void delete(NotificationsConfig notificationsConfig){
         this.notificationConfigRepository.delete(notificationsConfig);
    }
}

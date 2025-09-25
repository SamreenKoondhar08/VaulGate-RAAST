package com.gmail.moeez.spring.Backend.RepositoryImplementations.Notifications;

import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsLogs;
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
 * Created by Dawood on 3/31/2020.
 */
@Service
public class NotificationsLogsImplementation {

        @Autowired
        private NotificationsLogsRepository notificationsLogsRepository;

        public NotificationsLogsImplementation(NotificationsLogsRepository notificationsLogsRepository) {
            this.notificationsLogsRepository = notificationsLogsRepository;
        }

        public List<NotificationsLogs> findAllNotificationLogs(){
            return this.notificationsLogsRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
        }

        public List<NotificationsLogs> findAllNotificationLogs(
                @Param("offset") Integer offset,
                @Param("limit")Integer limit,
                @Param("sortOrders") List<GridSortFields>sortFields,
                @Param("customerName")String customerName,
                @Param("customerType")String customerType,
                @Param("sentDateTimeFrom") String sentDateTimeFrom,
                @Param("sentDateTimeTo") String sentDateTimeTo
        ){

            return this.notificationsLogsRepository.findAllNotificationsLogs(customerName,customerType,sentDateTimeFrom,sentDateTimeTo,
                    new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
        }

        public Integer countAll(  @Param("customerName")String customerName,
                                  @Param("customerType")String customerType,
                                  @Param("sentDateTimeFrom") String sentDateTimeFrom,
                                  @Param("sentDateTimeTo") String sentDateTimeTo){
            return this.notificationsLogsRepository.countAllBy(customerName,customerType,sentDateTimeFrom,sentDateTimeTo);
        }
}

package com.gmail.moeez.spring.Backend.Repositories.NotificationsRepository;

import com.gmail.moeez.spring.Backend.Models.Notifications.NotificationsConfig;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 4/1/2020.
 */
@Transactional
@Repository
public interface NotificationConfigRepository extends JpaRepository<NotificationsConfig, Long> {

    List<NotificationsConfig> findAll();

    @Query("select entity from NotificationsConfig entity " +
            " where (:customerType is null or lower(entity.customerType) like lower(:customerType))"
            + "order by entity.id desc"
    )
    List<NotificationsConfig> findAllNotificationsConfig(@Param("customerType")String customerType,
                                                                Pageable pageable);

    @Query("select count(entity) from NotificationsConfig entity " +
            " where (:customerType is null or lower(entity.customerType) like lower(:customerType))"
            + "order by entity.id desc"
    )
    Integer countAllBy(  @Param("customerType")String customerType);
}

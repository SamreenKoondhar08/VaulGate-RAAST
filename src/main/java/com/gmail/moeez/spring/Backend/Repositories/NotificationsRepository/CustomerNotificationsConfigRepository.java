package com.gmail.moeez.spring.Backend.Repositories.NotificationsRepository;

import com.gmail.moeez.spring.Backend.Models.Notifications.CustomerNotificationsConfig;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 4/2/2020.
 */
@Transactional
@Repository
public interface CustomerNotificationsConfigRepository extends JpaRepository<CustomerNotificationsConfig, Long>{
    List<CustomerNotificationsConfig> findAll();

    @Query("select entity from CustomerNotificationsConfig entity " +
            " where (:customerType is null or lower(entity.customerType) like lower(:customerType))" +
            "and (:englishTitle is null or lower(entity.engTitle) like concat('%',lower(:englishTitle),'%'))" +
            "and (:frenchTitle is null or lower(entity.fraTitle) like concat('%',lower(:frenchTitle),'%'))"+
            "and (:destinationEnglishTitle is null or lower(entity.destEngTitle) like concat('%',lower(:destinationEnglishTitle),'%'))" +
            "and (:destinationFrenchTitle is null or lower(entity.destFraTitle) like concat('%',lower(:destinationFrenchTitle),'%'))" +
            "and (:category is null or lower(entity.category) like concat('%',lower(:category),'%'))"
            + "order by entity.id desc"
    )
    List<CustomerNotificationsConfig> findAllCustomerNotificationsConfig(@Param("customerType")String customerType,
                                                                         @Param("englishTitle")String englishTitle,
                                                                         @Param("frenchTitle")String frenchTitle,
                                                                         @Param("destinationEnglishTitle")String destinationEnglishTitle,
                                                                         @Param("destinationFrenchTitle")String destinationFrenchTitle,
                                                                         @Param("category")String category,
                                                                         Pageable pageable);

    @Query("select count(entity) from CustomerNotificationsConfig entity " +
            " where (:customerType is null or lower(entity.customerType) like lower(:customerType))" +
            "and (:englishTitle is null or lower(entity.engTitle) like concat('%',lower(:englishTitle),'%'))" +
            "and (:frenchTitle is null or lower(entity.fraTitle) like concat('%',lower(:frenchTitle),'%'))"+
            "and (:destinationEnglishTitle is null or lower(entity.destEngTitle) like concat('%',lower(:destinationEnglishTitle),'%'))" +
            "and (:destinationFrenchTitle is null or lower(entity.destFraTitle) like concat('%',lower(:destinationFrenchTitle),'%'))" +
            "and (:category is null or lower(entity.category) like concat('%',lower(:category),'%'))"
            + "order by entity.id desc"
    )
    Integer countAllBy(  @Param("customerType")String customerType,
                         @Param("englishTitle")String englishTitle,
                         @Param("frenchTitle")String frenchTitle,
                         @Param("destinationEnglishTitle")String destinationEnglishTitle,
                         @Param("destinationFrenchTitle")String destinationFrenchTitle,
                         @Param("category")String category);
}

package com.gmail.moeez.spring.Backend.Repositories.EmailsRepository;

import com.gmail.moeez.spring.Backend.Models.Emails.EmailsConfig;
import com.gmail.moeez.spring.Backend.Models.Notifications.CustomerNotificationsConfig;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Created by Hritik on 13/06/2023.
 */

@Transactional
@Repository
public interface EmailsConfigRepository extends JpaRepository<EmailsConfig, Long> {
    List<EmailsConfig> findAll();

    @Query("select entity from EmailsConfig entity " +
            //" where (:customerType is null or lower(entity.customerType) like lower(:customerType))" + // Added by Affan on 18-September-23
            "where (:englishSubject is null or lower(entity.engSubject) like concat('%',lower(:englishSubject),'%'))" + // Added by Affan on 18-September-23
            "and (:frenchSubject is null or lower(entity.fraSubject) like concat('%',lower(:frenchSubject),'%'))"+
            "and (:destinationEnglishSubject is null or lower(entity.destEngSubject) like concat('%',lower(:destinationEnglishSubject),'%'))" +
            "and (:destinationFrenchSubject is null or lower(entity.destFraSubject) like concat('%',lower(:destinationFrenchSubject),'%'))" +
            "and (:category is null or lower(entity.category) like concat('%',lower(:category),'%'))" +
            "and entity.customerType = 'Customer'" // Added by Affan on 18-September-23
            + "order by entity.id desc"
    )
    List<EmailsConfig> findAllEmailsConfig(//@Param("customerType")String customerType,
                                           @Param("englishSubject")String englishSubject,
                                           @Param("frenchSubject")String frenchSubject,
                                           @Param("destinationEnglishSubject")String destinationEnglishSubject,
                                           @Param("destinationFrenchSubject")String destinationFrenchSubject,
                                           @Param("category")String category,
                                           Pageable pageable);

    @Query("select count(entity) from EmailsConfig entity " +
            //" where (:customerType is null or lower(entity.customerType) like lower(:customerType))" + // Added by Affan on 18-September-23
            "where (:englishSubject is null or lower(entity.engSubject) like concat('%',lower(:englishSubject),'%'))" + // Added by Affan on 18-September-23
            "and (:frenchSubject is null or lower(entity.fraSubject) like concat('%',lower(:frenchSubject),'%'))"+
            "and (:destinationEnglishSubject is null or lower(entity.destEngSubject) like concat('%',lower(:destinationEnglishSubject),'%'))" +
            "and (:destinationFrenchSubject is null or lower(entity.destFraSubject) like concat('%',lower(:destinationFrenchSubject),'%'))" +
            "and (:category is null or lower(entity.category) like concat('%',lower(:category),'%'))" +
            "and entity.customerType = 'Customer'" // Added by Affan on 18-September-23
    )
    Integer countAllBy(  //@Param("customerType")String customerType,
                         @Param("englishSubject")String englishSubject,
                         @Param("frenchSubject")String frenchSubject,
                         @Param("destinationEnglishSubject")String destinationEnglishSubject,
                         @Param("destinationFrenchSubject")String destinationFrenchSubject,
                         @Param("category")String category);

}

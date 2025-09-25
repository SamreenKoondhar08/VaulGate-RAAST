package com.gmail.moeez.spring.Backend.Repositories.SmsRepository;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogs;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 3/30/2020.
 */
@Transactional
@Repository
public interface SmsLogsRepository  extends JpaRepository<SMSLogs, Long> {

    List<SMSLogs> findAll();

    @Query("select entity from SMSLogs entity " +
            " where ((:mobileNumber is null or entity.mobileNumber =:mobileNumber)" +
            "and (:customerType is null or lower(entity.customerType) like lower(:customerType))"
            + "and ((:sentDateTimeFrom is null or :sentDateTimeTo is null) or "
            + "entity.sentDateTime between :sentDateTimeFrom and :sentDateTimeTo))"
            + "order by entity.id desc"
    )
    List<SMSLogs> findAllSmsLogs(  @Param("mobileNumber")String mobileNumber,
                                   @Param("customerType")String customerType,
                                   @Param("sentDateTimeFrom") String sentDateTimeFrom,
                                   @Param("sentDateTimeTo") String sentDateTimeTo,
                                   Pageable pageable);

    @Query("select count(entity) from SMSLogs entity " +
            " where ((:mobileNumber is null or entity.mobileNumber =:mobileNumber)" +
            "and (:customerType is null or lower(entity.customerType) like lower(:customerType))"
            + "and ((:sentDateTimeFrom is null or :sentDateTimeTo is null) or "
            + "entity.sentDateTime between :sentDateTimeFrom and :sentDateTimeTo))"
            + "order by entity.id desc"
    )
    Integer countAllBy(  @Param("mobileNumber")String mobileNumber,
                         @Param("customerType")String customerType,
                         @Param("sentDateTimeFrom") String sentDateTimeFrom,
                         @Param("sentDateTimeTo") String sentDateTimeTo
                        );


    @Query("select entity from SMSLogs entity " +
            "WHERE (entity.id=:id)"
    )
    SMSLogs findByid(Long id);
}

package com.gmail.moeez.spring.Backend.Repositories.SmsRepository;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogs;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 3/31/2020.
 */
@Transactional
@Repository
public interface SmsOTPLogsRepository  extends JpaRepository<SMSOTPLogs, Long> {

        List<SMSOTPLogs> findAll();

        @Query("select entity from SMSOTPLogs entity " +
                " where ((:mobileNumber is null or entity.mobileNumber =:mobileNumber)"
                + "and (:customerType is null or lower(entity.customerType) like lower(:customerType))"
                + "and ((:sentDateTimeFrom is null or :sentDateTimeTo is null) or "
                + "entity.sentDateTime between :sentDateTimeFrom and :sentDateTimeTo))"
                + "order by entity.id desc"
        )
        List<SMSOTPLogs> findAllSmsOTPLogs(  @Param("mobileNumber")String mobileNumber,
                                             @Param("customerType")String customerType,
                                             @Param("sentDateTimeFrom") String sentDateTimeFrom,
                                             @Param("sentDateTimeTo") String sentDateTimeTo,
                                             Pageable pageable);

        @Query("select count(entity) from SMSOTPLogs entity " +
                " where ((:mobileNumber is null or entity.mobileNumber =:mobileNumber)"
                + "and (:customerType is null or lower(entity.customerType) like lower(:customerType))"
                + "and ((:sentDateTimeFrom is null or :sentDateTimeTo is null) or "
                + "entity.sentDateTime between :sentDateTimeFrom and :sentDateTimeTo))"
                + "order by entity.id desc"
        )
        Integer countAllBy(  @Param("mobileNumber")String mobileNumber,
                             @Param("customerType")String customerType,
                             @Param("sentDateTimeFrom") String sentDateTimeFrom,
                             @Param("sentDateTimeTo") String sentDateTimeTo);

        @Query("select entity from SMSOTPLogs entity " +
                "WHERE (entity.id=:id)"
        )
        SMSOTPLogs findByid(Long id);

}

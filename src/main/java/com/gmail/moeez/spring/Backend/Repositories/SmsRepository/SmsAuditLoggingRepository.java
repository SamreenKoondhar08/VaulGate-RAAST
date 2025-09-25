package com.gmail.moeez.spring.Backend.Repositories.SmsRepository;


import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogs;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogsAuditLogging;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogsAuditLogging;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Huzaifa on 10/6/2022.
 */

@Transactional
@Repository
public interface SmsAuditLoggingRepository  extends JpaRepository<SMSLogsAuditLogging, Long> {

    List<SMSLogsAuditLogging> findAll();

    @Query("select entity from SMSLogsAuditLogging entity " +
            " where ((:mobileNumber is null or entity.mobileNumber =:mobileNumber)"
            + "and (:customerType is null or lower(entity.customerType) like lower(:customerType)))"
            + "order by entity.id desc"
    )
    List<SMSLogsAuditLogging> findAllSmsLogs(  @Param("mobileNumber")String mobileNumber,
                                                     @Param("customerType")String customerType,
                                                     Pageable pageable);

    @Query("select count(entity) from SMSLogsAuditLogging entity " +
            " where ((:mobileNumber is null or entity.mobileNumber =:mobileNumber)"
            + "and (:customerType is null or lower(entity.customerType) like lower(:customerType)))"
            + "order by entity.id desc"
    )
    Integer countAllBy(  @Param("mobileNumber")String mobileNumber,
                         @Param("customerType")String customerType);
}
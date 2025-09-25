package com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogs;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogsAuditLogging;
import com.gmail.moeez.spring.Backend.Repositories.SmsRepository.SmsAuditLoggingRepository;
import com.gmail.moeez.spring.Backend.Repositories.SmsRepository.SmsLogsRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Huzaifa on 10/6/2022.
 */

@Service
public class SmsAuditLoggingImplementation {


    @Autowired
    private SmsAuditLoggingRepository smsAuditLoggingRepository;

    /////
    public SMSLogsAuditLogging save(@Param("smsLogsAuditLogging")SMSLogsAuditLogging smsLogsAuditLogging) {
        return this.smsAuditLoggingRepository.save(smsLogsAuditLogging);
    }
    /////


    public SmsAuditLoggingImplementation(SmsAuditLoggingRepository smsAuditLoggingRepository) {
        this.smsAuditLoggingRepository = smsAuditLoggingRepository;
    }

    public List<SMSLogsAuditLogging> findAllSmsLogs(){
        return this.smsAuditLoggingRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<SMSLogsAuditLogging> findAllSmsLogs(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("mobileNumber")String mobileNumber,
            @Param("customerType")String customerType
    ){

        return this.smsAuditLoggingRepository.findAllSmsLogs(mobileNumber,customerType,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAll(  @Param("mobileNumber")String mobileNumber,
                              @Param("customerType")String customerType){
        return this.smsAuditLoggingRepository.countAllBy(mobileNumber,customerType);
    }

}

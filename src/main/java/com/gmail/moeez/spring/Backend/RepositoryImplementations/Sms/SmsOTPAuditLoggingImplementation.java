package com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogs;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogsAuditLogging;
import com.gmail.moeez.spring.Backend.Repositories.SmsRepository.SmsOTPAuditLoggingRepository;
import com.gmail.moeez.spring.Backend.Repositories.SmsRepository.SmsOTPLogsRepository;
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
public class SmsOTPAuditLoggingImplementation {

    @Autowired
    private SmsOTPAuditLoggingRepository smsOTPAuditLoggingRepository;

    /////
    public SMSOTPLogsAuditLogging save(@Param("smsotpLogsAuditLogging") SMSOTPLogsAuditLogging smsotpLogsAuditLogging) {
        return this.smsOTPAuditLoggingRepository.save(smsotpLogsAuditLogging);
    }
    /////

    public SmsOTPAuditLoggingImplementation(SmsOTPAuditLoggingRepository smsOTPAuditLoggingRepository) {
        this.smsOTPAuditLoggingRepository = smsOTPAuditLoggingRepository;
    }

    public List<SMSOTPLogsAuditLogging> findAllSmsOTPLogs(){
        return this.smsOTPAuditLoggingRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<SMSOTPLogsAuditLogging> findAllSmsOTPLogs(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("mobileNumber")String mobileNumber,
            @Param("customerType")String customerType
    ){

        return this.smsOTPAuditLoggingRepository.findAllSmsOTPLogs(mobileNumber,customerType,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAll(  @Param("mobileNumber")String mobileNumber,
                              @Param("customerType")String customerType
    ){
        return this.smsOTPAuditLoggingRepository.countAllBy(mobileNumber,customerType);
    }
}

package com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogs;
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
 * Created by Dawood on 3/31/2020.
 */
@Service
public class SmsOTPLogsImplementation {

        @Autowired
        private SmsOTPLogsRepository smsOTPLogsRepository;

        public SmsOTPLogsImplementation(SmsOTPLogsRepository smsOTPLogsRepository) {
            this.smsOTPLogsRepository = smsOTPLogsRepository;
        }

        public List<SMSOTPLogs> findAllSmsOTPLogs(){
            return this.smsOTPLogsRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
        }

        public List<SMSOTPLogs> findAllSmsOTPLogs(
                @Param("offset") Integer offset,
                @Param("limit")Integer limit,
                @Param("sortOrders") List<GridSortFields>sortFields,
                @Param("mobileNumber")String mobileNumber,
                @Param("customerType")String customerType,
                @Param("sentDateTimeFrom") String sentDateTimeFrom,
                @Param("sentDateTimeTo") String sentDateTimeTo
        ){

            return this.smsOTPLogsRepository.findAllSmsOTPLogs(mobileNumber,customerType,sentDateTimeFrom,sentDateTimeTo,
                    new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
        }

        public Integer countAll(  @Param("mobileNumber")String mobileNumber,
                                  @Param("customerType")String customerType,
                                  @Param("sentDateTimeFrom") String sentDateTimeFrom,
                                  @Param("sentDateTimeTo") String sentDateTimeTo){
            return this.smsOTPLogsRepository.countAllBy(mobileNumber,customerType,sentDateTimeFrom,sentDateTimeTo);
        }

    public SMSOTPLogs findById(Long id) {
        return this.smsOTPLogsRepository.findByid(id);
    }

}

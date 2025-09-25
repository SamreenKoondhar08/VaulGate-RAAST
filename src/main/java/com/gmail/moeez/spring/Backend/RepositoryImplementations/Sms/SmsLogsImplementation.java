package com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSLogs;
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
 * Created by Dawood on 3/30/2020.
 */
@Service
 public class SmsLogsImplementation {

        @Autowired
        private SmsLogsRepository smsLogsRepository;

        public SmsLogsImplementation(SmsLogsRepository smsLogsRepository) {
            this.smsLogsRepository = smsLogsRepository;
        }

        public List<SMSLogs> findAllSmsLogs(){
            return this.smsLogsRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
        }

        public List<SMSLogs> findAllSmsLogs(
                @Param("offset") Integer offset,
                @Param("limit")Integer limit,
                @Param("sortOrders") List<GridSortFields>sortFields,
                @Param("mobileNumber")String mobileNumber,
                @Param("customerType")String customerType,
                @Param("sentDateTimeFrom") String sentDateTimeFrom,
                @Param("sentDateTimeTo") String sentDateTimeTo
        ){

            return this.smsLogsRepository.findAllSmsLogs(mobileNumber,customerType,sentDateTimeFrom,sentDateTimeTo,
                    new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
        }

        public Integer countAll(  @Param("mobileNumber")String mobileNumber,
                                  @Param("customerType")String customerType,
                                  @Param("sentDateTimeFrom") String sentDateTimeFrom,
                                  @Param("sentDateTimeTo") String sentDateTimeTo){
            return this.smsLogsRepository.countAllBy(mobileNumber,customerType,sentDateTimeFrom,sentDateTimeTo);
        }

    public SMSLogs findById(Long id) {
        return this.smsLogsRepository.findByid(id);
    }

}

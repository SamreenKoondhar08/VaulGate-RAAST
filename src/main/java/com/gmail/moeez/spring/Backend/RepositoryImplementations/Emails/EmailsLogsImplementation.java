package com.gmail.moeez.spring.Backend.RepositoryImplementations.Emails;

import com.gmail.moeez.spring.Backend.Models.Emails.EmailsLogs;
import com.gmail.moeez.spring.Backend.Repositories.EmailsRepository.EmailsLogsRepository;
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
public class EmailsLogsImplementation {

    @Autowired
    private EmailsLogsRepository emailsLogsRepository;



    public EmailsLogsImplementation(EmailsLogsRepository emailsLogsRepository) {
        this.emailsLogsRepository = emailsLogsRepository;
    }

    public List<EmailsLogs> findAllEmailLogs(){
        return this.emailsLogsRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<EmailsLogs> findAllEmailLogs(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("customerName")String customerName,
            @Param("customerType")String customerType,
            @Param("sentDateTimeFrom") String sentDateTimeFrom,
            @Param("sentDateTimeTo") String sentDateTimeTo
    ){

        System.out.println(" Parameters ARE : CustomerName" + customerName + " " + "CutomersType" +  customerType + "SentDateTfrom" +   sentDateTimeFrom + "SentDateTo" +  sentDateTimeTo);
        List<EmailsLogs> answer =
                // this.emailsLogsRepository.findallemails();
                this.emailsLogsRepository.findAllEmailsLogs(customerName,
                        customerType,
                        sentDateTimeFrom, sentDateTimeTo,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));

        for (EmailsLogs e : answer)
        {
            System.out.println(" Printing:   " + e.toString());
        }

        System.out.println("Out opf LOOP now + size of the list = " + answer.size());
        return answer;
    }

    public Integer countAll(  @Param("customerName")String customerName,
                              @Param("customerType")String customerType,
                              @Param("sentDateTimeFrom") String sentDateTimeFrom,
                              @Param("sentDateTimeTo") String sentDateTimeTo){
        return this.emailsLogsRepository.countAllBy(customerName,customerType,sentDateTimeFrom,sentDateTimeTo);
    }

    public EmailsLogs findById(Long id) {
        return emailsLogsRepository.findById(id).get();
    }
}

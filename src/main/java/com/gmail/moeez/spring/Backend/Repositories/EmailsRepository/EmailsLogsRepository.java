package com.gmail.moeez.spring.Backend.Repositories.EmailsRepository;

import com.gmail.moeez.spring.Backend.Models.Emails.EmailsLogs;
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
public interface EmailsLogsRepository  extends JpaRepository<EmailsLogs, Long> {

    List<EmailsLogs> findAll();

//    @Query("select entity from EmailsLogs entity " +
//            " where((:customerName is null or entity.customer.firstname =:customerName)"+
//            "and (:customerType is null or lower(entity.customerType) like lower(:customerType))"
//            + "and ((:sentDateTimeFrom is null or :sentDateTimeTo is null) or "
//            + "entity.sentDateTime between :sentDateTimeFrom and :sentDateTimeTo))"
//            + "order by entity.id desc"
//    )




    @Query("select entity from EmailsLogs entity ")
    List<EmailsLogs> findallemails();

//    @Query("select entity from EmailsLogs entity " +
//            "where (:customerName is null or entity.customer.firstname = :customerName)" +
////            "and (:customerType is null or lower(entity.customerType) like lower(:customerType)) " +
//           // "and (:sentDateTimeFrom is null or :sentDateTimeTo is null or entity.sentDateTime between :sentDateTimeFrom and :sentDateTimeTo) " +
//            "order by entity.id desc")

    @Query("select entity from EmailsLogs entity " +
            " where " +
            "(:customerName is null or lower(entity.customer.firstname) like lower(:customerName))"
//            "((:mobileNumber is null or entity.mobileNumber =:mobileNumber)" +
            + "and (:customerType is null or lower(entity.customerType) like lower(:customerType))"
            + "and ((:sentDateTimeFrom is null or :sentDateTimeTo is null) or "
            + "entity.sentDateTime between :sentDateTimeFrom and :sentDateTimeTo)"
            + "order by entity.id desc")
    List<EmailsLogs> findAllEmailsLogs(  @Param("customerName")String customerName,
                                         @Param("customerType")String customerType,
                                         @Param("sentDateTimeFrom") String sentDateTimeFrom,
                                         @Param("sentDateTimeTo") String sentDateTimeTo,
                                         Pageable pageable);

    @Query("select count(entity) from EmailsLogs entity " +
            " where((:customerName is null or entity.customer.firstname =:customerName)"+
            "and (:customerType is null or lower(entity.customerType) like lower(:customerType))"
            + "and ((:sentDateTimeFrom is null or :sentDateTimeTo is null) or "
            + "entity.sentDateTime between :sentDateTimeFrom and :sentDateTimeTo))"
            + "order by entity.id desc"
    )
    Integer countAllBy(  @Param("customerName")String customerName,
                         @Param("customerType")String customerType,
                         @Param("sentDateTimeFrom") String sentDateTimeFrom,
                         @Param("sentDateTimeTo") String sentDateTimeTo);
}

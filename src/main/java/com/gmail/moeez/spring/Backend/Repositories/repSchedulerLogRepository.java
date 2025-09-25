package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.repSchedulerLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Repository
//public interface repSchedulerDefinitionRepository extends CrudRepository<RepSchedulerDefinition, Long> {
public interface repSchedulerLogRepository extends JpaRepository<repSchedulerLog, Long> {

//
//    @Query("Insert into repSchedulerLog" +
//                "(id, RepSchedulerDefinition, reportName, reportGenerateDate," +
//                "noOfRecords, startDateTime, endDateTime, state, stateDecription, dbFailureReason, dbErrorCode," +
//                "status, flowFailureReason, isReportGenerated) " +
//            "select " +
//                ":repSchedulerLog.id, :repSchedulerLog.RepSchedulerDefinition, :repSchedulerLog.reportName, :repSchedulerLog.reportGenerateDate," +
//                ":repSchedulerLog.noOfRecords, :repSchedulerLog.startDateTime, :repSchedulerLog.endDateTime, :repSchedulerLog.state, :repSchedulerLog.stateDecription, :repSchedulerLog.dbFailureReason, :repSchedulerLog.dbErrorCode," +
//                ":repSchedulerLog.status, :repSchedulerLog.flowFailureReason, :repSchedulerLog.isReportGenerated from dual")
//    Long insertIntoNativeQuery(@Param("repSchedulerLog")repSchedulerLog repSchedulerLog);
//

    @Query(value = "select report_log_seq.nextval from dual", nativeQuery = true)
    Long getReportLogSeq();

}

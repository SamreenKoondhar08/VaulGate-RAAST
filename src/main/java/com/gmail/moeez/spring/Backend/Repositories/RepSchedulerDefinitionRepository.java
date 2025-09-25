package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.RepSchedulerDefinition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
//public interface repSchedulerDefinitionRepository extends CrudRepository<RepSchedulerDefinition, Long> {
public interface RepSchedulerDefinitionRepository extends JpaRepository<RepSchedulerDefinition, Long> {

    @Query("select c from RepSchedulerDefinition c where c.userReportName like %?1")
    List<RepSchedulerDefinition> findByNameEndsWith(String chars);

    @Query("select rs from RepSchedulerDefinition rs" +
            " JOIN rs.ReportInformation ri" +
            " WHERE" +
            " substring(rs.scheduleDT, 9,6) < :time" +
            " and substring(rs.scheduleDT, 1,8) <= :date" +
            " and rs.isActive = '1' " +
            " and ri.reportName not in(" +
            "       select rh.reportName from repSchedulerLog rh" +
            "           where " +
//                        Not a custom time report, then check generate date = today's date
            "           (rh.repSchedulerDefinition.reOccur not in('3')" +
            "           and rh.repSchedulerDefinition.id = rs.id" +
            "           and rh.reportGenerateDate = :date)" +
            "           or " +
//                        Is a custom time report, then check only schedId
            "           (rh.repSchedulerDefinition.reOccur in('3')" +
            "           and rh.repSchedulerDefinition.id = rs.id)" +
            "       )" +
            " order by rs.id")
    List<RepSchedulerDefinition> listReportToBeGenerated(@Param("time") String time, @Param("date") String date);


//    @Procedure(name = "test.PACKAGE_SCHEDULED_REPORTS.show_people_data")
//    List<Object> getPeopleData(@Param("time") String time, @Param("date") String date);

//    @Query("select c from RepSchedulerDefinition c where c.userReportName like %?1")
//    List<RepSchedulerDefinition> findByName(String chars);

    @Query("select c from RepSchedulerDefinition c where c.userReportID=:userReportID")
    RepSchedulerDefinition findByUserReportID(@Param("userReportID") String userReportID);

    List<RepSchedulerDefinition> findByUserReportNameStartsWithIgnoreCase(String lastName);

}

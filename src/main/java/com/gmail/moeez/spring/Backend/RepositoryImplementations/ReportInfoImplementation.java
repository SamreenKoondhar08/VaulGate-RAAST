package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.ReportInformation;
import com.gmail.moeez.spring.Backend.Repositories.ReportInfoRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 2/13/2020.
 */
@Service
public class ReportInfoImplementation {
    @Autowired
    private ReportInfoRepository reportInfoRepository;

    public ReportInfoImplementation() {
    }

    public ReportInfoImplementation(ReportInfoRepository reportInfoRepository) {
        this.reportInfoRepository = reportInfoRepository;
    }

    public List<ReportInformation> finAllReport() {
        return reportInfoRepository.findAll();
    }

    public List<ReportInformation> findNOTAWIDGETByFilter(
            @Param("reportName") String reportName,
            @Param("reportExtension") String reportExtension
    ){
        return this.reportInfoRepository.findNOTAWIDGETByFilter(reportName,reportExtension);
    }

    public List<ReportInformation> findReportInfoByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("reportName") String reportName,
            @Param("reportExtension") String reportExtension
    ){
        //Pageable pageable = new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)));
        return this.reportInfoRepository.findByFilterCriteria(
                reportName,
                reportExtension,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))
                )
        );

    }
//
    public Integer countFindReportInfoByFilterCriteria(
            @Param("reportName") String reportName,
            @Param("reportExtension") String reportExtension
    ){
        return this.reportInfoRepository.countFindByFilterCriteria(
                reportName,
                reportExtension
        );
    }

    public ReportInformation save(ReportInformation ReportInformation){
        return this.reportInfoRepository.save(ReportInformation);
    }

    public int delete(long reportInformationId){
        return this.reportInfoRepository.delete(reportInformationId);
    }


////
//
//    //For Dropdown Purposes
//    public List<TransactionLog> findAllTransactionLog(
//            @Param("offset") Integer offset,
//            @Param("limit")Integer limit,
//            @Param("rrn") String rrn
//    ){
//        return this.transactionLogRepository.findAllTransactionLog(rrn, new OffsetBasedPageRequest(offset, limit));
//    }
//
//    public Integer countAll(
//            @Param("rrn") String rrn
//    ){
//        return this.transactionLogRepository.countAllBy(rrn);
//    }

}

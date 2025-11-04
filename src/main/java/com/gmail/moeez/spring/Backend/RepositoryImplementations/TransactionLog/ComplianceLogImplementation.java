package com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionLog;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.ComplianceLog;
import com.gmail.moeez.spring.Backend.Models.IllicoRequestTransactionCodes;
import com.gmail.moeez.spring.Backend.Models.MVTransactionLog;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Repositories.ComplianceLogRepository;
import com.gmail.moeez.spring.Backend.Repositories.MaterializedViewsRepository.MVTransactionLogsRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.ui.views.GooglemapsCustomers.CustomTransactionLogGroupBy;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.management.StandardEmitterMBean;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.logging.Logger;

@Service
public class ComplianceLogImplementation {

    @Autowired
    private ComplianceLogRepository complianceLogRepository;

    @Autowired
    private MVTransactionLogsRepository mvTransactionLogsRepository;

    public ComplianceLogImplementation() {
    }

    public ComplianceLogImplementation(ComplianceLogRepository complianceLogRepository) {
        this.complianceLogRepository = complianceLogRepository;
    }

    public List<Object[]> findAllMaxTransactionDateTimeTLog(@Param("mobileNumber") String mobileNumber,
                                                            @Param("customer") String customer){
        return this.complianceLogRepository.findAllTransactionDateTime(mobileNumber,customer);
    }

//    public ComplianceLog findAllTransactionLogByDateTimeandMobile(@Param("mobileNumber") String mobileNumber,
//                                                                   @Param("transactionDateTime") String transactionDateTime,
//                                                                   @Param("kycStatus") String kycStatus,
//                                                                   @Param("isonline") String isonline
//                                                                   ){
//        return this.complianceLogRepository.findAllTransactionLogByDateTimeandMobile(mobileNumber,transactionDateTime,kycStatus,isonline);
//    }
//


    public List<ComplianceLog> findAllCustomersCoordinates(@Param("customermobileNumber") String customermobileNumber,
                                                           @Param("mobileNumber") String mobileNumber,
                                                           @Param("kycStatus") Long kycStatus,
                                                           Boolean isonline){
        if(isonline != null && !isonline){

            return this.complianceLogRepository.findAllActiveUsersCoordinates(
                    customermobileNumber, mobileNumber, kycStatus);
        }
        else if (isonline != null && isonline){

            return this.complianceLogRepository.findAllInActiveUsersCoordinates(
                    customermobileNumber, mobileNumber, kycStatus);
        }
        else {
            List<ComplianceLog> usersCoordinatesList = new ArrayList<>();
            List<ComplianceLog> finalCoordinatesList = new ArrayList<>();
            List<ComplianceLog> tempCoordinatesList = new ArrayList<>();
            usersCoordinatesList.addAll(this.complianceLogRepository.findAllActiveUsersCoordinates(
                    customermobileNumber, mobileNumber, kycStatus
            ));
            tempCoordinatesList.addAll(this.complianceLogRepository.findAllInActiveUsersCoordinates(
                    customermobileNumber, mobileNumber, kycStatus
            ));
            finalCoordinatesList.addAll(usersCoordinatesList);

            if(usersCoordinatesList.isEmpty()) {
                finalCoordinatesList.addAll(tempCoordinatesList);
            }
            else {
                for (ComplianceLog activeList : usersCoordinatesList) {
                    if (activeList != null) {
                        for (ComplianceLog inactiveList : tempCoordinatesList) {
                            if (inactiveList != null) {
                                if(!(StringUtils.isBlank(activeList.getMobileNumber()) && StringUtils.isBlank(inactiveList.getMobileNumber()))) {
                                    if (!inactiveList.getMobileNumber().equals(activeList.getMobileNumber())) {
                                        finalCoordinatesList.add(inactiveList);
                                    }
                                }
                            }
                        }
                    }
                }
            }


            return finalCoordinatesList;
        }
    }


    public List<ComplianceLog> findFirstLoginCustomersCoordinates(@Param("mobileNumber") String mobileNumber){
        return this.complianceLogRepository.findFirstTimeLocationOfCustomer(mobileNumber);
    }




    public List<ComplianceLog> findComplianceLogByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("rrn") String rrn,
            @Param("origDataElement") String origDataElement,
            @Param("respCode") SwitchRespCodes respCode,
            @Param("stan") String stan,
            @Param("cnic") String cnic,
            @Param("transactionType") String transactionType,
            @Param("cardNumber") String cardNumber,
            @Param("accountNumber") String accountNumber,
            @Param("mobileNumber") String mobileNumber,
            @Param("fileRefNumber") String fileRefNumber,
            @Param("apiName") String apiName,
            @Param("serviceName") String serviceName,
            @Param("destinationMobile") String destinationMobile,
            @Param("illicoTransactionCodes") String illicoTransactionCodes,
            @Param("isFinancialFlag") Boolean isFinancialFlag,
            @Param("tranCurrency") String tranCurrency,
            @Param("channel")   ChannelUI channel,
            @Param("biller")   String biller,
            @Param("consumerNumber")  String consumerNumber,
            @Param("transactionDateFrom") String transactionDateFrom,
            @Param("transactionDateTo") String transactionDateTo
    ){

        return this.complianceLogRepository.findByFilterCriteria(
                rrn,
                origDataElement,
                respCode,
                stan,
                cnic,
                transactionType,
                cardNumber,
                accountNumber,
                mobileNumber,
                fileRefNumber,
                apiName,
                serviceName,
                destinationMobile,
                illicoTransactionCodes,
                isFinancialFlag,
                tranCurrency,
                channel,
                biller,
                consumerNumber,
                transactionDateFrom,
                transactionDateTo,

                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFindComplianceLogByFilterCriteria(
            @Param("rrn") String rrn,
            @Param("origDataElement") String origDataElement,
            @Param("respCode") SwitchRespCodes respCode,
            @Param("stan") String stan,
            @Param("cnic") String cnic,
            @Param("transactionType") String transactionType,
            @Param("cardNumber") String cardNumber,
            @Param("accountNumber") String accountNumber,
            @Param("mobileNumber") String mobileNumber,
            @Param("fileRefNumber") String fileRefNumber,
            @Param("apiName") String apiName,
            @Param("serviceName") String serviceName,
            @Param("destinationMobile") String destinationMobile,
            @Param("illicoTransactionCodes") String illicoTransactionCodes,
            @Param("isFinancialFlag") Boolean isFinancialFlag,
            @Param("tranCurrency") String tranCurrency,
            @Param("channel")   ChannelUI channel,
            @Param("biller")  String biller,
            @Param("consumerNumber")  String consumerNumber,
            @Param("transactionDateFrom") String transactionDateFrom,
            @Param("transactionDateTo") String transactionDateTo
    ){
        return this.complianceLogRepository.countFindByFilterCriteria(
                rrn,
                origDataElement,
                respCode,
                stan,
                cnic,
                transactionType,
                cardNumber,
                accountNumber,
                mobileNumber,
                fileRefNumber,
                apiName,
                serviceName,
                destinationMobile,
                illicoTransactionCodes,
                isFinancialFlag,
                tranCurrency,
                channel,
                biller,
                consumerNumber,
                transactionDateFrom,
                transactionDateTo
        );
    }

    //For Dropdown Purposes
    public List<ComplianceLog> findAllComplianceLog(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("rrn") String rrn
    ){
        return this.complianceLogRepository.findAllComplianceLog(rrn, new OffsetBasedPageRequest(offset, limit));
    }

    public Integer countAll(
            @Param("rrn") String rrn
    ){
        return this.complianceLogRepository.countAllBy(rrn);
    }

    public List<MVTransactionLog> findAllMVTransactionLogs() {
        return this.mvTransactionLogsRepository.findAllMVTransactionLogs();
    }

    //      Huzaifa Elahi Customer Device Session History 20/06/25
    public List<ComplianceLog> findLogInAndLogOutEntries(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("rrn")String rrn,
//            @Param("customerid")Integer customerid,
            @Param("mobilenumber")String mobilenumber,
            @Param("deviceid")String deviceid,
            @Param("transactionDateFrom") String transactionDateFrom,
            @Param("transactionDateTo") String transactionDateTo

//            ,
//            @Param("rrn") String rrn
    ){
        System.out.println(transactionDateFrom +"="+transactionDateTo);

        return this.complianceLogRepository.findLogInAndLogOutEntries(rrn
//                ,customerid
                ,mobilenumber,deviceid,transactionDateFrom,transactionDateTo,new OffsetBasedPageRequest(offset, limit));
    }

    public Integer countLogInAndLogOutEntries(
            @Param("rrn")String rrn,
//            @Param("customerid")Integer customerid,
            @Param("mobilenumber")String mobilenumber,
            @Param("deviceid")String deviceid,
            @Param("transactionDateFrom") String transactionDateFrom,
            @Param("transactionDateTo") String transactionDateTo
    ){
        return this.complianceLogRepository.countLogInAndLogOutEntries(rrn
//                ,customerid
                ,mobilenumber,deviceid,transactionDateFrom,transactionDateTo);
    }
    //      Huzaifa Elahi Customer Device Session History 20/06/25






/// //////////// Added by Samreen Koondhar on 04/11/2025////////

    public List<ComplianceLog> findAllComplianceLogForDownload(
            @Param("rrn") String rrn,
            @Param("origDataElement") String origDataElement,
            @Param("respCode") SwitchRespCodes respCode,
            @Param("stan") String stan,
            @Param("cnic") String cnic,
            @Param("transactionType") String transactionType,
            @Param("cardNumber") String cardNumber,
            @Param("accountNumber") String accountNumber,
            @Param("mobileNumber") String mobileNumber,
            @Param("fileRefNumber") String fileRefNumber,
            @Param("apiName") String apiName,
            @Param("serviceName") String serviceName,
            @Param("destinationMobile") String destinationMobile,
            @Param("illicoTransactionCodes") String illicoTransactionCodes,
            @Param("isFinancialFlag") Boolean isFinancialFlag,
            @Param("tranCurrency") String tranCurrency,
            @Param("channel")   ChannelUI channel,
            @Param("biller")   String biller,
            @Param("consumerNumber")  String consumerNumber,
            @Param("transactionDateFrom") String transactionDateFrom,
            @Param("transactionDateTo") String transactionDateTo
    ) {

        return this.complianceLogRepository.findAllForDownload(
                rrn,
                origDataElement,
                respCode,
                stan,
                cnic,
                transactionType,
                cardNumber,
                accountNumber,
                mobileNumber,
                fileRefNumber,
                apiName,
                serviceName,
                destinationMobile,
                illicoTransactionCodes,
                isFinancialFlag,
                tranCurrency,
                channel,
                biller,
                consumerNumber,
                transactionDateFrom,
                transactionDateTo
        );
    }
    /// /end///
}
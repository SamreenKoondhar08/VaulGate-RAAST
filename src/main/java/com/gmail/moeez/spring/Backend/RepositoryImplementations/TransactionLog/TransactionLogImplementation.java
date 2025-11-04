package com.gmail.moeez.spring.Backend.RepositoryImplementations.TransactionLog;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.IllicoRequestTransactionCodes;
import com.gmail.moeez.spring.Backend.Models.MVTransactionLog;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import com.gmail.moeez.spring.Backend.Repositories.MaterializedViewsRepository.MVTransactionLogsRepository;
import com.gmail.moeez.spring.Backend.Repositories.TransactionLogRepository;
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
public class TransactionLogImplementation {

    @Autowired
    private TransactionLogRepository transactionLogRepository;

    @Autowired
    private MVTransactionLogsRepository mvTransactionLogsRepository;

    public TransactionLogImplementation() {
    }

    public TransactionLogImplementation(TransactionLogRepository transactionLogRepository) {
        this.transactionLogRepository = transactionLogRepository;
    }

    public List<Object[]> findAllMaxTransactionDateTimeTLog(@Param("mobileNumber") String mobileNumber,
                                                            @Param("customer") String customer){
        return this.transactionLogRepository.findAllTransactionDateTime(mobileNumber,customer);
    }

//    public TransactionLog findAllTransactionLogByDateTimeandMobile(@Param("mobileNumber") String mobileNumber,
//                                                                   @Param("transactionDateTime") String transactionDateTime,
//                                                                   @Param("kycStatus") String kycStatus,
//                                                                   @Param("isonline") String isonline
//                                                                   ){
//        return this.transactionLogRepository.findAllTransactionLogByDateTimeandMobile(mobileNumber,transactionDateTime,kycStatus,isonline);
//    }
//

//    public List<TransactionLog> findAllCustomersCoordinates(@Param("customermobileNumber") String customermobileNumber,
//                                                                    @Param("mobileNumber") String mobileNumber,
//                                                                    @Param("kycStatus") String kycStatus,
//                                                                    @Param("isonline") Boolean isonline,
//                                                                    Boolean checkFirstTimeLocationFlag){
//        return checkFirstTimeLocationFlag != null ? this.transactionLogRepository.findFirstTimeLocationOfCustomer(customermobileNumber, mobileNumber, kycStatus, isonline) :
//                this.transactionLogRepository.findAllTransactionLogCoordinates(customermobileNumber, mobileNumber, kycStatus, isonline);
//    }


    public List<TransactionLog> findAllCustomersCoordinates(@Param("customermobileNumber") String customermobileNumber,
                                                            @Param("mobileNumber") String mobileNumber,
                                                            @Param("kycStatus") Long kycStatus,
                                                            Boolean isonline){
        if(isonline != null && !isonline){
//            usersCoordinatesList.addAll(this.transactionLogRepository.findAllActiveUsersCoordinates(
//                    customermobileNumber, mobileNumber, kycStatus
//            ));

            return this.transactionLogRepository.findAllActiveUsersCoordinates(
                    customermobileNumber, mobileNumber, kycStatus);
        }
        else if (isonline != null && isonline){
//                usersCoordinatesList.addAll(this.transactionLogRepository.findAllInActiveUsersCoordinates(
//                        customermobileNumber, mobileNumber, kycStatus
//                ));

            return this.transactionLogRepository.findAllInActiveUsersCoordinates(
                        customermobileNumber, mobileNumber, kycStatus);
        }
        else {
            List<TransactionLog> usersCoordinatesList = new ArrayList<>();
            List<TransactionLog> finalCoordinatesList = new ArrayList<>();
            List<TransactionLog> tempCoordinatesList = new ArrayList<>();
            usersCoordinatesList.addAll(this.transactionLogRepository.findAllActiveUsersCoordinates(
                    customermobileNumber, mobileNumber, kycStatus
            ));
            tempCoordinatesList.addAll(this.transactionLogRepository.findAllInActiveUsersCoordinates(
                    customermobileNumber, mobileNumber, kycStatus
            ));
            finalCoordinatesList.addAll(usersCoordinatesList);

            if(usersCoordinatesList.isEmpty()) {
                finalCoordinatesList.addAll(tempCoordinatesList);
            }
            else {
                for (TransactionLog activeList : usersCoordinatesList) {
                    if (activeList != null) {
                        for (TransactionLog inactiveList : tempCoordinatesList) {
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


    public List<TransactionLog> findFirstLoginCustomersCoordinates(@Param("mobileNumber") String mobileNumber){
        return this.transactionLogRepository.findFirstTimeLocationOfCustomer(mobileNumber);
    }




    public List<TransactionLog> findTransactionLogByFilterCriteria(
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
//        Pageable pageable = new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)));
        return this.transactionLogRepository.findByFilterCriteria(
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
//                pageable
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFindTransactionLogByFilterCriteria(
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
        return this.transactionLogRepository.countFindByFilterCriteria(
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
    public List<TransactionLog> findAllTransactionLog(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("rrn") String rrn
    ){
        return this.transactionLogRepository.findAllTransactionLog(rrn, new OffsetBasedPageRequest(offset, limit));
    }

    public Integer countAll(
            @Param("rrn") String rrn
    ){
        return this.transactionLogRepository.countAllBy(rrn);
    }

    public List<MVTransactionLog> findAllMVTransactionLogs() {
        return this.mvTransactionLogsRepository.findAllMVTransactionLogs();
    }

    //      Huzaifa Elahi Customer Device Session History 20/06/25
    public List<TransactionLog> findLogInAndLogOutEntries(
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

        return this.transactionLogRepository.findLogInAndLogOutEntries(rrn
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
        return this.transactionLogRepository.countLogInAndLogOutEntries(rrn
//                ,customerid
                ,mobilenumber,deviceid,transactionDateFrom,transactionDateTo);
    }
    //      Huzaifa Elahi Customer Device Session History 20/06/25


///  ///////Added by Samreen Koondhar on 04/11/2025////
    public List<TransactionLog> findAllTransactionLogForDownload(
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

        return this.transactionLogRepository.findAllForDownload(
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
    /// //end//

}

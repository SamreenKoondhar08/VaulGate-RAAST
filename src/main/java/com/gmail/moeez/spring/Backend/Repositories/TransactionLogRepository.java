package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.TransactionLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface TransactionLogRepository extends JpaRepository<TransactionLog, Long> {
    List<TransactionLog> findAll();

    @Query("select transactionLog from TransactionLog transactionLog "
            + " WHERE" +
            " (:rrn is null or transactionLog.rrn = :rrn)" +
            " and (:origDataElement is null or transactionLog.origDataElement = :origDataElement)"
            + "and (:respCode is null or transactionLog.respCode = :respCode)"
            + "and (:stan is null or transactionLog.stan = :stan)"
            + "and (:cnic is null or transactionLog.cnic = :cnic)"
            + "and (:transactionType is null or lower(transactionLog.apiName) like concat('%',lower(:transactionType),'%'))"
            + "and (:cardNumber is null or transactionLog.cardNumber = :cardNumber)"
            + "and (:accountNumber is null or transactionLog.accountNumber = :accountNumber)"
            + "and (:mobileNumber is null or transactionLog.mobileNumber = :mobileNumber)"
            + "and (:apiName is null or lower(transactionLog.apiName) like lower(:apiName))"
            + "and (:serviceName is null or lower(transactionLog.serviceName) like lower(:serviceName))"
            + "and (:destinationMobile is null or transactionLog.destMobileNumber = :destinationMobile)"
            + "and (:fileRefNumber is null or transactionLog.refNum = :fileRefNumber)"
            + "and (:illicoTransactionCodes is null or lower(transactionLog.apiName) like concat('%',lower(:illicoTransactionCodes),'%'))"

            + " and (:isFinancial is null or transactionLog.serviceName in (select transactionCode.serviceName from TransactionCode transactionCode where transactionCode.isFinancial = :isFinancial))"
            + "and (:tranCurrency is null or transactionLog.tranCurrency = :tranCurrency)"
            + "and (:channel is null or transactionLog.channel = :channel)"
            + "and (:biller is null or lower(transactionLog.billerName) like lower(:biller))"
            + "and (:consumerNumber is null or transactionLog.consumerNum = :consumerNumber)"
            + "and ((:transactionDateFrom is null or :transactionDateTo is null) or "
            + "transactionLog.tranDateTime between :transactionDateFrom and :transactionDateTo)" +
            "order by transactionLog.id desc "

    )
    List<TransactionLog> findByFilterCriteria(@Param("rrn") String rrn,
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
                                              @Param("isFinancial") Boolean isFinancialFlag,
                                              @Param("tranCurrency") String tranCurrency,
                                              @Param("channel") ChannelUI channel,
                                              @Param("biller") String biller,
                                              @Param("consumerNumber") String consumerNumber,
                                              @Param("transactionDateFrom") String transactionDateFrom,
                                              @Param("transactionDateTo") String transactionDateTo,
                                              Pageable sort
    );

    @Query("select count(transactionLog) from TransactionLog transactionLog "
            + " WHERE" +
            " (:rrn is null or transactionLog.rrn = :rrn)" +
            " and (:origDataElement is null or transactionLog.origDataElement = :origDataElement)"
            + "and (:respCode is null or transactionLog.respCode = :respCode)"
            + "and (:stan is null or transactionLog.stan = :stan)"
            + "and (:cnic is null or transactionLog.cnic = :cnic)"
            + "and (:transactionType is null or lower(transactionLog.apiName) like concat('%',lower(:transactionType),'%'))"
            + "and (:cardNumber is null or transactionLog.cardNumber = :cardNumber)"
            + "and (:accountNumber is null or transactionLog.accountNumber = :accountNumber)"
            + "and (:mobileNumber is null or transactionLog.mobileNumber = :mobileNumber)"
            + "and (:fileRefNumber is null or transactionLog.refNum = :fileRefNumber)"
            + "and (:apiName is null or lower(transactionLog.apiName) like lower(:apiName))"
            + "and (:serviceName is null or lower(transactionLog.serviceName) like lower(:serviceName))"
            + "and (:destinationMobile is null or transactionLog.destMobileNumber = :destinationMobile)"
            + "and (:illicoTransactionCodes is null or lower(transactionLog.apiName) like concat('%',lower(:illicoTransactionCodes),'%'))"

            + " and (:isFinancial is null or transactionLog.serviceName in (select transactionCode.serviceName from TransactionCode transactionCode where transactionCode.isFinancial = :isFinancial))"
            + "and (:tranCurrency is null or transactionLog.tranCurrency = :tranCurrency)"
            + "and (:channel is null or transactionLog.channel = :channel)"
            + "and (:biller is null or lower(transactionLog.billerName) like lower(:biller))"
            + "and (:consumerNumber is null or transactionLog.consumerNum = :consumerNumber)"
            + "and ((:transactionDateFrom is null or :transactionDateTo is null) or "
            + "transactionLog.tranDateTime between :transactionDateFrom and :transactionDateTo)" +
            "order by transactionLog.id desc "

    )
    Integer countFindByFilterCriteria(@Param("rrn") String rrn,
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
                                      @Param("isFinancial") Boolean isFinancial,
                                      @Param("tranCurrency") String tranCurrency,
                                      @Param("channel") ChannelUI channel,
                                      @Param("biller") String biller,
                                      @Param("consumerNumber") String consumerNumber,
                                      @Param("transactionDateFrom") String transactionDateFrom,
                                      @Param("transactionDateTo") String transactionDateTo

    );

    @Query("select transactionLog from TransactionLog transactionLog " +
            "where (:rrn is null or transactionLog.rrn like concat('%', :rrn, '%'))"
    )
    List<TransactionLog> findAllTransactionLog(@Param("rrn") String rrn, Pageable pageable);

    @Query("select count(transactionLog) from TransactionLog transactionLog "
            + " where (:rrn is null or transactionLog.rrn like concat('%', :rrn, '%'))"
    )
    Integer countAllBy(@Param("rrn") String rrn);


    /// /////////////////////////// Google Maps ////////////////////////

    @Query("select max(tlog.tranDateTime),tlog.mobileNumber from TransactionLog tlog where " +
            "( :mobileNumber is null or tlog.mobileNumber = :mobileNumber) and  " +
            " (:customer is null or tlog.mobileNumber = :customer)" +
            " and tlog.mobileNumber is not null and tlog.tranDateTime is not null " +
            "group by tlog.mobileNumber")
    List<Object[]> findAllTransactionDateTime(@Param("mobileNumber") String mobileNumber,
                                              @Param("customer") String customer);


//    @Query("select entity from TransactionLog entity where entity.id in (select max(transactionLog.id) from TransactionLog transactionLog " +
//            "where ( :mobileNumber is null or transactionLog.mobileNumber = :mobileNumber) and ( :customermobileNumber is null or transactionLog.mobileNumber = :customermobileNumber) and ( transactionLog.tranDateTime is not null )" +
//            " group by transactionLog.mobileNumber )"
//            + " and (:kycStatus is null or entity.mwCustomerDeviceSessionLog.customer.KYCStatus = :kycStatus) "
//            + " and (:isonline is null or entity.mwCustomerDeviceSessionLog.isExpired = :isonline) " +
//            "and entity.mwCustomerDeviceSessionLog.customer is not null"
//    )
//    List<TransactionLog> findAllTransactionLogCoordinates(@Param("customermobileNumber") String customermobileNumber,@Param("mobileNumber") String mobileNumber,
//                                                            @Param("kycStatus") String kycStatus,
//                                                            @Param("isonline") Boolean isonline
//                                                            );

//    select token from ws_log where id in (select max(id) from ws_log where token in (select token from mw_cust_devc_sess_log
//    where is_expired=0 and customer is not null)
//    and RESPCODE in ('00','1000')
//    group by mobilenumber
//

    @Query("select t from TransactionLog t where t.id in (select max(entity.id) from TransactionLog entity where entity.mwCustomerDeviceSessionLog.token in " +
            "(select mwDeviceSessions.token from MWCustomerDeviceSessionLog mwDeviceSessions where mwDeviceSessions.customer is not null and " +
            "mwDeviceSessions.isExpired = false )" +
            " and entity.respCode.code in ('00','1000')" +
            " group by entity.mobileNumber) "
            + " and (:kycStatus is null or t.mwCustomerDeviceSessionLog.customer.KYCStatus.id = :kycStatus) " +
            " and (:customermobileNumber is null or  t.mobileNumber = :customermobileNumber )" +
            " and (:mobileNumber is null or  t.mobileNumber = :mobileNumber ) and t.mobileNumber is not null"
    )
    List<TransactionLog> findAllActiveUsersCoordinates(@Param("customermobileNumber") String customermobileNumber,
                                                       @Param("mobileNumber") String mobileNumber,
                                                       @Param("kycStatus") Long kycStatus
    );


    @Query("select t from TransactionLog t where t.id in (select max(entity.id) from TransactionLog entity where entity.mwCustomerDeviceSessionLog.token in " +
            "(select mwDeviceSessions.token from MWCustomerDeviceSessionLog mwDeviceSessions where mwDeviceSessions.customer is not null and " +
            "mwDeviceSessions.isExpired = true )" +
            " and entity.respCode.code in ('00','1000')" +
            " group by entity.mobileNumber) "
            + " and (:kycStatus is null or t.mwCustomerDeviceSessionLog.customer.KYCStatus.id  = :kycStatus) " +
            " and (:customermobileNumber is null or  t.mobileNumber = :customermobileNumber )" +
            " and (:mobileNumber is null or  t.mobileNumber = :mobileNumber ) and t.mobileNumber is not null"
    )
    List<TransactionLog> findAllInActiveUsersCoordinates(
            @Param("customermobileNumber") String customermobileNumber,
            @Param("mobileNumber") String mobileNumber,
            @Param("kycStatus") Long kycStatus
    );


    @Query("select t from TransactionLog t where t.id in (select min(entity.id) from TransactionLog entity where entity.respCode.code in ('00','1000')" +
            " and entity.mobileNumber = :mobileNumber and entity.mwCustomerDeviceSessionLog is not null )"
    )
    List<TransactionLog> findFirstTimeLocationOfCustomer(@Param("mobileNumber") String mobileNumber);

    //      Huzaifa Elahi Customer Device Session History 20/06/25
    @Query("SELECT w " +
            "FROM TransactionLog w " +
            // **JPQL Association JOIN: ON clause hata diya gaya hai**
            "INNER JOIN w.webServiceSecurityParameters s " +
            " WHERE w.serviceName IN ('LogIn', 'LogOut')" + // WHERE clause ko uper move kiya gaya hai
            " and (:rrn is null or  w.rrn = :rrn )" +
//            " and (:customermobileNumber is null or  w.custName = :rrn )" +
            " and (:mobileNumber is null or  w.mobileNumber = :mobileNumber )" +
            " and (:deviceid is null or  s.deviceId = :deviceid )" + // s.deviceId use ho raha hai
            "and ((:transactionDateFrom is null or :transactionDateTo is null) or "
            + "w.tranDateTime between :transactionDateFrom and :transactionDateTo)" +
//            " and ( w.respCode.code in ('00','1000'))" +
            "order by w.tranDateTime desc"
    )
    List<TransactionLog> findLogInAndLogOutEntries(
            @Param("rrn") String rrn,
            @Param("mobileNumber") String mobileNumber,
            @Param("deviceid") String deviceid,
            @Param("transactionDateFrom") String transactionDateFrom,
            @Param("transactionDateTo") String transactionDateTo,
            Pageable pageable);

    @Query("SELECT count(w) " +
            "FROM TransactionLog w " +
            // **JPQL Association JOIN: ON clause hata diya gaya hai**
            "INNER JOIN w.webServiceSecurityParameters s " +
            " WHERE w.serviceName IN ('LogIn', 'LogOut')" + // WHERE clause ko uper move kiya gaya hai
            " and (:rrn is null or  w.rrn = :rrn )" +
//            " and (:customermobileNumber is null or  w.custName = :rrn )" +
            " and (:mobileNumber is null or  w.mobileNumber = :mobileNumber )" +
            " and (:deviceid is null or  s.deviceId = :deviceid )" + // s.deviceId use ho raha hai
            "and ((:transactionDateFrom is null or :transactionDateTo is null) or "
            + "w.tranDateTime between :transactionDateFrom and :transactionDateTo)"
            // COUNT query mein ORDER BY ki zaroorat nahi hoti, is liye hata diya gaya hai

    )
    Integer countLogInAndLogOutEntries(
            @Param("rrn") String rrn,
            @Param("mobileNumber") String mobileNumber,
            @Param("deviceid") String deviceid,
            @Param("transactionDateFrom") String transactionDateFrom,
            @Param("transactionDateTo") String transactionDateTo
    );
//      Huzaifa Elahi Customer Device Session History 20/06/25

    /// ////////////////////////////////////////////////////////////////


    // -- BULK DOWNLOAD METHOD Added by samreen koondhar 04/11/2025   ---
    @Query("select transactionLog from TransactionLog transactionLog "
            + " WHERE" +
            " (:rrn is null or transactionLog.rrn = :rrn)" +
            " and (:origDataElement is null or transactionLog.origDataElement = :origDataElement)"
            + "and (:respCode is null or transactionLog.respCode = :respCode)"
            + "and (:stan is null or transactionLog.stan = :stan)"
            + "and (:cnic is null or transactionLog.cnic = :cnic)"
            + "and (:transactionType is null or lower(transactionLog.apiName) like concat('%',lower(:transactionType),'%'))"
            + "and (:cardNumber is null or transactionLog.cardNumber = :cardNumber)"
            + "and (:accountNumber is null or transactionLog.accountNumber = :accountNumber)"
            + "and (:mobileNumber is null or transactionLog.mobileNumber = :mobileNumber)"
            + "and (:apiName is null or lower(transactionLog.apiName) like lower(:apiName))"
            + "and (:serviceName is null or lower(transactionLog.serviceName) like lower(:serviceName))"
            + "and (:destinationMobile is null or transactionLog.destMobileNumber = :destinationMobile)"
            + "and (:fileRefNumber is null or transactionLog.refNum = :fileRefNumber)"
            + "and (:illicoTransactionCodes is null or lower(transactionLog.apiName) like concat('%',lower(:illicoTransactionCodes),'%'))"

            + " and (:isFinancial is null or transactionLog.serviceName in (select transactionCode.serviceName from TransactionCode transactionCode where transactionCode.isFinancial = :isFinancial))"
            + "and (:tranCurrency is null or transactionLog.tranCurrency = :tranCurrency)"
            + "and (:channel is null or transactionLog.channel = :channel)"
            + "and (:biller is null or lower(transactionLog.billerName) like lower(:biller))"
            + "and (:consumerNumber is null or transactionLog.consumerNum = :consumerNumber)"
            + "and ((:transactionDateFrom is null or :transactionDateTo is null) or "
            + "transactionLog.tranDateTime between :transactionDateFrom and :transactionDateTo)" +
            "order by transactionLog.id desc "
    )
    List<TransactionLog> findAllForDownload(@Param("rrn") String rrn,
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
                                            @Param("isFinancial") Boolean isFinancialFlag,
                                            @Param("tranCurrency") String tranCurrency,
                                            @Param("channel") ChannelUI channel,
                                            @Param("biller") String biller,
                                            @Param("consumerNumber") String consumerNumber,
                                            @Param("transactionDateFrom") String transactionDateFrom,
                                            @Param("transactionDateTo") String transactionDateTo

    );
// end ------------------------------------------------------------------


    // Samreen Koondhar: Updated Duplicate Request query to include RRN and remove RefNum 01-01-2026
    @Query(value = "SELECT * FROM ws_log WHERE servicename IN ('RaastFundsTransferOut','RaastFundsTransferIn') " +
            "AND respcode = '56' AND reserved = '1' AND (RESERVED2 IS NULL OR RESERVED2 = '0') " +
            "AND (:serviceName IS NULL OR SERVICENAME LIKE '%' || :serviceName || '%') " +
            "AND (:tranType IS NULL OR TRANTYPE LIKE '%' || :tranType || '%') " +
            "AND (:raastMsgId IS NULL OR RAAST_MSG_ID LIKE '%' || :raastMsgId || '%') " +
            "AND (:txnRef IS NULL OR TXNREFNUM LIKE '%' || :txnRef || '%') " +
            "AND (:rrn IS NULL OR RRN LIKE '%' || :rrn || '%') " +
            "ORDER BY id DESC", nativeQuery = true)
    List<TransactionLog> findDuplicateRequests(
            @Param("serviceName") String serviceName,
            @Param("tranType") String tranType,
            @Param("raastMsgId") String raastMsgId,
            @Param("txnRef") String txnRef,
            @Param("rrn") String rrn,
            Pageable pageable
    );

    // Samreen Koondhar: Updated count query for Duplicate Request with RRN 01-01-2026
    @Query(value = "SELECT count(*) FROM ws_log WHERE servicename IN ('RaastFundsTransferOut','RaastFundsTransferIn') " +
            "AND respcode = '56' AND reserved = '1' AND (RESERVED2 IS NULL OR RESERVED2 = '0') " +
            "AND (:serviceName IS NULL OR SERVICENAME LIKE '%' || :serviceName || '%') " +
            "AND (:tranType IS NULL OR TRANTYPE LIKE '%' || :tranType || '%') " +
            "AND (:raastMsgId IS NULL OR RAAST_MSG_ID LIKE '%' || :raastMsgId || '%') " +
            "AND (:txnRef IS NULL OR TXNREFNUM LIKE '%' || :txnRef || '%') " +
            "AND (:rrn IS NULL OR RRN LIKE '%' || :rrn || '%')", nativeQuery = true)
    Integer countDuplicateRequests(
            @Param("serviceName") String serviceName,
            @Param("tranType") String tranType,
            @Param("raastMsgId") String raastMsgId,
            @Param("txnRef") String txnRef,
            @Param("rrn") String rrn
    );


    @Query(value = "SELECT * FROM ws_log WHERE servicename IN ('RaastFundsTransferIn') " +
        "AND respcode = '00' AND (CANCEL_REQ_SUBMITTED is null OR CANCEL_REQ_SUBMITTED = '0') " +
        "AND (:serviceName IS NULL OR SERVICENAME LIKE '%' || :serviceName || '%') " +
        "AND (:tranType IS NULL OR TRANTYPE LIKE '%' || :tranType || '%') " +
        "AND (:raastMsgId IS NULL OR RAAST_MSG_ID LIKE '%' || :raastMsgId || '%') " +
        "AND (:txnRef IS NULL OR TXNREFNUM LIKE '%' || :txnRef || '%') " +
        "AND (:rrn IS NULL OR RRN LIKE '%' || :rrn || '%') " +
        "ORDER BY id DESC", nativeQuery = true)
    List<TransactionLog> findRequestsForCancellation(
        @Param("serviceName") String serviceName,
        @Param("tranType") String tranType,
        @Param("raastMsgId") String raastMsgId,
        @Param("txnRef") String txnRef,
        @Param("rrn") String rrn,
        Pageable pageable
    );

    @Query(value = "SELECT count(*) FROM ws_log WHERE servicename IN ('RaastFundsTransferIn') " +
        "AND respcode = '00' AND (CANCEL_REQ_SUBMITTED is null OR CANCEL_REQ_SUBMITTED = '0') " +
        "AND (:serviceName IS NULL OR SERVICENAME LIKE '%' || :serviceName || '%') " +
        "AND (:tranType IS NULL OR TRANTYPE LIKE '%' || :tranType || '%') " +
        "AND (:raastMsgId IS NULL OR RAAST_MSG_ID LIKE '%' || :raastMsgId || '%') " +
        "AND (:txnRef IS NULL OR TXNREFNUM LIKE '%' || :txnRef || '%') " +
        "AND (:rrn IS NULL OR RRN LIKE '%' || :rrn || '%')", nativeQuery = true)
    Integer countRequestsForCancellation(
        @Param("serviceName") String serviceName,
        @Param("tranType") String tranType,
        @Param("raastMsgId") String raastMsgId,
        @Param("txnRef") String txnRef,
        @Param("rrn") String rrn
    );
}
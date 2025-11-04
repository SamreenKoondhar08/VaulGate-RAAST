package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.IllicoRequestTransactionCodes;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Models.ComplianceLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface ComplianceLogRepository extends JpaRepository<ComplianceLog, Long> {
    List<ComplianceLog> findAll();

    @Query("select complianceLog from ComplianceLog complianceLog "
            + " WHERE" +
            " (:rrn is null or complianceLog.rrn = :rrn)" +
            " and (:origDataElement is null or complianceLog.origDataElement = :origDataElement)"
            + "and (:respCode is null or complianceLog.respCode = :respCode)"
            + "and (:stan is null or complianceLog.stan = :stan)"
            + "and (:cnic is null or complianceLog.cnic = :cnic)"
            + "and (:transactionType is null or lower(complianceLog.apiName) like concat('%',lower(:transactionType),'%'))"
            + "and (:cardNumber is null or complianceLog.cardNumber = :cardNumber)"
            + "and (:accountNumber is null or complianceLog.accountNumber = :accountNumber)"
            + "and (:mobileNumber is null or complianceLog.mobileNumber = :mobileNumber)"
            + "and (:apiName is null or lower(complianceLog.apiName) like lower(:apiName))"
            + "and (:serviceName is null or lower(complianceLog.serviceName) like lower(:serviceName))"
            + "and (:destinationMobile is null or complianceLog.destMobileNumber = :destinationMobile)"
            + "and (:fileRefNumber is null or complianceLog.refNum = :fileRefNumber)"
            + "and (:illicoTransactionCodes is null or lower(complianceLog.apiName) like concat('%',lower(:illicoTransactionCodes),'%'))"

            + " and (:isFinancial is null or complianceLog.serviceName in (select transactionCode.serviceName from TransactionCode transactionCode where transactionCode.isFinancial = :isFinancial))"
            + "and (:tranCurrency is null or complianceLog.tranCurrency = :tranCurrency)"
            + "and (:channel is null or complianceLog.channel = :channel)"
            + "and (:biller is null or lower(complianceLog.billerName) like lower(:biller))"
            + "and (:consumerNumber is null or complianceLog.consumerNum = :consumerNumber)"
            + "and ((:transactionDateFrom is null or :transactionDateTo is null) or "
            + "complianceLog.tranDateTime between :transactionDateFrom and :transactionDateTo)" +
            "order by complianceLog.id desc "

    )List<ComplianceLog> findByFilterCriteria(@Param("rrn") String rrn,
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
                                              @Param("biller")  String biller,
                                              @Param("consumerNumber")  String consumerNumber,
                                              @Param("transactionDateFrom") String transactionDateFrom,
                                              @Param("transactionDateTo") String transactionDateTo,
                                              Pageable sort
    );

    @Query("select count(complianceLog) from ComplianceLog complianceLog "
            + " WHERE" +
            " (:rrn is null or complianceLog.rrn = :rrn)" +
            " and (:origDataElement is null or complianceLog.origDataElement = :origDataElement)"
            + "and (:respCode is null or complianceLog.respCode = :respCode)"
            + "and (:stan is null or complianceLog.stan = :stan)"
            + "and (:cnic is null or complianceLog.cnic = :cnic)"
            + "and (:transactionType is null or lower(complianceLog.apiName) like concat('%',lower(:transactionType),'%'))"
            + "and (:cardNumber is null or complianceLog.cardNumber = :cardNumber)"
            + "and (:accountNumber is null or complianceLog.accountNumber = :accountNumber)"
            + "and (:mobileNumber is null or complianceLog.mobileNumber = :mobileNumber)"
            + "and (:fileRefNumber is null or complianceLog.refNum = :fileRefNumber)"
            + "and (:apiName is null or lower(complianceLog.apiName) like lower(:apiName))"
            + "and (:serviceName is null or lower(complianceLog.serviceName) like lower(:serviceName))"
            + "and (:destinationMobile is null or complianceLog.destMobileNumber = :destinationMobile)"
            + "and (:illicoTransactionCodes is null or lower(complianceLog.apiName) like concat('%',lower(:illicoTransactionCodes),'%'))"

            + " and (:isFinancial is null or complianceLog.serviceName in (select transactionCode.serviceName from TransactionCode transactionCode where transactionCode.isFinancial = :isFinancial))"
            + "and (:tranCurrency is null or complianceLog.tranCurrency = :tranCurrency)"
            + "and (:channel is null or complianceLog.channel = :channel)"
            + "and (:biller is null or lower(complianceLog.billerName) like lower(:biller))"
            + "and (:consumerNumber is null or complianceLog.consumerNum = :consumerNumber)"
            + "and ((:transactionDateFrom is null or :transactionDateTo is null) or "
            + "complianceLog.tranDateTime between :transactionDateFrom and :transactionDateTo)" +
            "order by complianceLog.id desc "

    )Integer countFindByFilterCriteria(@Param("rrn") String rrn,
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
                                       @Param("channel")   ChannelUI channel,
                                       @Param("biller")  String biller,
                                       @Param("consumerNumber")  String consumerNumber,
                                       @Param("transactionDateFrom") String transactionDateFrom,
                                       @Param("transactionDateTo") String transactionDateTo

    );

    @Query("select complianceLog from ComplianceLog complianceLog " +
            "where (:rrn is null or complianceLog.rrn like concat('%', :rrn, '%'))"
    )
    List<ComplianceLog> findAllComplianceLog(@Param("rrn") String rrn, Pageable pageable);

    @Query("select count(complianceLog) from ComplianceLog complianceLog "
            + " where (:rrn is null or complianceLog.rrn like concat('%', :rrn, '%'))"
    )
    Integer countAllBy(@Param("rrn") String rrn);


    ////////////////////////////// Google Maps ////////////////////////

    @Query("select max(clog.tranDateTime),clog.mobileNumber from ComplianceLog clog where " +
            "( :mobileNumber is null or clog.mobileNumber = :mobileNumber) and  " +
            " (:customer is null or clog.mobileNumber = :customer)" +
            " and clog.mobileNumber is not null and clog.tranDateTime is not null " +
            "group by clog.mobileNumber")
    List<Object[]> findAllTransactionDateTime(@Param("mobileNumber") String mobileNumber,
                                              @Param("customer") String customer);


    @Query("select c from ComplianceLog c where c.id in (select max(entity.id) from ComplianceLog entity where entity.mwCustomerDeviceSessionLog.token in " +
            "(select mwDeviceSessions.token from MWCustomerDeviceSessionLog mwDeviceSessions where mwDeviceSessions.customer is not null and " +
            "mwDeviceSessions.isExpired = false )" +
            " and entity.respCode.code in ('00','1000')" +
            " group by entity.mobileNumber) "
            + " and (:kycStatus is null or c.mwCustomerDeviceSessionLog.customer.KYCStatus.id = :kycStatus) " +
            " and (:customermobileNumber is null or  c.mobileNumber = :customermobileNumber )" +
            " and (:mobileNumber is null or  c.mobileNumber = :mobileNumber ) and c.mobileNumber is not null"
    )
    List<ComplianceLog> findAllActiveUsersCoordinates(@Param("customermobileNumber") String customermobileNumber,
                                                      @Param("mobileNumber") String mobileNumber,
                                                      @Param("kycStatus") Long kycStatus
    );


    @Query("select c from ComplianceLog c where c.id in (select max(entity.id) from ComplianceLog entity where entity.mwCustomerDeviceSessionLog.token in " +
            "(select mwDeviceSessions.token from MWCustomerDeviceSessionLog mwDeviceSessions where mwDeviceSessions.customer is not null and " +
            "mwDeviceSessions.isExpired = true )" +
            " and entity.respCode.code in ('00','1000')" +
            " group by entity.mobileNumber) "
            + " and (:kycStatus is null or c.mwCustomerDeviceSessionLog.customer.KYCStatus.id  = :kycStatus) " +
            " and (:customermobileNumber is null or  c.mobileNumber = :customermobileNumber )" +
            " and (:mobileNumber is null or  c.mobileNumber = :mobileNumber ) and c.mobileNumber is not null"
    )
    List<ComplianceLog> findAllInActiveUsersCoordinates(
            @Param("customermobileNumber") String customermobileNumber,
            @Param("mobileNumber") String mobileNumber,
            @Param("kycStatus") Long kycStatus
    );


    @Query("select c from ComplianceLog c where c.id in (select min(entity.id) from ComplianceLog entity where entity.respCode.code in ('00','1000')" +
            " and entity.mobileNumber = :mobileNumber and entity.mwCustomerDeviceSessionLog is not null )"
    )
    List<ComplianceLog> findFirstTimeLocationOfCustomer(@Param("mobileNumber") String mobileNumber);

    //      Huzaifa Elahi Customer Device Session History 20/06/25
    @Query("SELECT w " +
            "FROM ComplianceLog w " +
            "INNER JOIN WebServiceSecurityParameters s ON s.id = w.webServiceSecurityParameters.id " +
            " and (:rrn is null or  w.rrn = :rrn )" +
//            " and (:customermobileNumber is null or  w.custName = :rrn )" +
            " and (:mobileNumber is null or  w.mobileNumber = :mobileNumber )" +
            " and (:deviceid is null or  w.webServiceSecurityParameters.deviceId = :deviceid )" +
            "and ((:transactionDateFrom is null or :transactionDateTo is null) or "
            + "w.tranDateTime between :transactionDateFrom and :transactionDateTo)" +
//            " and ( w.respCode.code in ('00','1000'))" +
            "WHERE w.serviceName IN ('LogIn', 'LogOut')" +
            "order by w.tranDateTime desc"
    )
    List<ComplianceLog> findLogInAndLogOutEntries(
            @Param("rrn") String rrn,
            @Param("mobileNumber") String mobileNumber,
            @Param("deviceid") String deviceid,
            @Param("transactionDateFrom") String transactionDateFrom,
            @Param("transactionDateTo") String transactionDateTo,
            Pageable pageable);

    @Query("SELECT count(w) " +
            "FROM ComplianceLog w " +
            "INNER JOIN WebServiceSecurityParameters s ON s.id = w.webServiceSecurityParameters.id " +
            " and (:rrn is null or  w.rrn = :rrn )" +
//            " and (:customermobileNumber is null or  w.custName = :rrn )" +
            " and (:mobileNumber is null or  w.mobileNumber = :mobileNumber )" +
            " and (:deviceid is null or  w.webServiceSecurityParameters.deviceId = :deviceid )" +
            "and ((:transactionDateFrom is null or :transactionDateTo is null) or "
            + "w.tranDateTime between :transactionDateFrom and :transactionDateTo)" +

//            " and ( w.respCode.code in ('00','1000'))" +
            "WHERE w.serviceName IN ('LogIn', 'LogOut')" +
            "order by w.tranDateTime desc"
    )
    Integer countLogInAndLogOutEntries(
            @Param("rrn") String rrn,
            @Param("mobileNumber") String mobileNumber,
            @Param("deviceid") String deviceid,
            @Param("transactionDateFrom") String transactionDateFrom,
            @Param("transactionDateTo") String transactionDateTo
    );


    ///////////////////////////////////////////////////////////////////


// ---  BULK DOWNLOAD METHOD  Added by Samreen Koondhar on 04/11/2025----- --
    @Query("select complianceLog from ComplianceLog complianceLog "
            + " WHERE" +
            " (:rrn is null or complianceLog.rrn = :rrn)" +
            " and (:origDataElement is null or complianceLog.origDataElement = :origDataElement)"
            + "and (:respCode is null or complianceLog.respCode = :respCode)"
            + "and (:stan is null or complianceLog.stan = :stan)"
            + "and (:cnic is null or complianceLog.cnic = :cnic)"
            + "and (:transactionType is null or lower(complianceLog.apiName) like concat('%',lower(:transactionType),'%'))"
            + "and (:cardNumber is null or complianceLog.cardNumber = :cardNumber)"
            + "and (:accountNumber is null or complianceLog.accountNumber = :accountNumber)"
            + "and (:mobileNumber is null or complianceLog.mobileNumber = :mobileNumber)"
            + "and (:apiName is null or lower(complianceLog.apiName) like lower(:apiName))"
            + "and (:serviceName is null or lower(complianceLog.serviceName) like lower(:serviceName))"
            + "and (:destinationMobile is null or complianceLog.destMobileNumber = :destinationMobile)"
            + "and (:fileRefNumber is null or complianceLog.refNum = :fileRefNumber)"
            + "and (:illicoTransactionCodes is null or lower(complianceLog.apiName) like concat('%',lower(:illicoTransactionCodes),'%'))"

            + " and (:isFinancial is null or complianceLog.serviceName in (select transactionCode.serviceName from TransactionCode transactionCode where transactionCode.isFinancial = :isFinancial))"
            + "and (:tranCurrency is null or complianceLog.tranCurrency = :tranCurrency)"
            + "and (:channel is null or complianceLog.channel = :channel)"
            + "and (:biller is null or lower(complianceLog.billerName) like lower(:biller))"
            + "and (:consumerNumber is null or complianceLog.consumerNum = :consumerNumber)"
            + "and ((:transactionDateFrom is null or :transactionDateTo is null) or "
            + "complianceLog.tranDateTime between :transactionDateFrom and :transactionDateTo)" +
            "order by complianceLog.id desc "
    )
    List<ComplianceLog> findAllForDownload(@Param("rrn") String rrn,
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
                                           @Param("biller")  String biller,
                                           @Param("consumerNumber")  String consumerNumber,
                                           @Param("transactionDateFrom") String transactionDateFrom,
                                           @Param("transactionDateTo") String transactionDateTo

    );
// end ------------------------------------------------------------------

}
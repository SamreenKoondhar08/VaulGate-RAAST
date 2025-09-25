package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;

import com.gmail.moeez.spring.Backend.Models.CMS.*;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.MWCustConfig;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerSendPINHistoryRepository;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerSendSecurityQuestionsHistoryRepository;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.MWCustomerRepository;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.MWCustomerSearchEntityRepository;
import com.gmail.moeez.spring.Backend.Repositories.MWCustomerConfigRepository;
import com.gmail.moeez.spring.Backend.Repositories.MWCustomerDeviceSessionRepository;
import com.gmail.moeez.spring.Backend.RequestHandler.RequestHandlerService;
import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MWCustomerImplementation {
    private MyLogger Logger = MyLogger.getLogger(this.getClass());

    @Autowired
    private CMSCustomerSendSecurityQuestionsHistoryRepository cmsCustomerSendSecurityQuestionsHistoryRepository;

    @Autowired
    private MWCustomerRepository mwCustomerRepository;

    @Autowired
    private MWCustomerSearchEntityRepository mwCustomerSearchEntityRepository;

    @Autowired
    private RequestHandlerService requestHandlerService;

    @Autowired
    private CMSCustomerSendPINHistoryRepository cmsCustomerSendPINHistoryRepository;

    @Autowired
    private MWCustomerDeviceSessionRepository mwCustomerDeviceSessionRepository;
    @Autowired
    private MWCustomerConfigRepository mwCustomerConfigRepository;

    public MWCustomerImplementation() {
    }

    public MWCustomerImplementation(MWCustomerRepository mwCustomerRepository) {
        this.mwCustomerRepository = mwCustomerRepository;
    }

    public List<MWCustomer> findAllCustomers() {
        return this.mwCustomerRepository.findAll();
    }

    public List<MWCustomer> findAllMWCustomer(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("usernameOrFirstName") String usernameOrFirstName
    ) {
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.mwCustomerRepository.findAllMWCustomer(usernameOrFirstName, pageable);
    }

    public Integer countAll(@Param("usernameOrFirstName") String usernameOrFirstName) {
        return this.mwCustomerRepository.countAllBy(usernameOrFirstName);
    }

    public List<MWCustomer> findAllMWCustomerIsMigratedActive(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("usernameOrFirstName") String usernameOrFirstName
    ) {
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.mwCustomerRepository.findAllMWCustomerIsMigratedActive(usernameOrFirstName, pageable);
    }

    public Integer countAllMWCustomerIsMigratedActive(@Param("usernameOrFirstName") String usernameOrFirstName) {
        return this.mwCustomerRepository.countAllMWCustomerIsMigratedActiveBy(usernameOrFirstName);
    }

    ////////////////////////////////////////////////////////////////////////////////////////////
    /*
    Note: MW Customer Send PIN History List
     */

    public List<CustomerSendPINHistory> findCustomerSendPINHistoryByFilter(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,
            @Param("user") User user,
            @Param("mwCustomer") MWCustomer mwCustomer,
            @Param("pinSendFromDate") LocalDateTime pinSendFromDate,
            @Param("pinSendToDate") LocalDateTime pinSendToDate
    ) {
        return this.cmsCustomerSendPINHistoryRepository.findCustomerSendPINHistoryByFilter(
                user,
                mwCustomer,
                pinSendFromDate,
                pinSendToDate,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countCustomerSendPINHistoryByFilter(
            @Param("user") User user,
            @Param("mwCustomer") MWCustomer mwCustomer,
            @Param("pinSendFromDate") LocalDateTime pinSendFromDate,
            @Param("pinSendToDate") LocalDateTime pinSendToDate
    ) {
        return this.cmsCustomerSendPINHistoryRepository.countCustomerSendPINHistoryByFilter(
                user,
                mwCustomer,
                pinSendFromDate,
                pinSendToDate
        );
    }


    public CustomerSendSecurityQuestionsHistory save(CustomerSendSecurityQuestionsHistory customerSendSecurityQuestionsHistory){
        return this.cmsCustomerSendSecurityQuestionsHistoryRepository.save(customerSendSecurityQuestionsHistory);
    }

    public CustomerSendPINHistory save(CustomerSendPINHistory entity) {
        return this.cmsCustomerSendPINHistoryRepository.save(entity);
    }


    public List<MWCustomer> findAllCustomersLocations(@Param("customer") MWCustomer customer, @Param("mobilenumber") String mobilenumber, @Param("kycstatus") Long kycstatus) {
        return this.mwCustomerRepository.findAllCustomersLocations(customer, mobilenumber, kycstatus);
    }

    public List<MWCustomer> findAllCustomersLocationsOnline(@Param("customer") MWCustomer customer,@Param("mobilenumber") String mobilenumber, @Param("kycstatus") Long kycstatus){
        return this.mwCustomerRepository.findAllCustomersLocationsOnline(customer,mobilenumber,kycstatus);
    }

    public List<MWCustomer> findAllCustomersLocationsOffline(@Param("customer") MWCustomer customer,@Param("mobilenumber") String mobilenumber, @Param("kycstatus") Long kycstatus){
        return this.mwCustomerRepository.findAllCustomersLocationsOffline(customer,mobilenumber,kycstatus);
    }

    public List<MWCustomerDeviceSessionLog> findIsCustomerActive(@Param("customer") MWCustomer customer) {
        return this.mwCustomerDeviceSessionRepository.findIsCustomerActive(customer);
    }

    ////////////////////////////////////////////////////////////////////////
    /*
    Customer page search filter query implementation
     */

//    public List<MWCustomer> findMWCustomerByFilterCriteria(
//            @Param("offset") Integer offset,
//            @Param("limit") Integer limit,
//            @Param("sortOrders") List<GridSortFields> sortFields,
////            @Param("customerId") String customerId,
//            @Param("firstName") String firstName,
//            @Param("lastName") String lastName,
//            @Param("cnic") String cnic,
//            @Param("customerStatus") String customerStatus,
//            @Param("isMigrateActive") String isMigrateActive,
//            @Param("isMigrated") String isMigrated,
//            @Param("firstLogin") String firstLogin,
//            @Param("mobileNumber") String mobileNumber
//    ) {
////        Logger.info("this.mwCustomerRepository.findByFilterCriteria called");
//        List<MWCustomer> list = this.mwCustomerRepository.findByFilterCriteria(
////                customerId,
//                firstName,
//                lastName,
//                cnic,
//                customerStatus,
//                isMigrateActive,
//                isMigrated,
//                firstLogin,
//                mobileNumber,
//                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
//        );
//
//        return list;
//
//    }
//
//    public Integer countFindMWCustomerByFilterCriteria(
//            @Param("firstName") String firstName,
//            @Param("lastName") String lastName,
//            @Param("cnic") String cnic,
//            @Param("customerStatus") String customerStatus,
//            @Param("isMigrateActive") String isMigrateActive,
//            @Param("isMigrated") String isMigrated,
//            @Param("firstLogin") String firstLogin,
//            @Param("mobileNumber") String mobileNumber
//    ) {
//        return this.mwCustomerRepository.countFindByFilterCriteria(
////                customerId,
//                firstName,
//                lastName,
//                cnic,
//                customerStatus,
//                isMigrateActive,
//                isMigrated,
//                firstLogin,
//                mobileNumber
//        );
//
//    }

    public long countAlInteger() {
        return this.mwCustomerRepository.count();

    }

    ////////////////////////////////////////////////////////////////////////


    ////////////////////////////////////////////////////////////////////////////////////////////
    /*
    Note: Customer Send Security Question History List
     */

    public List<CustomerSendSecurityQuestionsHistory> findCustomerWalletHistoryByFilter(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("user") User user,
            @Param("secretQuestionSendFromDate") LocalDateTime secretQuestionSendFromDate,
            @Param("secretQuestionSendToDate") LocalDateTime secretQuestionSendToDate,
            @Param("mwCustomer") MWCustomerSearchEntity mwCustomer
    ){
        return this.mwCustomerRepository.findCustomerSendSecurityQuestionsHistoryByFilter(
                user,
                secretQuestionSendFromDate,
                secretQuestionSendToDate,
                mwCustomer,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFindCustomerSendSecurityQuestionsHistoryByFilter(
            @Param("user") User user,
            @Param("secretQuestionSendFromDate") LocalDateTime secretQuestionSendFromDate,
            @Param("secretQuestionSendToDate") LocalDateTime secretQuestionSendToDate,
            @Param("mwCustomer") MWCustomerSearchEntity mwCustomer
    ){
        return this.mwCustomerRepository.countFindCustomerSendSecurityQuestionsHistoryByFilter(
                user,
                secretQuestionSendFromDate,
                secretQuestionSendToDate,
                mwCustomer
        );
    }


    /////////////////////////////////////////////////////////////////////////////////////////////


















    /*
    Customer Search Entity page search filter query implementation
     */

    public List<MWCustomerSearchEntity> findMWCustomerSearchEntityByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,
//            @Param("customerId") String customerId,
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("cnic") String cnic,
            @Param("customerStatus") String customerStatus,
            @Param("isMigrateActive") String isMigrateActive,
            @Param("isMigrated") String isMigrated,
            @Param("firstLogin") String firstLogin,
            @Param("mobileNumber") String mobileNumber,
            @Param("hasWallet") String hasWallet,
            @Param("migrateBalanceEnabled") String migrateBalanceEnabled
    ) {
//        Logger.info("this.mwCustomerRepository.findByFilterCriteria called");
        List<MWCustomerSearchEntity> list = this.mwCustomerSearchEntityRepository.findByFilterCriteria(
//                customerId,
                firstName,
                lastName,
                cnic,
                customerStatus,
                isMigrateActive,
                isMigrated,
                firstLogin,
                mobileNumber,
                hasWallet,
                migrateBalanceEnabled,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

        return list;

    }

    public Integer countFindMWCustomerSearchEntityByFilterCriteria(
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("cnic") String cnic,
            @Param("customerStatus") String customerStatus,
            @Param("isMigrateActive") String isMigrateActive,
            @Param("isMigrated") String isMigrated,
            @Param("firstLogin") String firstLogin,
            @Param("mobileNumber") String mobileNumber,
            @Param("hasWallet") String hasWallet,
            @Param("migrateBalanceEnabled") String migrateBalanceEnabled
    ) {
        return this.mwCustomerSearchEntityRepository.countFindByFilterCriteria(
//                customerId,
                firstName,
                lastName,
                cnic,
                customerStatus,
                isMigrateActive,
                isMigrated,
                firstLogin,
                mobileNumber,
                hasWallet,
                migrateBalanceEnabled
        );

    }

    public List<MWCustomerSearchEntity> findMWCustomerSearchEntityByNumber(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,

            @Param("mobileNumber") String mobileNumber

    ) {
//        Logger.info("this.mwCustomerRepository.findByFilterCriteria called");
        List<MWCustomerSearchEntity> list = this.mwCustomerSearchEntityRepository.findByNumber(

                mobileNumber,

                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

        return list;

    }
//    huz join

    public List<MWCustomerSearchEntity> findMWCustomerSearchEntityByNumberJoin(
            @Param("offset") Integer offset,
            @Param("limit") Integer limit,
            @Param("sortOrders") List<GridSortFields> sortFields,

            @Param("mobileNumber") String mobileNumber
    ) {
        List<MWCustomerSearchEntity> list = this.mwCustomerSearchEntityRepository.findByNumberJoin(

                mobileNumber,

                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

        return list;

    }
//
//    public List<MWCustomerSearchEntity> findCustomerDevices(
//            @Param("offset") Integer offset,
//            @Param("limit") Integer limit,
//            @Param("sortOrders") List<GridSortFields> sortFields,
//
//            @Param("mobileNumber") String mobileNumber
//
//    ) {
//
//        List<MWCustomerSearchEntity> list = this.mwCustomerSearchEntityRepository.findDevices(
//
//                mobileNumber,
//
//                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
//        );
//
//        return list;
//
//    }
//    public List<MWCustomerSearchEntity> findCustomerDevices(
//            @Param("offset") Integer offset,
//            @Param("limit") Integer limit,
//            @Param("sortOrders") List<GridSortFields> sortFields,
//            @Param("mobileNumber") String mobileNumber
//    ) {
//        Pageable pageable = new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)));
//        return this.mwCustomerSearchEntityRepository.findDevices(mobileNumber, pageable);
//    }


// huz x-join-x
    public Integer countFindMWCustomerSearchEntityByNumber(

            @Param("hasWallet") String hasWallet

    ) {
        return this.mwCustomerSearchEntityRepository.countFindByNumber(

                hasWallet

        );

    }


    public MWCustomer save(MWCustomer mwCustomer){
        return this.mwCustomerRepository.save(mwCustomer);
    }

    public MWCustomer findMWCustomerByMobileNumber(String mobilenumber){
        return this.mwCustomerRepository.findMWCustomerByMobileNumber(mobilenumber);
    }

    public MWCustConfig findByCategoryAndCustomertype(String category, String customertype){
        return this.mwCustomerConfigRepository.findByCategoryAndCustomertype(category,customertype);
    }
    /////////////////////////////////////////////////////////////////////////////////////////////

    public RequestHandlerService getRequestHandlerService() {
        return requestHandlerService;
    }


    ////////////////////////// Babar Added on 14/9/2022 //////////////////////////////


    public MWCustomer findThroughIdValue(@Param("id")long id){

        return  this.mwCustomerRepository.findThroughIdValue(id);

    }

    ////////////////////////// Babar Added on 14/9/2022 //////////////////////////////

    public Integer countAllCustomerLogin(){

        return  this.mwCustomerDeviceSessionRepository.countAllCustomerLogin();
    }

}

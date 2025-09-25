    package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;

    import com.gmail.moeez.spring.Backend.Models.CMS.*;
    import com.gmail.moeez.spring.Backend.Models.Customer.CustomerConfig;
    import com.gmail.moeez.spring.Backend.Models.MWCustConfig;
    import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindLog;
    import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
    import com.gmail.moeez.spring.Backend.Models.SecurityQuestions.CustomerSecurityQuestions;
    import com.gmail.moeez.spring.Backend.Models.User.User;
    import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerSendPINHistoryRepository;
    import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerSendSecurityQuestionsHistoryRepository;
    import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.MWCustomerRepository;
    import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.MWCustomerSearchEntityRepository;
    import com.gmail.moeez.spring.Backend.Repositories.MWCustDeviceBindLogRepository;
    import com.gmail.moeez.spring.Backend.Repositories.MWCustDeviceLogRepository;
    import com.gmail.moeez.spring.Backend.Repositories.MWCustomerConfigRepository;
    import com.gmail.moeez.spring.Backend.Repositories.MWCustomerDeviceSessionRepository;
    import com.gmail.moeez.spring.Backend.RequestHandler.RequestHandlerService;
    import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
    import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
    import com.gmail.moeez.spring.ui.util.GridSortFields;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.data.domain.Pageable;
    import org.springframework.data.domain.Sort;
    import org.springframework.data.repository.query.Param;
    import org.springframework.stereotype.Service;

    import java.time.LocalDate;
    import java.time.LocalDateTime;
    import java.util.Collections;
    import java.util.List;
    import java.util.stream.Collectors;

    @Service
    public class DeviceBindLogImplementation {

        @Autowired
        private MWCustomerRepository mwCustomerRepository;

        @Autowired
        private MWCustDeviceBindLogRepository mwCustDeviceBindLogRepository;

        @Autowired
        private MWCustDeviceLogRepository mwCustDeviceLogRepository;

        public List<MWCustDeviceBindLog> getDeviceLogsByMobileNumber(MWCustomerSearchEntity entity) {
//            // Step 1: Find customer search entity by mobile number
//            List<MWCustomer> customerSearchEntities = mwCustomerRepository.findByMobileNumber(mobileNumber);
//
//            if (customerSearchEntities.isEmpty()) {
//                return Collections.emptyList();
//            }
            // Step 2: Find bind logs by customer ID
//                MWCustomer customerSearchEntity = customerSearchEntities.get(0);
                List<MWCustDeviceBindLog> bindLogs = mwCustomerRepository.findByCustomerEntity(entity);
                System.out.println("bindLogs "+bindLogs);
            return bindLogs;
        }

        public Integer countDevice(@Param("customerSearchEntity") MWCustomerSearchEntity customerSearchEntity){
            return this.mwCustomerRepository.countDevice(customerSearchEntity);
        }

//        public Integer checkforduplicates(@Param("AccountNumber") String AccountNumber ) {
//            return  this.cmsLinkedAccountRepository.checkforduplicates(AccountNumber);
//        }
        public void deletebyDeviceId(Long deviceId){
            this.mwCustDeviceBindLogRepository.deleteByDeviceId(deviceId);
        }

//        added by fatima 18/6/25   //

        public List<MWCustDeviceLog> findAllDevices() {
            return this.mwCustDeviceLogRepository.findAll(Sort.by(Sort.Direction.ASC, "deviceModel"));
        }

        public Integer countAllDevices() {
            return (int) this.mwCustDeviceLogRepository.count();
        }


        public List<MWCustDeviceBindLog> findAllCustDeviceBindLog(){
            return this.mwCustDeviceBindLogRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        }

        public List<MWCustDeviceBindLog> findAllCustDeviceBindLog(
                Integer offset,
                Integer limit,
                List<GridSortFields> sortFields,
                LocalDate createFromDate,
                LocalDate createToDate,
                String status,
                String customerId
        ) {
            // Add logging to debug the date filtering
            System.out.println("=== DeviceBindLogImplementation.findAllCustDeviceBindLog ===");
            System.out.println("createFromDate: " + createFromDate);
            System.out.println("createToDate: " + createToDate);
            System.out.println("status: " + status);
            System.out.println("customerId: " + customerId);
            System.out.println("offset: " + offset + ", limit: " + limit);

            List<MWCustDeviceBindLog> results = this.mwCustDeviceBindLogRepository.findAllCustDeviceBindLog(
                    createFromDate,
                    createToDate,
                    status,
                    customerId,
                    new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
            );

            System.out.println("Results count: " + results.size());
            return results;
        }

        public Integer countAll(
                LocalDate createFromDate,
                LocalDate createToDate,
                String status,
                String customerId
        ) {
            // Add logging to debug the count query
            System.out.println("=== DeviceBindLogImplementation.countAll ===");
            System.out.println("createFromDate: " + createFromDate);
            System.out.println("createToDate: " + createToDate);
            System.out.println("status: " + status);
            System.out.println("customerId: " + customerId);

            Integer count = this.mwCustDeviceBindLogRepository.countAllBy(
                    createFromDate,
                    createToDate,
                    status,
                    customerId
            );

            System.out.println("Total count: " + count);
            return count;
        }
//        added by fatima 18/6/25   //

    }

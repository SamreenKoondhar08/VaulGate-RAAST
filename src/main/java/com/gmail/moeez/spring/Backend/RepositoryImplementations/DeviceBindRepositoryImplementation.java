
package com.gmail.moeez.spring.Backend.RepositoryImplementations;

        import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
        import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
        import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindMakerCheckerHistory;
        import com.gmail.moeez.spring.Backend.Models.CMS.CustomerSendSecurityQuestionsHistory;
        import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerSearchEntity;
        import com.gmail.moeez.spring.Backend.Models.MWCustConfig;
        import com.gmail.moeez.spring.Backend.Models.User.User;
        import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerRepository;
        import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerSendSecurityQuestionsHistoryRepository;
        import com.gmail.moeez.spring.Backend.Repositories.DeviceBindRepository;
        import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
        import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
        import com.gmail.moeez.spring.ui.util.GridSortFields;
        import org.springframework.beans.factory.annotation.Autowired;
        import org.springframework.data.domain.Pageable;
        import org.springframework.data.domain.Sort;
        import org.springframework.data.jpa.repository.Query;
        import org.springframework.data.repository.query.Param;
        import org.springframework.stereotype.Service;

        import java.time.LocalDateTime;
        import java.util.Date;
        import java.util.List;

@Service
public class DeviceBindRepositoryImplementation {
    @Autowired
    private CMSCustomerRepository cmsCustomerRepository;

    @Autowired
    private DeviceBindRepository deviceBindRepository;

    @Autowired
    private CMSCustomerSendSecurityQuestionsHistoryRepository cmsCustomerSendSecurityQuestionsHistoryRepository;



    public DeviceBindMakerCheckerHistory save(DeviceBindMakerCheckerHistory deviceBindMakerCheckerHistory) {
        if (deviceBindMakerCheckerHistory == null) {
            throw new IllegalArgumentException("deviceBindMakerCheckerHistory must not be null");
        }
        return this.deviceBindRepository.save(deviceBindMakerCheckerHistory);
    }

    public List<DeviceBindMakerCheckerHistory> findByNumberCheckerFilter(

            @Param("MobileNumber") String MobileNumber
    )
    {
        return this.deviceBindRepository.findByNumberCheckerFilter(

                MobileNumber

//                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );
    }
    public Integer countFindNumberCheckerFilter(

            @Param("MobileNumber") String MobileNumber

    ) {
        return this.deviceBindRepository.countFindNumberCheckerFilter(

                MobileNumber

        );

    }

    public DeviceBindMakerCheckerHistory findByNumberChecker(String mobilenumber){
        return this.deviceBindRepository.findByNumberChecker(mobilenumber);
    }

//    public int updateColumns(@Param("id") Long id) {
//        return this.deviceBindRepository.update(id);
//    }



//    public CMSCustomerImplementation() {
//    }

//    public CMSCustomerImplementation(CMSCustomerRepository cmsCustomerRepository) {
//        this.cmsCustomerRepository = cmsCustomerRepository;
//    }
//
//    public List<CMSCustomer> findAllCMSCustomer(){
//        return this.cmsCustomerRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
//    }

    ///////
//    public List<DeviceBindMakerCheckerHistory> findCustomerViaUserId(
//            @Param("offset") Integer offset,
//            @Param("limit")Integer limit,
//            @Param("userId") String userId
//    ){
//        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
//        return this.deviceBindRepository.findCustomerViaUserId(userId, pageable);
//    }
//
//    public Integer countAll(@Param("userId") String userId){
//        return this.deviceBindRepository.countAllBy(userId);
//    }



}

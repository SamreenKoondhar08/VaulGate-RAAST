
package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceDeleteMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.MWCustDeviceLog;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerRepository;
import com.gmail.moeez.spring.Backend.Repositories.DeviceDeleteRepository;
import com.gmail.moeez.spring.Backend.Repositories.MWCustDeviceLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceDeleteRepositoryImplementation {
    @Autowired
    private CMSCustomerRepository cmsCustomerRepository;

    @Autowired
    private DeviceDeleteRepository deviceDeleteRepository;

    @Autowired
    private MWCustDeviceLogRepository mwCustDeviceLogRepository;


    public DeviceDeleteMakerCheckerHistory save(DeviceDeleteMakerCheckerHistory deviceDeleteMakerCheckerHistory) {
        if (deviceDeleteMakerCheckerHistory == null) {
            throw new IllegalArgumentException("deviceDeleteMakerCheckerHistory must not be null");
        }
        return this.deviceDeleteRepository.save(deviceDeleteMakerCheckerHistory);
    }

    public List<DeviceDeleteMakerCheckerHistory> findByNumberCheckerFilter(

            @Param("MobileNumber") String MobileNumber
    )
    {
        return this.deviceDeleteRepository.findByNumberCheckerFilter(

                MobileNumber

//                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );
    }
    public Integer countFindNumberCheckerFilter(

            @Param("MobileNumber") String MobileNumber

    ) {
        return this.deviceDeleteRepository.countFindNumberCheckerFilter(

                MobileNumber

        );

    }

    public DeviceDeleteMakerCheckerHistory findByNumberChecker(String customer_id){

        return this.deviceDeleteRepository.findByNumberChecker(customer_id);
    }




    public DeviceDeleteMakerCheckerHistory findByDeviceId(String customer_id, MWCustDeviceLog device_id)
    {
        System.out.println("in imp " + customer_id + " "+device_id.getId());
        return this.deviceDeleteRepository.findByDeviceId(customer_id,device_id);
    }

    public MWCustDeviceLog findByDevice(Long id){
        System.out.println("in findByDevice imp " + id );
        return this.mwCustDeviceLogRepository.findByDevice(id);
    }



//    public int updateColumns(@Param("id") Long id) {
//        return this.deviceDeleteRepository.update(id);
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
//    public List<DeviceDeleteMakerCheckerHistory> findCustomerViaUserId(
//            @Param("offset") Integer offset,
//            @Param("limit")Integer limit,
//            @Param("userId") String userId
//    ){
//        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
//        return this.deviceDeleteRepository.findCustomerViaUserId(userId, pageable);
//    }
//
//    public Integer countAll(@Param("userId") String userId){
//        return this.deviceDeleteRepository.countAllBy(userId);
//    }



}

package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Models.DeviceBind.GlobalDeviceBindMakerCheckerHistory;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerRepository;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerSendSecurityQuestionsHistoryRepository;
import com.gmail.moeez.spring.Backend.Repositories.DeviceBindRepository;
import com.gmail.moeez.spring.Backend.Repositories.GlobalDeviceBindMakerCheckerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GlobalDeviceBindRepositoryImplementation {

    @Autowired
    private CMSCustomerRepository cmsCustomerRepository;

    @Autowired
    private GlobalDeviceBindMakerCheckerRepository globalDeviceBindMakerCheckerRepository;

    @Autowired
    private DeviceBindRepository deviceBindRepository;

    @Autowired
    private CMSCustomerSendSecurityQuestionsHistoryRepository cmsCustomerSendSecurityQuestionsHistoryRepository;



    public GlobalDeviceBindMakerCheckerHistory save(GlobalDeviceBindMakerCheckerHistory globalDeviceBindMakerCheckerHistory) {
        if (globalDeviceBindMakerCheckerHistory == null) {
            throw new IllegalArgumentException("deviceBindMakerCheckerHistory must not be null");
        }
        return this.globalDeviceBindMakerCheckerRepository.save(globalDeviceBindMakerCheckerHistory);
    }

    public List<GlobalDeviceBindMakerCheckerHistory> findGlobalDeviceBindMCH(@Param("name") String name){
        return this.globalDeviceBindMakerCheckerRepository.findGlobalDeviceBindMCH(name);
    }

    public Integer countGlobalDeviceBindMCH(@Param("name") String name){
        return this.globalDeviceBindMakerCheckerRepository.countGlobalDeviceBindMCH(name);
    }

    public GlobalDeviceBindMakerCheckerHistory findGlobalDeviceBindPendingChecker(){
        return this.globalDeviceBindMakerCheckerRepository.findGlobalDeviceBindPendingChecker();
    }
}

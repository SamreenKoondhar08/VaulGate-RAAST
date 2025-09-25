package com.gmail.moeez.spring.Backend.RepositoryImplementations;

import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindGlobalAuditLogging;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogsAuditLogging;
import com.gmail.moeez.spring.Backend.Repositories.DeviceBindGlobalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

@Service
public class DeviceBindGlobalAuditLoggingImplementation {

    @Autowired
    private DeviceBindGlobalRepository deviceBindGlobalRepository;

    public DeviceBindGlobalAuditLogging save(@Param("deviceBindGlobalAuditLogging") DeviceBindGlobalAuditLogging deviceBindGlobalAuditLogging) {
        return this.deviceBindGlobalRepository.save(deviceBindGlobalAuditLogging);
    }
}

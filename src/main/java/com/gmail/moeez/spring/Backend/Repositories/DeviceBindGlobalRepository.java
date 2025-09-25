package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.DeviceBind.DeviceBindGlobalAuditLogging;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogs;
import com.gmail.moeez.spring.Backend.Models.SMS.SMSOTPLogsAuditLogging;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;


@Transactional
@Repository
public interface DeviceBindGlobalRepository extends JpaRepository<DeviceBindGlobalAuditLogging, Long>{
}

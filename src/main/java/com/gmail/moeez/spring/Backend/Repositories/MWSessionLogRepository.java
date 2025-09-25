package com.gmail.moeez.spring.Backend.Repositories;

//        import com.gmail.moeez.spring.Backend.Models.CMS.DeviceBindMakerCheckerHistory;

import com.gmail.moeez.spring.Backend.Models.MWSessionConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Transactional
@Repository
public interface MWSessionLogRepository extends JpaRepository<MWSessionConfig, Long> {



    @Query("select entity from MWSessionConfig entity where entity.id = 1 ")
//    List<MWSessionConfig> findByCustomerId();
    Optional<MWSessionConfig> findByCustomerId();

}

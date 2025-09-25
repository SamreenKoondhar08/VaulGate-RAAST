package com.gmail.moeez.spring.Backend.Repositories;

//        import com.gmail.moeez.spring.Backend.Models.CMS.DeviceBindMakerCheckerHistory;

import com.gmail.moeez.spring.Backend.Models.MWCustDeviceBindConfig;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Transactional
@Repository
public interface MWCustDeviceBindConfigRepository extends JpaRepository<MWCustDeviceBindConfig, Long> {



    @Query("select entity from MWCustDeviceBindConfig entity where entity.id = 1 ")
//    List<MWSessionConfig> findByCustomerId();
    Optional<MWCustDeviceBindConfig> findByFirstId();
    /////// added by Fatima on 20/6/25 //////////

    @Query("select entity from MWCustDeviceBindConfig entity " +
            "where (:customerType is null or entity.customerType = :customerType) "
    )
    List<MWCustDeviceBindConfig> findAllCustDeviceBindConfig(
            @Param("customerType") String customerType,
            Pageable pageable
    );

    @Query("select count(entity) from MWCustDeviceBindConfig entity " +
            "where (:customerType is null or entity.customerType = :customerType) "
    )
    Integer countAllBy(
            @Param("customerType") String customerType
    );

    /////// added by Fatima on 20/6/25 //////////

}

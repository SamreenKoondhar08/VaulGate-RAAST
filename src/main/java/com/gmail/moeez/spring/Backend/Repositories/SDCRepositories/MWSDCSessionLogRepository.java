package com.gmail.moeez.spring.Backend.Repositories.SDCRepositories;

import com.gmail.moeez.spring.Backend.Models.SDC.MWSDCSessionLog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Transactional
@Repository
public interface MWSDCSessionLogRepository extends JpaRepository<MWSDCSessionLog, Long> {

    @Query("select entity from MWSDCSessionLog entity " +
            "WHERE" +
            " (:username is null or entity.mwsdc.username like (:username))" +
            " and (:businessname is null or entity.mwsdc.businessname like (:businessname))" +
            "and (:MobileNumber is null or entity.mwsdc.mobilenumber = :MobileNumber)" +
            "and (:sdcid is null or entity.mwsdc.sdcid = :sdcid)" +
            "and (:sdccode is null or entity.mwsdc.sdccode = :sdccode)" +
            "and (:token is null or entity.token = :token)" +
            "and entity.isExpired = false "  +
            "order by entity.id desc"
    )
    List<MWSDCSessionLog> findByFilterCriteria(@Param("username") String username,
                                               @Param("businessname") String businessname,
                                               @Param("MobileNumber") String MobileNumber,
                                               @Param("sdcid") String sdcid,
                                               @Param("sdccode") String sdccode,
                                               @Param("token") String token,
                                               Pageable pageable
    );

    @Query("select count(entity) from MWSDCSessionLog entity " +
            "WHERE" +
            " (:username is null or entity.mwsdc.username like (:username))" +
            " and (:businessname is null or entity.mwsdc.businessname like (:businessname))" +
            "and (:MobileNumber is null or entity.mwsdc.mobilenumber = :MobileNumber)" +
            "and (:sdcid is null or entity.mwsdc.sdcid = :sdcid)" +
            "and (:sdccode is null or entity.mwsdc.sdccode = :sdccode)" +
            " and (:token is null or entity.token = :token)" +
            "and entity.isExpired = false "  +
            " order by entity.id desc"
    )
    Integer countByFilterCriteria(@Param("username") String username,
                                  @Param("businessname") String businessname,
                                  @Param("MobileNumber") String MobileNumber,
                                  @Param("sdcid") String sdcid,
                                  @Param("sdccode") String sdccode,
                                  @Param("token") String token

    );
}

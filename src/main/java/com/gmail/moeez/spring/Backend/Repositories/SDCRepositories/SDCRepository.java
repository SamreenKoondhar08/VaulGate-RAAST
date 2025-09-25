package com.gmail.moeez.spring.Backend.Repositories.SDCRepositories;

import com.gmail.moeez.spring.Backend.Models.SDC.MWSDC;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Transactional
@Repository
public interface SDCRepository extends JpaRepository<MWSDC, Long> {

    @Query("select entity from MWSDC entity " +
            "WHERE" +
            " (:username is null or entity.username like (:username))" +
            " and (:businessname is null or entity.businessname like (:businessname))" +
            " and (:emailaddress is null or entity.emailaddress like (:emailaddress))" +
            "and (:MobileNumber is null or entity.mobilenumber = :MobileNumber)" +
            "and (:sdcid is null or entity.sdcid = :sdcid)" +
            "and (:sdccode is null or entity.sdccode = :sdccode)" +
            " order by entity.id desc"
    )
    List<MWSDC> findByFilterCriteria(@Param("username") String username,
                                     @Param("businessname") String businessname,
                                     @Param("emailaddress") String emailaddress,
                                     @Param("MobileNumber") String MobileNumber,
                                     @Param("sdcid") String sdcid,
                                     @Param("sdccode") String sdccode,
                                     Pageable pageable
    );

    @Query("select count(entity) from MWSDC entity " +
            "WHERE" +
            " (:username is null or entity.username like (:username))" +
            " and (:businessname is null or entity.businessname like (:businessname))" +
            " and (:emailaddress is null or entity.emailaddress like (:emailaddress))" +
            "and (:MobileNumber is null or entity.mobilenumber = :MobileNumber)" +
            "and (:sdcid is null or entity.sdcid = :sdcid)" +
            "and (:sdccode is null or entity.sdccode = :sdccode)"
    )
    Integer countByFilterCriteria(@Param("username") String username,
                                  @Param("businessname") String businessname,
                                  @Param("emailaddress") String emailaddress,
                                  @Param("MobileNumber") String MobileNumber,
                                  @Param("sdcid") String sdcid,
                                  @Param("sdccode") String sdccode
    );

}

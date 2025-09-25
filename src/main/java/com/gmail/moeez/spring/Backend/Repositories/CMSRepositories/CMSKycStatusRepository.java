package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSKycStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CMSKycStatusRepository extends JpaRepository<CMSKycStatus, Long> {

    @Query("select entity from CMSKycStatus entity WHERE entity.KycStatus = :kycstatus" )
    CMSKycStatus findKycStatusByKey(@Param("kycstatus")String kycstatus);

    @Query("select entity from CMSKycStatus entity WHERE entity.description = :description" )
    CMSKycStatus findKycStatusByDescription(@Param("description")String description);


    @Query("select entity from CMSKycStatus entity " +
            " where (:kycstatus is null or lower(entity.description) like lower(concat('%', :kycstatus, '%'))" +
            ")" +
            "order by entity.id desc "
    )
    List<CMSKycStatus> findAllKycStatusByFilter(@Param("kycstatus") String kycstatus, Pageable pageable);

    @Query("select count(entity) from CMSKycStatus entity " +
            " where (:kycstatus is null or lower(entity.description) like lower(concat('%', :kycstatus, '%'))" +
            ")" +
            "order by entity.id desc "
    )
    Integer countAllKycStatusByFilter(@Param("kycstatus") String kycstatus);
}

package com.gmail.moeez.spring.Backend.Repositories.MRMSettlementRepository;

import com.gmail.moeez.spring.Backend.Models.Merchants.MRMSettlementBank;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Created by Dawood on 3/6/2020.
 */
    @Transactional
    @Repository
    public interface MRMSettlementBankRepository extends JpaRepository<MRMSettlementBank, Long> {
        List<MRMSettlementBank> findAll();

        @Query("select settlementbank from MRMSettlementBank settlementbank " +
                " where (:bankname is null or lower(settlementbank.bankName) like lower(concat('%', :bankname, '%'))" +
                ")"
        )
        List<MRMSettlementBank> findAllMRMSettlementBank(@Param("bankname") String bankname, Pageable pageable);

    @Query("select count(settlementbank) from MRMSettlementBank settlementbank " +
            " where (:bankname is null or lower(settlementbank.bankName) like lower(concat('%', :bankname, '%'))" +
            ")"
    )
        Integer countAllBy(@Param("bankname") String bankname);
}

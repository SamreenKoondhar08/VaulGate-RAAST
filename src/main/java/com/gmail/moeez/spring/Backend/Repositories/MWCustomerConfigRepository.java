package com.gmail.moeez.spring.Backend.Repositories;

import com.gmail.moeez.spring.Backend.Models.MWCustConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;

@Transactional
@Repository
public interface MWCustomerConfigRepository extends JpaRepository<MWCustConfig, Long> {

    MWCustConfig findByCategoryAndCustomertype(String category, String customertype);

}

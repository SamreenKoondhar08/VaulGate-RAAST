package com.gmail.moeez.spring.Backend.Repositories.BillerRepository;

import com.gmail.moeez.spring.Backend.Models.Biller.BillerPackages;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 3/19/2020.
 */
@Transactional
@Repository
public interface BillerPackageRepository extends JpaRepository<BillerPackages, Long> {

        List<BillerPackages> findAll();

        @Query("select entity from BillerPackages entity " +
                "where ((:packageName is null or entity.packageName like concat('%', :packageName, '%'))" +
                "and (:billerID is null or entity.biller.billerID = :billerID) " +
                "and (:currency is null or entity.currency = :currency) " +
                ")"
        )
        List<BillerPackages> findAllBillerPackages(
                @Param("packageName")String packageName,
                @Param("billerID")String billerID,
                @Param("currency")String currency,
                Pageable pageable);

        @Query("select count(entity) from BillerPackages entity " +
                "where ((:packageName is null or entity.packageName like concat('%', :packageName, '%'))" +
                "and (:billerID is null or entity.biller.billerID = :billerID )" +
                "and (:currency is null or entity.currency = :currency) " +
                ")"
        )
        Integer countAllBillerPackages(@Param("packageName")String packageName,
                                             @Param("billerID")String billerID,
                                             @Param("currency")String currency);
}


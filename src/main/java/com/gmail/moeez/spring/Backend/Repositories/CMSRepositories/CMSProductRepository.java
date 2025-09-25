package com.gmail.moeez.spring.Backend.Repositories.CMSRepositories;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Repository
public interface CMSProductRepository extends JpaRepository<CMSProduct, Long> {

    @Query("select cmsProduct from CMSProduct cmsProduct " +
            "where cmsProduct.ID=:ID ")
    List<CMSProduct> findByID(@Param("ID") Long ID);


    @Query("select cmsProduct from CMSProduct cmsProduct " +
            "where cmsProduct.ID= 991 ")
    CMSProduct findPremiumUSDProduct();

    @Query("select cmsProduct from CMSProduct cmsProduct " +
            "where cmsProduct.ID= 992 ")
    CMSProduct findPremiumCDFProduct();


    List<CMSProduct> findAll();

    @Query("select cmsProduct from CMSProduct cmsProduct " +
            " where (:productIdOrProductName is null or lower(cmsProduct.PRODUCT_NAME) like lower(concat('%', :productIdOrProductName, '%'))" +
//            "or cmsProduct.PRODUCT_ID = :productIdOrProductName " +
            ")"
    )
    List<CMSProduct> findAllCMSProduct(@Param("productIdOrProductName") String productIdOrProductName, Pageable pageable);

    @Query("select count(cmsProduct) from CMSProduct cmsProduct " +
            " where (:productIdOrProductName is null or lower(cmsProduct.PRODUCT_NAME) like lower(concat('%', :productIdOrProductName, '%'))" +
//            "or cmsProduct.PRODUCT_ID = :productIdOrProductName " +
            ")"
    )
    Integer countAllBy(@Param("productIdOrProductName") String productIdOrProductName);

}

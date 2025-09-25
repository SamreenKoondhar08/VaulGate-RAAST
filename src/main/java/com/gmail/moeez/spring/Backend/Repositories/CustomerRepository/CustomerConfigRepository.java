package com.gmail.moeez.spring.Backend.Repositories.CustomerRepository;

import com.gmail.moeez.spring.Backend.Models.Customer.CustomerConfig;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;
/**
 * Created by Fatima on 17/6/25.
 */
@Transactional
@Repository
public interface CustomerConfigRepository extends JpaRepository<CustomerConfig, Long> {
    List<CustomerConfig> findAll();

    @Query("select entity from CustomerConfig entity " +
            " where (:customerType is null or lower(entity.customerType) like concat('%', lower(:customerType), '%'))" +
            " and (:category is null or lower(entity.category) like concat('%',lower(:category),'%'))" +
            " and (:mobileNumber is null or lower(entity.mobileNumber) like concat('%',lower(:mobileNumber),'%'))" +
            " order by entity.id desc"
    )
    List<CustomerConfig> findAllCustomerConfig(@Param("customerType")String customerType,
                                               @Param("mobileNumber")String mobileNumber,
                                               @Param("category")String category,
                                               Pageable pageable);

    @Query("select count(entity) from CustomerConfig entity " +
            " where (:customerType is null or lower(entity.customerType) like concat('%', lower(:customerType), '%'))" +
            " and (:mobileNumber is null or lower(entity.mobileNumber) like concat('%',lower(:mobileNumber),'%'))" +
            " and (:category is null or lower(entity.category) like concat('%',lower(:category),'%'))"
    )
    Integer countAllBy(@Param("customerType")String customerType,
                       @Param("mobileNumber")String mobileNumber,
                       @Param("category")String category);
}

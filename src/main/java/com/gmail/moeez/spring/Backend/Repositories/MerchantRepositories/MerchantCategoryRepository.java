package com.gmail.moeez.spring.Backend.Repositories.MerchantRepositories;

import com.gmail.moeez.spring.Backend.Models.Merchants.MerchantCategory;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 3/9/2020.
 */

    @Transactional
    @Repository
    public interface MerchantCategoryRepository extends JpaRepository<MerchantCategory, Long> {

        List<MerchantCategory> findAll();

        @Query("select category from MerchantCategory category " +
                "where ((:name is null or category.name = :name)" +
                ")"
        )
        List<MerchantCategory> findAllMerchantCategories(
                @Param("name")String name,
                Pageable pageable);

    @Query("select count(category) from MerchantCategory category " +
            "where ((:name is null or category.name = :name)" +
            ")"
    )
        Integer countAll( @Param("name")String name);
}

package com.gmail.moeez.spring.Backend.Repositories.MessageRoutingRepository;

import com.gmail.moeez.spring.Backend.Models.MessageRouting.MessageRoutingUI;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Created by Dawood on 3/4/2020.
 */
@Transactional
@Repository
    public interface MessageRoutingRepository extends JpaRepository<MessageRoutingUI, Long> {

        List<MessageRoutingUI> findAll();

        @Query("select msgroutes from MessageRoutingUI msgroutes " +
                "where ((:bin is null or msgroutes.BIN = :bin)" +
                "and (:mti is null or msgroutes.msgType = :mti)" +
                ")"
        )
        List<MessageRoutingUI> findAllMessageRoutes(
                @Param("bin")String bin,
                @Param("mti")String mti,
                Pageable pageable);
        @Query("select count(msgroutes) from MessageRoutingUI msgroutes " +
                "where ((:bin is null or msgroutes.BIN = :bin)" +
                "and (:mti is null or msgroutes.msgType = :mti)" +
                ")"
        )
        Integer countAllMessageRoutes( @Param("bin")String bin, @Param("mti")String mti);
}

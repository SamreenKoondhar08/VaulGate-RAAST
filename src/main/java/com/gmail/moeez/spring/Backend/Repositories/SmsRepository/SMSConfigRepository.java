package com.gmail.moeez.spring.Backend.Repositories.SmsRepository;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;
/**
 * Created by Dawood on 4/2/2020.
 */
@Transactional
@Repository
public interface SMSConfigRepository extends JpaRepository<SMSConfig, Long> {
    List<SMSConfig> findAll();

    @Query("select entity from SMSConfig entity " +
            " where (:customerType is null or lower(entity.customerType) like lower(:customerType))" +
            "and (:englishMessage is null or lower(entity.engMessage) like concat('%',lower(:englishMessage),'%'))" +
            "and (:frenchMessage is null or lower(entity.fraMessage) like concat('%',lower(:frenchMessage),'%'))"+
            "and (:destinationEnglishMessage is null or lower(entity.destEngMesage) like concat('%',lower(:destinationEnglishMessage),'%'))" +
            "and (:destinationFrenchMessage is null or lower(entity.destFraMessage) like concat('%',lower(:destinationFrenchMessage),'%'))" +
            "and (:category is null or lower(entity.category) like concat('%',lower(:category),'%'))"
            + "order by entity.id desc"
    )
    List<SMSConfig> findAllSmsConfig(@Param("customerType")String customerType,
                                     @Param("englishMessage")String englishMessage,
                                     @Param("frenchMessage")String frenchMessage,
                                     @Param("destinationEnglishMessage")String destinationEnglishMessage,
                                     @Param("destinationFrenchMessage")String destinationFrenchMessage,
                                     @Param("category")String category,
                                     Pageable pageable);

    @Query("select count(entity) from SMSConfig entity " +
            " where (:customerType is null or lower(entity.customerType) like lower(:customerType))"+
            "and (:englishMessage is null or lower(entity.engMessage) like concat('%',lower(:englishMessage),'%'))" +
            "and (:frenchMessage is null or lower(entity.fraMessage) like concat('%',lower(:frenchMessage),'%'))"+
            "and (:destinationEnglishMessage is null or lower(entity.destEngMesage) like concat('%',lower(:destinationEnglishMessage),'%'))" +
            "and (:destinationFrenchMessage is null or lower(entity.destFraMessage) like concat('%',lower(:destinationFrenchMessage),'%'))" +
            "and (:category is null or lower(entity.category) like concat('%',lower(:category),'%'))"
            + "order by entity.id desc"
    )
    Integer countAllBy(  @Param("customerType")String customerType,
                         @Param("englishMessage")String englishMessage,
                         @Param("frenchMessage")String frenchMessage,
                         @Param("destinationEnglishMessage")String destinationEnglishMessage,
                         @Param("destinationFrenchMessage")String destinationFrenchMessage,
                         @Param("category")String category);
}

package com.gmail.moeez.spring.Backend.RepositoryImplementations.Sms;

import com.gmail.moeez.spring.Backend.Models.SMS.SMSConfig;
import com.gmail.moeez.spring.Backend.Repositories.SmsRepository.SMSConfigRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 4/2/2020.
 */
@Service
public class SmsConfigImplementation {

    @Autowired
    private SMSConfigRepository smsConfigRepository;

    public SmsConfigImplementation(SMSConfigRepository smsConfigRepository) {
        this.smsConfigRepository = smsConfigRepository;
    }

    public List<SMSConfig> findAllSmsConfig(){
        return this.smsConfigRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    public List<SMSConfig> findAllSmsConfig(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("customerType")String customerType,
            @Param("englishMessage")String englishMessage,
            @Param("frenchMessage")String frenchMessage,
            @Param("destinationEnglishMessage")String destinationEnglishMessage,
            @Param("destinationFrenchMessage")String destinationFrenchMessage,
            @Param("category")String category
    ){

        return this.smsConfigRepository.findAllSmsConfig(customerType,englishMessage,frenchMessage,destinationEnglishMessage,destinationFrenchMessage,category,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAll(@Param("customerType")String customerType,
                            @Param("englishMessage")String englishMessage,
                            @Param("frenchMessage")String frenchMessage,
                            @Param("destinationEnglishMessage")String destinationEnglishMessage,
                            @Param("destinationFrenchMessage")String destinationFrenchMessage,
                            @Param("category")String category){
        return this.smsConfigRepository.countAllBy(customerType,englishMessage,frenchMessage,destinationEnglishMessage,destinationFrenchMessage,category);
    }

    public SMSConfig save(SMSConfig smsConfig){
        return this.smsConfigRepository.save(smsConfig);
    }
}

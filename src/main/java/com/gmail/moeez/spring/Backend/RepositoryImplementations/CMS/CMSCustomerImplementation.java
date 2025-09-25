package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSCustomerRepository;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Service
public class CMSCustomerImplementation {
    @Autowired
    private CMSCustomerRepository cmsCustomerRepository;

    public CMSCustomerImplementation() {
    }

    public CMSCustomerImplementation(CMSCustomerRepository cmsCustomerRepository) {
        this.cmsCustomerRepository = cmsCustomerRepository;
    }


    public List<CMSCustomer> findAllCMSCustomer(){
        return this.cmsCustomerRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<CMSCustomer> findAllCMSCustomer(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("customerIdOrFirstName") String customerIdOrFirstName
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.cmsCustomerRepository.findAllCMSCustomer(customerIdOrFirstName, pageable);
    }

    public Integer countAll(@Param("customerIdOrFirstName") String customerIdOrFirstName){
        return this.cmsCustomerRepository.countAllBy(customerIdOrFirstName);
    }



    /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    Dashboard graphs

//    public Integer countAllRegistrationsByCreateDateAndRegistrationType(
//            @Param("createDateStart") Date createDateStart,
//            @Param("createDateEnd") Date createDateEnd,
//            @Param("registrationType") String registrationType
//    ){
//        return this.cmsCustomerRepository.countAllByCreateDateBetweenAndCustomerTypeAndRegistrationType(
//                createDateStart,
//                createDateEnd,
//                "CUSTOMER",
//                registrationType
//        );
//    }
//
//    public Integer countAllByCreateDate(
//            @Param("createDateStart") Date createDateStart,
//            @Param("createDateEnd") Date createDateEnd){
//        return this.cmsCustomerRepository.countAllByCreateDateBetweenAndCustomerType(
//                createDateStart,
//                createDateEnd,
//                "CUSTOMER"
//        );
//    }


    public Integer countAllRegistrationsByCreateDateAndRegistrationType(
            @Param("fromDate") LocalDateTime fromDate,
            @Param("toDate") LocalDateTime toDate,
            @Param("registrationType") String registrationType
    ){
        return this.cmsCustomerRepository.countAllRegistrationsByCreateDateAndRegistrationType(
                fromDate,
                toDate,
                registrationType
        );
    }

    public Integer countAllByCreateDate(
            @Param("fromDate") LocalDateTime fromDate,
            @Param("toDate") LocalDateTime toDate){
        return this.cmsCustomerRepository.countAllByCreateDate(
                fromDate,
                toDate
        );
    }
}

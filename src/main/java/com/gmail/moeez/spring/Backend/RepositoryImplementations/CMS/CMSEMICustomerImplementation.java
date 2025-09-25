package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSEMICustomer;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSEMICustomerRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CMSEMICustomerImplementation {
    @Autowired
    private CMSEMICustomerRepository cmsemiCustomerRepository;

    public CMSEMICustomerImplementation() {
    }

    public CMSEMICustomerImplementation(CMSEMICustomerRepository cmsemiCustomerRepository) {
        this.cmsemiCustomerRepository = cmsemiCustomerRepository;
    }

    public List<CMSEMICustomer> findCMSEMICustomerByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("customerId") String customerId,
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("cnic") String cnic,
            @Param("passport") String passport,
            @Param("drivingLicense") String drivingLicense,
            @Param("EmailId") String EmailId,
            @Param("mobileNumber") String mobileNumber
    ){
//        Pageable pageable = new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)));
        return this.cmsemiCustomerRepository.findByFilterCriteria(
                customerId,
                firstName,
                lastName,
                cnic,
                passport,
                drivingLicense,
                EmailId,
                mobileNumber,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFindCMSEMICustomerByFilterCriteria(
            @Param("customerId") String customerId,
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("cnic") String cnic,
            @Param("passport") String passport,
            @Param("drivingLicense") String drivingLicense,
            @Param("EmailId") String EmailId,
            @Param("mobileNumber") String mobileNumber
            ){
//        Pageable pageable = new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)));
        return this.cmsemiCustomerRepository.countFindByFilterCriteria(
                customerId,
                firstName,
                lastName,
                cnic,
                passport,
                drivingLicense,
                EmailId,
                mobileNumber
        );

    }



    public List<CMSEMICustomer> findAllCMSEMICustomer(){
        return this.cmsemiCustomerRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<CMSEMICustomer> findAllCMSEMICustomer(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("emiCustomerIdOrFirstName") String emiCustomerIdOrFirstName
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.cmsemiCustomerRepository.findAllCMSEMICustomer(emiCustomerIdOrFirstName, pageable);
    }

    public Integer countAll(@Param("emiCustomerIdOrFirstName") String emiCustomerIdOrFirstName){
        return this.cmsemiCustomerRepository.countAllBy(emiCustomerIdOrFirstName);
    }


}

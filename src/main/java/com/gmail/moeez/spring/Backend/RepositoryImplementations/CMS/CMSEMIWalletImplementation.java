package com.gmail.moeez.spring.Backend.RepositoryImplementations.CMS;

import com.gmail.moeez.spring.Backend.Models.CMS.CMSCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSEMICustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSEMIWallet;
import com.gmail.moeez.spring.Backend.Models.CMS.CMSProduct;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.CMSEMIWalletRepository;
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
public class CMSEMIWalletImplementation {
    @Autowired
    private CMSEMIWalletRepository cmsemiWalletRepository;

    public CMSEMIWalletImplementation() {
    }

    public CMSEMIWalletImplementation(CMSEMIWalletRepository cmsemiWalletRepository) {
        this.cmsemiWalletRepository = cmsemiWalletRepository;
    }

    public List<CMSEMIWallet> findCMSEMIWalletByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("cmsemiCustomer") CMSEMICustomer cmsemiCustomer,
            @Param("cmsProduct") CMSProduct cmsProduct,
            @Param("accountTitle") String accountTitle,
            @Param("accountNumber") String accountNumber,
            @Param("cnic") String cnic
    ){
//        Pageable pageable = new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)));
        return this.cmsemiWalletRepository.findByFilterCriteria(
                cmsemiCustomer,
                cmsProduct,
                accountTitle,
                accountNumber,
                cnic,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFindCMSEMIWalletByFilterCriteria(
            @Param("cmsemiCustomer") CMSEMICustomer cmsemiCustomer,
            @Param("cmsProduct") CMSProduct cmsProduct,
            @Param("accountTitle") String accountTitle,
            @Param("accountNumber") String accountNumber,
            @Param("cnic") String cnic
    ){
        return this.cmsemiWalletRepository.countFindByFilterCriteria(
                cmsemiCustomer,
                cmsProduct,
                accountTitle,
                accountNumber,
                cnic
        );

    }

    public CMSEMIWallet save(CMSEMIWallet cmsemiWallet){
        return this.cmsemiWalletRepository.save(cmsemiWallet);
    }

    public Integer countDistinctByAccountNumber(@Param("accountNumber")String accountNumber){
        return this.cmsemiWalletRepository.countDistinctByAccountNumber(accountNumber);
    }


    //For Dropdown Purposes
    public List<CMSEMIWallet> findAllCMSEMIWallet(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("accountNumberOrAccountTitle")String accountNumberOrAccountTitle
    ){
        return this.cmsemiWalletRepository.findAllCMSEMIWallet(accountNumberOrAccountTitle, new OffsetBasedPageRequest(offset, limit));
    }

    public Integer countAll(@Param("accountNumberOrAccountTitle")String accountNumberOrAccountTitle){
        return this.cmsemiWalletRepository.countAllBy(accountNumberOrAccountTitle);
    }

}

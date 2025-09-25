package com.gmail.moeez.spring.Backend.RepositoryImplementations.KycPortal;

import com.gmail.moeez.spring.Backend.Models.CMS.*;
import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Repositories.CMSRepositories.*;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.KycPortal.Criteria.CMSCustomerKYCCriteria;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class CMSCustomerKYCImplementation {
    @Autowired
    private CMSCustomerRepository cmsCustomerRepository;

    @Autowired
    private CMSCustomerUpdateLoggingRepository cmsCustomerUpdateLoggingRepository;

    @Autowired
    private CMSAccountRepository cmsAccountRepository;

    @Autowired
    private CMSProductRepository cmsProductRepository;

    @Autowired
    private CMSCustomerKYCGeneratedMessageRepository cmsCustomerKYCGeneratedMessageRepository;

    @Autowired
    private CMSCustomerNotificationConfigurationRepository cmsCustomerNotificationConfigurationRepository;

//    @PersistenceContext
//    EntityManager entityManager;

//    @PersistenceUnit
//    EntityManagerFactory entityManagerFactory;

    public CMSCustomerKYCImplementation() {
    }

    public CMSCustomerKYCImplementation(CMSCustomerRepository cmsCustomerRepository, CMSCustomerUpdateLoggingRepository cmsCustomerUpdateLoggingRepository, CMSAccountRepository cmsAccountRepository, CMSProductRepository cmsProductRepository) {
        this.cmsCustomerRepository = cmsCustomerRepository;
        this.cmsCustomerUpdateLoggingRepository = cmsCustomerUpdateLoggingRepository;
        this.cmsAccountRepository = cmsAccountRepository;
        this.cmsProductRepository = cmsProductRepository;
    }

    public CMSCustomerKYCImplementation(CMSProductRepository cmsProductRepository) {
        this.cmsProductRepository = cmsProductRepository;
    }

    public CMSCustomerKYCImplementation(CMSAccountRepository cmsAccountRepository) {
        this.cmsAccountRepository = cmsAccountRepository;
    }

    public CMSCustomerKYCImplementation(CMSCustomerUpdateLoggingRepository cmsCustomerUpdateLoggingRepository) {
        this.cmsCustomerUpdateLoggingRepository = cmsCustomerUpdateLoggingRepository;
    }

    public CMSCustomerKYCImplementation(CMSCustomerRepository cmsCustomerRepository) {
        this.cmsCustomerRepository = cmsCustomerRepository;
    }



    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


    public List<CMSCustomer> findCMSCustomerByFirstnameLike(String chars){
        return this.cmsCustomerRepository.findByFirstnameLike(chars);
    };

    public CMSCustomer findCMSCustomerByCustomerId(@Param("CustomerId") String CustomerId){
        return this.cmsCustomerRepository.findCUSTOMERByCustomerId(CustomerId);
    };

    public List<CMSCustomer> findAllCMSCustomer(){
        return this.cmsCustomerRepository.findAllCUSTOMER();
    };


    public List<CMSCustomer> findCMSCustomerByCriteria(CMSCustomerKYCCriteria cmsCustomerKYCCriteria
    ){
        System.out.println("Live KYC Monitoring");
        //PAGINATE LATER
//        Sort sorted = Sort.by(Sort.Direction.DESC,"id");
        return this.cmsCustomerRepository.findByCriteria(
                cmsCustomerKYCCriteria.getFirstName(),
                cmsCustomerKYCCriteria.getLastName(),
                cmsCustomerKYCCriteria.getIdentificationType(),
                cmsCustomerKYCCriteria.getCnic(),
                cmsCustomerKYCCriteria.getEmailId() ,
                cmsCustomerKYCCriteria.getMobileNumber()
//                , sorted
        );
    };

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//    Sorted KYC MONITORING QUERIES
    public List<CMSCustomer> findCMSCustomerByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("firstName") String firstName,
            @Param("lastname") String lastname,
            @Param("identificationEnumKey") String identificationEnumKey,
            @Param("cnic") String cnic,
            @Param("EmailId") String EmailId,
            @Param("MobileNumber") String MobileNumber
    ){
        System.out.println("Filter KYC Monitoring");

        return this.cmsCustomerRepository.findByFilterCriteria(
                firstName,
                lastname,
                identificationEnumKey,
                cnic,
                EmailId,
                MobileNumber,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFindCMSCustomerByFilterCriteria(
            @Param("firstName") String firstName,
            @Param("lastname") String lastname,
            @Param("identificationEnumKey") String identificationEnumKey,
            @Param("cnic") String cnic,
            @Param("EmailId") String EmailId,
            @Param("MobileNumber") String MobileNumber
    ){
        return this.cmsCustomerRepository.countFindByFilterCriteria(
                firstName,
                lastname,
                identificationEnumKey,
                cnic,
                EmailId,
                MobileNumber
        );

    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////




    @Transactional
    public CMSCustomer saveCMSCustomer(@Param("Customer") CMSCustomer cmsCustomer){
        return this.cmsCustomerRepository.save(cmsCustomer);
    };


    ///////////////////////////////////////////////////////////////////////////////////////////////
    //CMSCustomerUpdateLoggingRepository
    public CMSCustomerUpdateLogging findCMSCustomerUpdateLoggingByCustomer(@Param("cmsCustomer") CMSCustomer cmsCustomer){
        return this.cmsCustomerUpdateLoggingRepository.findByCustomer(cmsCustomer);
    };

    public List<CMSCustomerUpdateLogging> findCMSCustomerUpdateLoggingListByCustomer(@Param("cmsCustomer") CMSCustomer cmsCustomer){
        return this.cmsCustomerUpdateLoggingRepository.findListByCustomer(cmsCustomer);
    };

    public CMSCustomerUpdateLogging findLatestCMSCustomerUpdateLoggingByCustomer(@Param("cmsCustomer") CMSCustomer cmsCustomer){
        return this.cmsCustomerUpdateLoggingRepository.findLatestByCustomer(cmsCustomer);
    };


    public List<CMSCustomerUpdateLogging> findAllCMSCustomerUpdateLogging(){
        return this.cmsCustomerUpdateLoggingRepository.findAll();
    };


    @Transactional
    public CMSCustomerUpdateLogging saveCMSCustomerUpdateLogging(@Param("cmsCustomerUpdateLogging") CMSCustomerUpdateLogging cmsCustomerUpdateLogging){
        return this.cmsCustomerUpdateLoggingRepository.save(cmsCustomerUpdateLogging);
    }

    @Transactional
    public CMSCustomerUpdateLogging insertCMSCustomerUpdateLogging(@Param("cmsCustomerUpdateLogging") CMSCustomerUpdateLogging cmsCustomerUpdateLogging){
        //MAKING AN INSERT STATEMENT BY REMOVING THE ID
//        THERE IS ANOTHER WAY OF MAKING INSERT STATEMENT LOOK INTO REPOSITORY
        cmsCustomerUpdateLogging.setId(null);
        return this.cmsCustomerUpdateLoggingRepository.save(cmsCustomerUpdateLogging);
    }



    ////////////////////////////////////////////////////////////////////////////////////////////
//    CMSAccountRepository

    public List<CMSAccount> findAllCMSAccounts(){
        return this.cmsAccountRepository.findAll();
    };

    public List<CMSAccount> findCMSAccountsByCustomerId(@Param("cmsCustomerId") String cmsCustomerId){
        return this.cmsAccountRepository.findByCustomerId(cmsCustomerId);
    };


    @Transactional
    public Integer saveUSDCMSAccountsByCustomerId(@Param("cmsCustomerId") String cmsCustomerId, @Param("cmsUSDProduct") CMSProduct cmsUSDProduct){
        return this.cmsAccountRepository.saveUSDCMSAccountsByCustomerId(cmsCustomerId, cmsUSDProduct);
    }

    @Transactional
    public Integer saveCDFCMSAccountsByCustomerId(@Param("cmsCustomerId") String cmsCustomerId, @Param("cmsCDFProduct") CMSProduct cmsCDFProduct){
        return this.cmsAccountRepository.saveCDFCMSAccountsByCustomerId(cmsCustomerId, cmsCDFProduct);
    }


    ////////////////////////////////////////////////////////////////////////

    @Transactional
    public CMSProduct getCMSProductPremiumUSDPackage(){
        return this.cmsProductRepository.findPremiumUSDProduct();
    };

    @Transactional
    public CMSProduct getCMSProductPremiumCDFPackage(){
        return this.cmsProductRepository.findPremiumCDFProduct();
    };

    ///////////////////////////////////////////////////


    @Transactional
    public void upgradeCustomerProductToPremium(@Param("cmsCustomerUpdateLogging") CMSCustomerUpdateLogging cmsCustomerUpdateLogging) throws Exception{

            //Log changes for the customer upgrade
//        cmsCustomerUpdateLogging = saveCMSCustomerUpdateLogging(cmsCustomerUpdateLogging);
            cmsCustomerUpdateLogging = insertCMSCustomerUpdateLogging(cmsCustomerUpdateLogging);
            if(cmsCustomerUpdateLogging.getId() == null){throw new Exception("Unable to save CMSCustomerUpdateLogging");}

            //Setting KYC Status and LastUpdateDate of user
            cmsCustomerUpdateLogging.getCmsCustomer().setKYCStatus("COMPLETE");
            cmsCustomerUpdateLogging.getCmsCustomer().setLastUpdateDate(new Date());
//        cmsCustomerUpdateLogging.getCmsCustomer().setLastUpdateDate(LocalDate.now().toString());


        //Update the CMSCustomer kycStatus to Complete
            CMSCustomer cmsCustomerUpdate = saveCMSCustomer(cmsCustomerUpdateLogging.getCmsCustomer());
            if(cmsCustomerUpdate.getId() == null){ throw new Exception("CMSCustomer Not Updated/Saved");}

            //Get the Premium CMSProduct product
            CMSProduct premiumUSDCMSProduct = getCMSProductPremiumUSDPackage();
            if(premiumUSDCMSProduct.getId() == null){throw new Exception("USD Premium Product Not Found");}

            //Get the Premium CMSProduct product
            CMSProduct premiumCDFCMSProduct = getCMSProductPremiumCDFPackage();
            if(premiumCDFCMSProduct.getId() == null){throw new Exception("CDF Premium Product Not Found");}

            //Update the USD products of wallets in CMSAccount
            Integer numberOfUSDAcountsUpdated = saveUSDCMSAccountsByCustomerId(cmsCustomerUpdate.getId().toString(), premiumUSDCMSProduct);
            if(numberOfUSDAcountsUpdated  < 1){throw new Exception("No USD WalletGeneralLedger Accounts were updated");}

            //Update the CDF products of wallets in CMSAccount
            Integer numberOfCDFAcountsUpdated = saveCDFCMSAccountsByCustomerId(cmsCustomerUpdate.getId().toString(), premiumCDFCMSProduct);
            if(numberOfCDFAcountsUpdated  < 1){throw new Exception("No CDF WalletGeneralLedger Accounts were updated");}
    }


    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @Transactional
    public CMSCustomerKYCGeneratedMessage saveCMSCustomerKYCGeneratedMessage(CMSCustomerKYCGeneratedMessage cmsCustomerKYCGeneratedMessage){
        return this.cmsCustomerKYCGeneratedMessageRepository.save(cmsCustomerKYCGeneratedMessage);
    }


    public List<CMSCustomerNotificationConfiguration> findAllCMSCustomerNotificationConfigurationRepository(){
        return this.cmsCustomerNotificationConfigurationRepository.findAll();
    }


}

package com.gmail.moeez.spring.Backend.RepositoryImplementations.Merchants;

import com.gmail.moeez.spring.Backend.Models.Merchants.MRMMerchant;
import com.gmail.moeez.spring.Backend.Repositories.MerchantRepositories.MRMMerchantRepository;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Created by Dawood on 3/5/2020.
 */
@Service
public class MRMMerchantImplementation {


    @Autowired
    private MRMMerchantRepository mrmMerchantRepository;
    private String merchantType;

    public MRMMerchantImplementation(MRMMerchantRepository mrmMerchantRepository) {
        this.mrmMerchantRepository = mrmMerchantRepository;
    }

    public List<MRMMerchant> findAllMerchants(){
        return this.mrmMerchantRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<MRMMerchant> findAllMerchants(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("merchantId")String merchantId,
            @Param("merchantName")String merchantName,
            @Param("legalName")String legalName,
            @Param("accountNumber")String accountNumber,
            @Param("accountTitle")String accountTitle,
            @Param("makerCheckerStatus")String makerCheckerStatus,
            @Param("isOnline")String isOnline
    ){
        merchantType = "1";
        return this.mrmMerchantRepository.findAllMerchants(merchantId,
                merchantName,legalName,accountNumber,accountTitle,makerCheckerStatus,isOnline,merchantType,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAll( @Param("merchantId")String merchantId,
                             @Param("merchantName")String merchantName,
                             @Param("legalName")String legalName,
                             @Param("accountNumber")String accountNumber,
                             @Param("accountTitle")String accountTitle,
                             @Param("makerCheckerStatus")String makerCheckerStatus,
                             @Param("isOnline")String isOnline){
        return this.mrmMerchantRepository.countAllMerchants(merchantId,
                merchantName,legalName,accountNumber,accountTitle,makerCheckerStatus,isOnline,merchantType);
    }

    public List<MRMMerchant> findAllMerchantsBranch(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("merchantId")String merchantId,
            @Param("merchantName")String merchantName,
            @Param("legalName")String legalName,
            @Param("accountNumber")String accountNumber,
            @Param("accountTitle")String accountTitle,
            @Param("makerCheckerStatus")String makerCheckerStatus,
            @Param("isOnline")String isOnline
    ){
        merchantType="2";
        return this.mrmMerchantRepository.findAllMerchantsBranch(merchantId,
                merchantName,legalName,accountNumber,accountTitle,makerCheckerStatus,isOnline,merchantType,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAllMerchantBranch( @Param("merchantId")String merchantId,
                             @Param("merchantName")String merchantName,
                             @Param("legalName")String legalName,
                             @Param("accountNumber")String accountNumber,
                             @Param("accountTitle")String accountTitle,
                             @Param("makerCheckerStatus")String makerCheckerStatus,
                             @Param("isOnline")String isOnline){
        return this.mrmMerchantRepository.countAllMerchantsBranch(merchantId,
                merchantName,legalName,accountNumber,accountTitle,makerCheckerStatus,isOnline,merchantType);
    }

    public List<MRMMerchant> findAllMerchantShops(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("merchantId")String merchantId,
            @Param("merchantName")String merchantName,
            @Param("legalName")String legalName,
            @Param("accountNumber")String accountNumber,
            @Param("accountTitle")String accountTitle,
            @Param("makerCheckerStatus")String makerCheckerStatus,
            @Param("isOnline")String isOnline
    ){
        merchantType="3";
        return this.mrmMerchantRepository.findAllMerchantsShop(merchantId,
                merchantName,legalName,accountNumber,accountTitle,makerCheckerStatus,isOnline,merchantType,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields))));
    }

    public Integer countAllMerchantShops( @Param("merchantId")String merchantId,
                             @Param("merchantName")String merchantName,
                             @Param("legalName")String legalName,
                             @Param("accountNumber")String accountNumber,
                             @Param("accountTitle")String accountTitle,
                             @Param("makerCheckerStatus")String makerCheckerStatus,
                             @Param("isOnline")String isOnline){
        return this.mrmMerchantRepository.countAllMerchantsShop(merchantId,
                merchantName,legalName,accountNumber,accountTitle,makerCheckerStatus,isOnline,merchantType);
    }


    public MRMMerchant save(MRMMerchant mrmMerchant){
        return this.mrmMerchantRepository.save(mrmMerchant);
    }


    //For Dropdown

    public List<MRMMerchant> findAllMerchants(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit,
            @Param("merchantName") String name,
            @Param("merchantType") String merchantType
    ){
        Pageable pageable = new OffsetBasedPageRequest(offset, limit);
        return this.mrmMerchantRepository.findAllMerchants(name,merchantType, pageable);
    }

    public Integer countAllMerchants(@Param("merchantName") String name, @Param("merchantType") String merchantType){
        return this.mrmMerchantRepository.countAllMerchants(name,merchantType);
    }
    ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    /*
    Note: For Loading MRMMerchant by it's id
     */

    public MRMMerchant findMerchantById(@Param("id") Long id){
        return this.mrmMerchantRepository.findMerchantById(id);
    }

    public MRMMerchant findMerchantByMerchantId(@Param("merchantParentId") String merchantParentId){
        return this.mrmMerchantRepository.findMerchantByMerchantId(merchantParentId);
    }

    public Long MerchantsSeq(){
        return this.mrmMerchantRepository.getMerchantsSeq();
    }
}

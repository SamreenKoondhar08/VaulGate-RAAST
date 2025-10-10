package com.gmail.moeez.spring.Backend.RepositoryImplementations.FraudRepositoryImplementation;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.Fraud.*;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Repositories.FraudRepository.*;
import com.gmail.moeez.spring.Backend.RepositoryImplementations.*;
import com.gmail.moeez.spring.ui.util.GridSortFields;
import com.gmail.moeez.spring.services.BackEndUtility.BackEndUtils;
import com.gmail.moeez.spring.services.OffsetBasedPageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import javax.persistence.criteria.CriteriaBuilder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class FraudConfigurationImplementation {

    @Autowired
    private TransactionTypeRuleKeyRepository transactionTypeRuleKeyRepository;

    @Autowired
    private TransactionTypeRuleDetailRepository transactionTypeRuleDetailRepository;

    @Autowired
    private TransactionFieldRuleKeyRepository transactionFieldRuleKeyRepository;

    @Autowired
    private TransactionFieldRuleDetailRepository transactionFieldRuleDetailRepository;

    @Autowired
    private DeviceRuleKeyRepository deviceRuleKeyRepository;

    @Autowired
    private DeviceRuleDetailRepository deviceRuleDetailRepository;


    @Autowired
    public FRMResponseImplementation frmResponseImplementation;

    @Autowired
    public ChannelUIImplementation channelUIImplementation;

    @Autowired
    public TransactionCodeImplementation transactionCodeImplementation;

    @Autowired
    public SwitchRespCodesImplementation switchRespCodesImplementation;

    @Autowired
    public FieldInfoImplementation fieldInfoImplementation;

    @Autowired
    public FRMCustomerProfileRuleRepository frmCustomerProfileRuleRepository;

    public FraudConfigurationImplementation() {
    }




    public FRMResponseImplementation getFrmResponseImplementation() {
        return frmResponseImplementation;
    }

    public ChannelUIImplementation getChannelUIImplementation() {
        return channelUIImplementation;
    }

    public TransactionCodeImplementation getTransactionCodeImplementation() {
        return transactionCodeImplementation;
    }

    public SwitchRespCodesImplementation getSwitchRespCodesImplementation() {
        return switchRespCodesImplementation;
    }

    public FieldInfoImplementation getFieldInfoImplementation() {
        return fieldInfoImplementation;
    }


    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search FRMTransactionTypeRuleKey by filters Block
     */
    public List<FRMTransactionTypeRuleKey> findFRMTransactionTypeRuleKeyByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("ruleName") String ruleName,
            @Param("channelUI") ChannelUI channelUI,
            @Param("respCodes") FRMResponse respCodes){
        return this.transactionTypeRuleKeyRepository.findFRMTransactionTypeRuleKeyByFilterCriteria(
                ruleName,
                channelUI,
                respCodes,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFRMTransactionTypeRuleKeyByFilterCriteria(
            @Param("ruleName") String ruleName,
            @Param("channelUI") ChannelUI channelUI,
            @Param("respCodes") FRMResponse respCodes
    ){
        return this.transactionTypeRuleKeyRepository.countFRMTransactionTypeRuleKeyByFilterCriteria(
                ruleName,
                channelUI,
                respCodes
        );
    }


    public FRMTransactionTypeRuleKey save(@Param("frmTransactionTypeRuleKey") FRMTransactionTypeRuleKey frmTransactionTypeRuleKey
    ){return this.transactionTypeRuleKeyRepository.save(frmTransactionTypeRuleKey); }

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////


    public Integer countDistinctByRuleName(@Param("ruleName")String ruleName){
        return this.transactionTypeRuleKeyRepository.countDistinctByRuleName(ruleName);
    }


    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search FRMTransactionTypeRuleDetail by filters Block
     */
    public List<FRMTransactionTypeRuleDetail> findFRMTransactionTypeRuleDetailByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("frmTransactionTypeRuleKey")FRMTransactionTypeRuleKey frmTransactionTypeRuleKey){
        return this.transactionTypeRuleDetailRepository.findFRMTransactionTypeRuleDetailByFilterCriteria(
                frmTransactionTypeRuleKey,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFRMTransactionTypeRuleDetailByFilterCriteria(@Param("frmTransactionTypeRuleKey")FRMTransactionTypeRuleKey frmTransactionTypeRuleKey){
        return this.transactionTypeRuleDetailRepository.countFRMTransactionTypeRuleDetailByFilterCriteria(frmTransactionTypeRuleKey);
    }

    public FRMTransactionTypeRuleDetail save(@Param("frmTransactionTypeRuleDetail") FRMTransactionTypeRuleDetail frmTransactionTypeRuleDetail
    ){return this.transactionTypeRuleDetailRepository.save(frmTransactionTypeRuleDetail); }

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search FRMTransactionFieldRuleKey by filters Block
     */
    public List<TxnBlockKey> findFRMTransactionFieldRuleKeyByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("ruleName") String ruleName,
            @Param("channelUI") ChannelUI channelUI,
            @Param("transactionCode") TransactionCode transactionCode){
        return this.transactionFieldRuleKeyRepository.findFRMTransactionFieldRuleKeyByFilterCriteria(
                ruleName,
                channelUI,
                transactionCode,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFRMTransactionFieldRuleKeyByFilterCriteria(
            @Param("ruleName") String ruleName,
            @Param("channelUI") ChannelUI channelUI,
            @Param("transactionCode") TransactionCode transactionCode
    ){
        return this.transactionFieldRuleKeyRepository.countFRMTransactionFieldRuleKeyByFilterCriteria(
                ruleName,
                channelUI,
                transactionCode
        );
    }

    @Transactional
    public TxnBlockKey save(@Param("frmTransactionTypeRuleKey") TxnBlockKey frmTransactionTypeRuleKey
    ){return this.transactionFieldRuleKeyRepository.save(frmTransactionTypeRuleKey); }

    public Integer countDistinctFieldRuleKeyByRuleName(@Param("ruleName")String ruleName){
//        return this.transactionFieldRuleKeyRepository.countDistinctByRuleName(ruleName);
        return this.transactionFieldRuleKeyRepository.countTxnBlockKeyByRuleName(ruleName);
    }


    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////

    /**
     * Search FRMTransactionFieldRuleDetail by filters Block
     */
    public List<TxnBlockRule> findFRMTransactionFieldRuleDetailByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("txnBlockKey")TxnBlockKey txnBlockKey){
        return this.transactionFieldRuleDetailRepository.findFRMTransactionFieldRuleDetailByFilterCriteria(
                txnBlockKey,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFRMTransactionFieldRuleDetailByFilterCriteria(@Param("frmTransactionTypeRuleKey")TxnBlockKey txnBlockKey){
        return this.transactionFieldRuleDetailRepository.countFRMTransactionFieldRuleDetailByFilterCriteria(txnBlockKey);
    }

    @Transactional
    public TxnBlockRule save(@Param("txnBlockRule") TxnBlockRule txnBlockRule
    ){return this.transactionFieldRuleDetailRepository.save(txnBlockRule); }

    @Transactional
    public List<TxnBlockRule> save(@Param("txnBlockRulesList") List<TxnBlockRule> txnBlockRulesList){
        return this.transactionFieldRuleDetailRepository.saveAll(txnBlockRulesList);
    }

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////


	@Transactional(rollbackFor=Exception.class)
    public void saveAllTransactionBlockKeyAndTransactionBlockRules(@Param("txnBlockKey") TxnBlockKey txnBlockKey, @Param("txnBlockRulesList") List<TxnBlockRule> txnBlockRulesList)throws Exception{
        txnBlockKey = save(txnBlockKey);
        if(txnBlockKey.getId() == null){
            throw new Exception("TxnBlockKey Not Saved");
        }

        txnBlockRulesList = save(txnBlockRulesList);
        if(txnBlockRulesList.size() <= 0){
            throw new Exception("TxnBlockRule List Not Saved");
        }

    }



    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search FRMDeviceRuleKey by filters Block
     */
    public List<FRMDeviceRuleKey> findFRMDeviceRuleKeyByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("ruleName") String ruleName,
            @Param("channelUI") ChannelUI channelUI,
            @Param("transactionCode") TransactionCode transactionCode,
            @Param("frmResponse")FRMResponse frmResponse){
        return this.deviceRuleKeyRepository.findFRMDeviceRuleKeyByFilterCriteria(
                ruleName,
                channelUI,
                transactionCode,
                frmResponse,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFRMDeviceRuleKeyByFilterCriteria(
            @Param("ruleName") String ruleName,
            @Param("channelUI") ChannelUI channelUI,
            @Param("transactionCode") TransactionCode transactionCode,
            @Param("frmResponse")FRMResponse frmResponse
    ){
        return this.deviceRuleKeyRepository.countFRMDeviceRuleKeyByFilterCriteria(
                ruleName,
                channelUI,
                transactionCode,
                frmResponse
        );
    }

    @Transactional
    public FRMDeviceRuleKey save(@Param("frmTransactionTypeRuleKey") FRMDeviceRuleKey frmTransactionTypeRuleKey
    ){return this.deviceRuleKeyRepository.save(frmTransactionTypeRuleKey); }

    public Integer countDistinctFRMDeviceRuleKeyByRuleName(@Param("ruleName")String ruleName){
        return this.deviceRuleKeyRepository.countFRMDeviceRuleKeyByRuleName(ruleName);
    }

    @Transactional(rollbackFor=Exception.class)
    public void saveAllDeviceRuleKeyAndDeviceRuleDetails(@Param("frmDeviceRule") FRMDeviceRuleKey frmDeviceRule, @Param("frmDeviceRuleDetailsList") List<FRMDeviceRuleDetail> frmDeviceRuleDetailsList)throws Exception{
        frmDeviceRule = save(frmDeviceRule);
        if(frmDeviceRule.getId() == null){
            throw new Exception("FRMDeviceRuleKey Not Saved");
        }

        frmDeviceRuleDetailsList = saveDeviceRuleDetails(frmDeviceRuleDetailsList);
        if(frmDeviceRuleDetailsList.size() <= 0){
            throw new Exception("FRMDeviceRuleDetail List Not Saved");
        }

    }

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////

    /**
     * Search FRMDeviceRuleDetail by filters Block
     */
    public List<FRMDeviceRuleDetail> findFRMDeviceRuleDetailByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("frmDeviceRuleKey") FRMDeviceRuleKey frmDeviceRuleKey){
        return this.deviceRuleDetailRepository.findFRMDeviceRuleDetailByFilterCriteria(
                frmDeviceRuleKey,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFRMDeviceRuleDetailByFilterCriteria(@Param("frmDeviceRuleKey") FRMDeviceRuleKey frmDeviceRuleKey){
        return this.deviceRuleDetailRepository.countFRMDeviceRuleDetailByFilterCriteria(frmDeviceRuleKey);
    }

    public Integer countFRMDeviceRuleDetailByFRMDeviceRuleKeyAndPriority(FRMDeviceRuleDetail frmDeviceRuleDetail, String priority){
        return this.deviceRuleDetailRepository.countFRMDeviceRuleDetailByFRMDeviceRuleKeyAndPriority(frmDeviceRuleDetail.getFrmDeviceRuleKey(),priority);
    }

    @Transactional
    public FRMDeviceRuleDetail save(@Param("frmDeviceRuleDetail") FRMDeviceRuleDetail frmDeviceRuleDetail
    ){return this.deviceRuleDetailRepository.save(frmDeviceRuleDetail); }

    @Transactional
    public List<FRMDeviceRuleDetail> saveDeviceRuleDetails(@Param("frmDeviceRuleDetailList") List<FRMDeviceRuleDetail> frmDeviceRuleDetailList
    ){return this.deviceRuleDetailRepository.saveAll(frmDeviceRuleDetailList); }

//    @Transactional
//    public List<FRMDeviceRuleDetail> save(@Param("txnBlockRulesList") List<FRMDeviceRuleDetail> txnBlockRulesList
//    ){return this.transactionFieldRuleDetailRepository.saveAll(txnBlockRulesList); }

    /////////////////////////////////////////////////////////////////////////////////
    /////////////////////////////////////////////////////////////////////////////////


    /////////////////////////////////////////////////////////////////////////////////
    /**
     * Search FraudCustomerProfileRule by filters Block
     */
    public List<FRMCustomerProfileRule> findFRMCustomerProfileRuleByFilterCriteria(
            @Param("offset") Integer offset,
            @Param("limit")Integer limit ,
            @Param("sortOrders") List<GridSortFields>sortFields,
            @Param("rulename") String rulename,
            @Param("channel") ChannelUI channel,
            @Param("transaction") TransactionCode transaction,
            @Param("response") FRMResponse response){
        return this.frmCustomerProfileRuleRepository.findFRMCustomerProfileRuleByFilterCriteria(
                rulename,
                channel,
                transaction,
                response,
                new OffsetBasedPageRequest(offset, limit, Sort.by(BackEndUtils.makeOrderListFromGridSortOrder(sortFields)))
        );

    }

    public Integer countFRMCustomerProfileRuleByFilterCriteria(
            @Param("rulename") String rulename,
            @Param("channel") ChannelUI channel,
            @Param("transaction") TransactionCode transaction,
            @Param("response") FRMResponse response
    ){
        return this.frmCustomerProfileRuleRepository.countFRMCustomerProfileRuleByFilterCriteria(
                rulename,
                channel,
                transaction,
                response
        );
    }

    public Integer countDistinctByRuleNameOfCustomerProfile(@Param("ruleName")String ruleName){
        return this.frmCustomerProfileRuleRepository.countDistinctByRuleName(ruleName);
    }

    public FRMCustomerProfileRule save(@Param("frmCustomerProfileRule") FRMCustomerProfileRule frmCustomerProfileRule
    ){return this.frmCustomerProfileRuleRepository.save(frmCustomerProfileRule); }
}

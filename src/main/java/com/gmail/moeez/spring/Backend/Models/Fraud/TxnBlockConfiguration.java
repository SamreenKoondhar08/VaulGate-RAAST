package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;

import javax.persistence.*;

/**
 * Created by Hp on 27-Dec-18.
 */

@Entity
@Table(name = "TXN_BLOCK_CONF")
//@PrimaryKeyJoinColumn(name = "FIELD_ID")
//public class FieldInfo  implements IEntity<Long> {
public class TxnBlockConfiguration  extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="TXN_BLOCK_CONF_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "TXN_BLOCK_CONF_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "TXN_BLOCK_CONF_SEQ")
            })
    private Long id;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    //////////////////////////////////////////////////////////////////////////////////
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FIELD_ID", referencedColumnName = "FIELD_ID")
    private FieldInfo fieldInfo;

    public FieldInfo getFieldInfo() {
        return fieldInfo;
    }

    public void setFieldInfo(FieldInfo fieldInfo) {
        this.fieldInfo = fieldInfo;
    }


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TXN_CODE", referencedColumnName = "TXN_CODE")
    private TransactionCode transactionCode;

    public TransactionCode getTransactionCode() {
        return transactionCode;
    }

    public void setTransactionCode(TransactionCode transactionCode) {
        this.transactionCode = transactionCode;
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "RESPONSE", referencedColumnName = "CODE")
    private SwitchRespCodes switchRespCodes;

    public SwitchRespCodes getSwitchRespCodes() {
        return switchRespCodes;
    }

    public void setSwitchRespCodes(SwitchRespCodes switchRespCodes) {
        this.switchRespCodes = switchRespCodes;
    }


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CHANNEL_ID", referencedColumnName = "CHANNEL_ID")
    private ChannelUI channelUI;

    public ChannelUI getChannelUI() {
        return channelUI;
    }

    public void setChannelUI(ChannelUI channelUI) {
        this.channelUI = channelUI;
    }
    //////////////////////////////////////////////////////////////////////////////////


//    @Column(name = "FIELD_ID")
//    private String fieldID;
//    @Column(name = "RESPONSE")
//    private String response;

    @Column(name = "TXN_CODE_NAME")
    private String txnCodeName;

//    @Column(name = "PARENT_KEY")
//    private Long parentKey;

    @Column(name = "CHANNEL_NAME")
    private String channelName;

    @Column(name = "CONDITION")
    private String condition;

    @Column(name = "VALUE")
    private String value;

    @Column(name = "PRIORITY")
    private String priority;

    @Column(name = "GLOBAL_PRIORITY")
    private String globalPriority;


    //////////////////////////////////////////////////////////////////////////////////

//    public String getChannelID() {
//        return channelID;
//    }
//
//    public void setChannelID(String channelID) {
//        this.channelID = channelID;
//    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getGlobalPriority() {
        return globalPriority;
    }

    public void setGlobalPriority(String globalPriority) {
        this.globalPriority = globalPriority;
    }

//    public Long getParentKey() {
//        return parentKey;
//    }
//
//    public void setParentKey(Long parentKey) {
//        this.parentKey = parentKey;
//    }

    public String getChannelName() {
        return channelName;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    public String getTxnCodeName() {
        return txnCodeName;
    }

    public void setTxnCodeName(String txnCodeName) {
        this.txnCodeName = txnCodeName;
    }

    public static Long STARIC_ID_CHANNEL_VALUE = Long.valueOf(470714);
    public static Long STARIC_ID_TRX_CODE_VALUE = Long.valueOf(470715);
    public static Long ORIGINAL_PARENT_KEY_VALUE = Long.valueOf(0000);


}

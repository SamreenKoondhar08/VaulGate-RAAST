package com.gmail.moeez.spring.Backend.Models.Fraud;

import com.gmail.moeez.spring.Backend.Models.Channel.ChannelUI;
import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

@Entity
@Table(name = "TXN_BLOCK_KEY")
public class TxnBlockKey  extends BaseEntity<Long> {
    @Id
    @GeneratedValue(generator="TXN_BLOCK_KEY_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "TXN_BLOCK_KEY_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "TXN_BLOCK_KEY_SEQ")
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
    @JoinColumn(name = "TXN_CODE", referencedColumnName = "TXN_CODE")
    private TransactionCode transactionCode;

    public TransactionCode getTransactionCode() {
        return transactionCode;
    }

    public void setTransactionCode(TransactionCode transactionCode) {
        this.transactionCode = transactionCode;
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

    @Column(name = "TXN_CODE_NAME")
    private String txnCodeName;

    @Column(name = "CHANNEL_NAME")
    private String channelName;

    @Column(name = "GLOBAL_PRIORITY")
    private String globalPriority;

    //m.rehman: txn block stats
    @Column(name = "RULE_NAME")
    private String ruleName;

    @Column(name= "DESCRIPTION")
    private String desc;

    //To be added in the database
    @Column(name= "ENABLED")
    private String enabled;


    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CREATOR_USER")
    @ForeignKey(name = "frmTxnFieldRule_CreateUser_fk")
    private User creatorUser;

    @Column(name = "CREATION_DATE")
    private String creationDate;

    @Column(name = "IS_SYSTEM_RULE")
    private String isSystemRule;

    public String getIsSystemRule() {
        return isSystemRule;
    }

    public void setIsSystemRule(String isSystemRule) {
        this.isSystemRule = isSystemRule;
    }

    public User getCreatorUser() {
        return creatorUser;
    }

    public void setCreatorUser(User creatorUser) {
        this.creatorUser = creatorUser;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    public String getEnabled() {
        return enabled;
    }

    public void setEnabled(String enabled) {
        this.enabled = enabled;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getRuleName() {
        return ruleName;
    }

    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getTxnCodeName() {
        if(txnCodeName.equals("*") )
            return "All";
        return txnCodeName;
    }

    public void setTxnCodeName(String txnCodeName) {
        this.txnCodeName = txnCodeName;
    }

    public String getChannelName() {
        if(channelName.equals("*") )
            return "All";
        return channelName;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    public String getGlobalPriority() {
        return globalPriority;
    }

    public void setGlobalPriority(String globalPriority) {
        this.globalPriority = globalPriority;
    }
    public static Long STARIC_ID_CHANNEL_VALUE = Long.valueOf(470714);
    public static Long STARIC_ID_TRX_CODE_VALUE = Long.valueOf(470715);
    public static Long ORIGINAL_PARENT_KEY_VALUE = Long.valueOf(0000);

    @Override
    public String toString() {
        return ruleName;
    }
}

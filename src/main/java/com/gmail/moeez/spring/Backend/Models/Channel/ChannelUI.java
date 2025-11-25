package com.gmail.moeez.spring.Backend.Models.Channel;

import com.gmail.moeez.spring.Backend.Models.TransactionCode;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by HP on 10/6/2017.
 */
@Entity
@DynamicUpdate
@Table(name = "network_info")
public class ChannelUI implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="CHANNEL_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CHANNEL_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CHANNEL_ID_SEQ")
            })
    @Column(name="ID")
    private Long id;

    @Column(name="CHANNEL_ID")
    private String channelId;

    @Column(name = "NETNAME")
    private String channelName;

    @Column(name = "IP_ADDRESS")
    private String ip;

    @Column(name = "PORT")
    private String port;

    @Column(name = "NET_TYPE")
    private String networkType;

    @Column(name = "CONNECT_STATUS")
    private String connectionStatus;

    @Column(name = "PROC_STATUS")
    private String processingStatus;

    @Column(name = "PROTOCOL")
    private String protocol;

    @Column(name = "PROTOCOL_NAME")
    private String protocolName;

    @Column(name = "PROTOCOL_CLASS")
    private String protocolClass;

    @Column(name = "IO_FILTER")
    private String ioFilter;

    @Column(name = "ENCODING_CONVERTER")
    private String encodingConverter;

    @Column(name = "METHOD")
    private String method;

    @Column(name = "INSTITUTION_ID")
    private String institutionId;

    @Column(name = "CLEARING_ACTION_MAPPER")
    private String clearingActionMapper;

    @Column(name = "CLEARING_ACTION_JOBS")
    private String clearingActionJobs;

    @Column(name = "END_POINT_TYPE")
    private String endPoint;

    @Column(name = "MAC_ENABLE")
    private boolean macEnable;

    @Column(name = "PIN_ENABLE")
    private boolean pinEnable;

    @Column(name = "KEEP_ALIVE")
    private Integer keepAlive;

    @Column(name = "SESSION_NUMBER")
    private Integer sessionNumber;

    @Column(name = "SRC_TPDU_LENGTH")
    private Integer srcTPDULength;

    @Column(name = "HEADER_LENGTH")
    private Integer headerLength;

    @Column(name = "TIMEOUT")
    private String timeOut;

//    @Column(name = "CUTOFF_DATE")
//    private String cutOffDate;

    @Column(name = "CHANNEL_TYPE")
    private String channelType;

    @Column(name = "ORIG_CHANNEL_ID")
    private String originatorChannelID;

    @Column(name = "ECHO_COUNT")
    private Integer echoCount;

    @Column(name = "COMMAND_TYPE")
    private String HSMType;

    @Column(name = "BIN")
    private String bin;

    @OneToMany(
            fetch = FetchType.LAZY
    )
    @JoinTable(
            name = "CHANNELTRANSACTION",
            joinColumns = {            @JoinColumn(
                    name = "CHANNEL_ID"
            )},
            inverseJoinColumns = {            @JoinColumn(
                    name = "TRAN_ID"
            )}
    )
    @ForeignKey(
            name = "channel_tran_fk"
    )
    private List<TransactionCode> channelTransactions;

    @Column(name = "WEBSERVICE_URL")
    private String webSeriveURL;



    //////////////////// Babar Added on 26/9/2022 - Start  ////////////////////

    @Column(name = "UIFLAG")
    private String ui_flag;

    //////////////////// Babar Added on 26/9/2022 - End  ////////////////////


    @Transient
    private String Command;

    // m.rehman Date 14 Feb 2018, Desc: adding message type
    @Transient
    private String messageType;

    @Transient
    private ChannelParams params;

    public ChannelUI() {    }

    public ChannelUI(String channelId, String connectionStatus, String processingStatus, String settlementDate)
    {
        this.channelId = channelId;
        this.connectionStatus = connectionStatus;
        this.processingStatus = processingStatus;
    }

    public String getChannelId() {
        return channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public String getChannelName() {
        return channelName;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName;
    }

    public String getConnectionStatus() {
        return connectionStatus;
    }

    public void setConnectionStatus(String connectionStatus) {
        this.connectionStatus = connectionStatus;
    }

    public String getProcessingStatus() {
        return processingStatus;
    }

    public void setProcessingStatus(String processingStatus) {
        this.processingStatus = processingStatus;
    }

    @Override
    public Long getId() {
        return this.id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getNetworkType() {
        return networkType;
    }

    public void setNetworkType(String networkType) {
        this.networkType = networkType;
    }

    public String getPort() {
        return port;
    }

    public void setPort(String port) {
        this.port = port;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getProtocol() {
        return protocol;
    }

    public void setProtocol(String protocol) {
        this.protocol = protocol;
    }

    public String getProtocolName() {
        return protocolName;
    }

    public void setProtocolName(String protocolName) {
        this.protocolName = protocolName;
    }

    public String getProtocolClass() {
        return protocolClass;
    }

    public void setProtocolClass(String protocolClass) {
        this.protocolClass = protocolClass;
    }

    public String getIoFilter() {
        return ioFilter;
    }

    public void setIoFilter(String ioFilter) {
        this.ioFilter = ioFilter;
    }

    public String getEncodingConverter() {
        return "SHETAB_CONVERTOR";
    }

    public void setEncodingConverter(String encodingConverter) {
        this.encodingConverter = encodingConverter;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getInstitutionId() {
        return institutionId;
    }

    public void setInstitutionId(String institutionId) {
        this.institutionId = institutionId;
    }

    public String getClearingActionMapper() {
        return clearingActionMapper;
    }

    public void setClearingActionMapper(String clearingActionMapper) {
        this.clearingActionMapper = clearingActionMapper;
    }

    public String getClearingActionJobs() {
        return clearingActionJobs;
    }

    public void setClearingActionJobs(String clearingActionJobs) {
        this.clearingActionJobs = clearingActionJobs;
    }

    public String getEndPoint() {
        return endPoint;
    }

    public void setEndPoint(String endPoint) {
        this.endPoint = endPoint;
    }

    public boolean getMacEnable() {
        return macEnable;
    }

    public void setMacEnable(boolean macEnable) {
        this.macEnable = macEnable;
    }

    public boolean getPinEnable() {
        return pinEnable;
    }

    public void setPinEnable(boolean pinEnable) {
        this.pinEnable = pinEnable;
    }

    public Integer getSessionNumber() {
        return sessionNumber;
    }

    public void setSessionNumber(Integer sessionNumber) {
        this.sessionNumber = sessionNumber;
    }

    public Integer getHeaderLength() {
        return headerLength;
    }

    public void setHeaderLength(Integer headerLength) {
        this.headerLength = headerLength;
    }

    public Integer getSrcTPDULength() {
        return srcTPDULength;
    }

    public void setSrcTPDULength(Integer srcTPDULength) {
        this.srcTPDULength = srcTPDULength;
    }

    public Integer getKeepAlive() {
        return keepAlive;
    }

    public void setKeepAlive(Integer keepAlive) {
        this.keepAlive = keepAlive;
    }

    public String getChannelType() {
        return channelType;
    }

    public void setChannelType(String channelType) {
        this.channelType = channelType;
    }

    public Integer getEchoCount() {
        return echoCount;
    }

    public void setEchoCount(Integer echoCount) {
        this.echoCount = echoCount;
    }

    public String getOriginatorChannelID() {
        return originatorChannelID;
    }

    public void setOriginatorChannelID(String originatorChannelID) {
        this.originatorChannelID = originatorChannelID;
    }

    public String getBin() {
        return bin;
    }

    public void setBin(String bin) {
        this.bin = bin;
    }

    public String getHSMType() {
        return HSMType;
    }

    public void setHSMType(String HSMType) {
        this.HSMType = HSMType;
    }

    public String getTimeOut() {
        return timeOut;
    }

    public void setTimeOut(String timeOut) {
        this.timeOut = timeOut;
    }

    public String getCommand()
    {
        return this.Command;
    }

    public void setCommand(String Core_Command)
    {
        this.Command = Core_Command;
    }

//    public String getCutOffDate() {
//        return cutOffDate;
//    }
//
//    public void setCutOffDate(String cutOffDate) {
//        this.cutOffDate = cutOffDate;
//    }

    public boolean isMacEnable() {
        return macEnable;
    }

    public boolean isPinEnable() {
        return pinEnable;
    }

    public List<TransactionCode> getList_Transactions() {
        return channelTransactions;
    }

    public void setList_Transactions(List<TransactionCode> list_Transactions) {
        this.channelTransactions = list_Transactions;
    }



    public void addTxnCode(TransactionCode channelTransactions) {
        if(this.channelTransactions == null) {
            this.channelTransactions = new ArrayList(1);
        }

        this.channelTransactions.add(channelTransactions);
    }

    @Override
    public String toString() {
        return channelId + "-" + channelName;
    }

    // m.rehman Date 14 Feb 2018, Desc: adding message type
    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }

    public ChannelParams getParams() {
        return params;
    }

    public void setParams(ChannelParams params) {
        this.params = params;
    }

    public String getWebSeriveURL() {
        return webSeriveURL;
    }

    public void setWebSeriveURL(String webSeriveURL) {
        this.webSeriveURL = webSeriveURL;
    }

    public String getUi_flag() {
        return ui_flag;
    }

    public void setUi_flag(String ui_flag) {
        this.ui_flag = ui_flag;
    }
}

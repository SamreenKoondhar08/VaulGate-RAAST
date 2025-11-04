package com.gmail.moeez.spring.Backend.Models.RaastMessageLog;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import javax.persistence.*;
import java.time.LocalDate;
/**
 * Created By Samreen Koondhar on 2025/10/28.
 * Entity for RAAST_MESSAGE_LOG table.
 */
@Entity
@DynamicUpdate
@Table(name = "RAAST_MESSAGE_LOG")
public class RaastMessageLog extends BaseEntity<Long> {

    @Id
    @GeneratedValue(generator="RAAST_MESSAGE_LOG_SAF_SEQ-gen")
    @GenericGenerator(name = "RAAST_MESSAGE_LOG_SAF_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @Parameter(name = "optimizer", value = "pooled"),
                    @Parameter(name = "increment_size", value = "1"),
                    @Parameter(name = "sequence_name", value = "RAAST_MESSAGE_LOG_SAF_SEQ")
            })
    @Column(name = "ID", nullable = false)
    private Long id;

    @Column(name = "TRACE_REF_NUM", length = 200)
    private String traceRefNum;

    @Column(name = "MSG_TYPE", length = 50)
    private String msgType;

    @Lob
    @Column(name = "MESSAGE_CONTENT")
    private String messageContent;

    @Column(name = "DIRECTION", length = 10)
    private String direction;

    @Column(name = "LOG_DATE")
    private LocalDate logDate;

    @Column(name = "WS_LOG_ID")
    private Long wsLogId;

    @Column(name = "WS_LOG_COMP_ID")
    private Long wsLogCompId;

    public RaastMessageLog() {
    }

    // --- Getters and Setters ---

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getTraceRefNum() {
        return traceRefNum;
    }

    public void setTraceRefNum(String traceRefNum) {
        this.traceRefNum = traceRefNum;
    }

    public String getMsgType() {
        return msgType;
    }

    public void setMsgType(String msgType) {
        this.msgType = msgType;
    }

    public String getMessageContent() {
        return messageContent;
    }

    public void setMessageContent(String messageContent) {
        this.messageContent = messageContent;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public LocalDate getLogDate() {
        return logDate;
    }

    public void setLogDate(LocalDate logDate) {
        this.logDate = logDate;
    }

    public Long getWsLogId() {
        return wsLogId;
    }

    public void setWsLogId(Long wsLogId) {
        this.wsLogId = wsLogId;
    }

    public Long getWsLogCompId() {
        return wsLogCompId;
    }

    public void setWsLogCompId(Long wsLogCompId) {
        this.wsLogCompId = wsLogCompId;
    }
}
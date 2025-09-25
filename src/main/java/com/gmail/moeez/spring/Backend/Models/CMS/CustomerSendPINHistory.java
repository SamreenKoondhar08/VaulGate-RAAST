package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@DynamicUpdate
@Table(name = "CMS_SEND_PIN_HISTORY")
public class CustomerSendPINHistory implements IEntity<Long> {
    @Id
    @GeneratedValue(generator="CMS_SEND_PIN_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "CMS_SEND_PIN_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "CMS_SEND_PIN_SEQ")
            })
    @Column(name = "ID")
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "USER_id")
    private User user;

    @Column(name = "SYSTEM_IP")
    private String systemIp;

    @Column(name = "FILE_UPLOAD")
    private String file;

    @Column(name = "FILE_NAME")
    private String fileName;

    @Column(name = "PIN_SEND_DATE", columnDefinition = "TIMESTAMP")
    private LocalDateTime pinSendDate;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CUSTOMER_ID")
    private MWCustomer mwCustomer;

    public CustomerSendPINHistory()
    {}

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long aLong) {
        id = aLong;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getSystemIp() {
        return systemIp;
    }

    public void setSystemIp(String systemIp) {
        this.systemIp = systemIp;
    }

    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public LocalDateTime getPinSendDate() {
        return pinSendDate;
    }

    public void setPinSendDate(LocalDateTime pinSendDate) {
        this.pinSendDate = pinSendDate;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public MWCustomer getMwCustomer() {
        return mwCustomer;
    }

    public void setMwCustomer(MWCustomer mwCustomer) {
        this.mwCustomer = mwCustomer;
    }
}

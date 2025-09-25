package com.gmail.moeez.spring.Backend.Models.CMS;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;
import java.time.LocalDateTime;


@Entity
@DynamicUpdate
@Table(name = "MW_SEND_SEC_QUESTIONS_HISTORY")
public class CustomerSendSecurityQuestionsHistory implements IEntity<Long> {


    @Id
    @GeneratedValue(generator="MW_SEND_SEC_QUES_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "MW_SEND_SEC_QUES_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MW_SEND_SEC_QUES_SEQ")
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

    @Column(name = "SEC_QUES_SEND_DATE", columnDefinition = "TIMESTAMP")
    private LocalDateTime secretQuestionSendDate;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CUSTOMER_ID")
    private MWCustomerSearchEntity mwCustomer;

    public CustomerSendSecurityQuestionsHistory()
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

    public LocalDateTime getSecretQuestionSendDate() {
        return secretQuestionSendDate;
    }

    public void setSecretQuestionSendDate(LocalDateTime secretQuestionSendDate) {
        this.secretQuestionSendDate = secretQuestionSendDate;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public MWCustomerSearchEntity getMWCustomer() {
        return mwCustomer;
    }

    public void setMwCustomer(MWCustomerSearchEntity mwCustomer) {
        this.mwCustomer = mwCustomer;
    }
}

package com.gmail.moeez.spring.Backend.Models.SecurityQuestions;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerPictures;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@DynamicUpdate
@Table(name = "MW_CUST_SECUR_QUESTIONS")
public class CustomerSecurityQuestions implements IEntity<Long>{

    @Id
    @GeneratedValue(generator="MW_CUST_SECUR_QUEST_ID_SEQ-gen")
    @GenericGenerator(name = "MW_CUST_SECUR_QUEST_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MW_CUST_SECUR_QUEST_ID_SEQ")
            })
    private Long id;

    @Column(name = "QUESTION_ORDER")
    private String questionOrder;

    @Column(name = "ANSWER")
    private String answer;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CUSTOMER")
    private MWCustomer mwCustomer;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "SECUR_QUESTION")
    private SecurityQuestions securityQuestions;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getQuestionOrder() {
        return questionOrder;
    }

    public void setQuestionOrder(String questionOrder) {
        this.questionOrder = questionOrder;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public MWCustomer getMwCustomer() {
        return mwCustomer;
    }

    public void setMwCustomer(MWCustomer mwCustomer) {
        this.mwCustomer = mwCustomer;
    }

    public SecurityQuestions getSecurityQuestions() {
        return securityQuestions;
    }

    public void setSecurityQuestions(SecurityQuestions securityQuestions) {
        this.securityQuestions = securityQuestions;
    }
}

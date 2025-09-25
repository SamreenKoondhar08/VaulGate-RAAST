package com.gmail.moeez.spring.Backend.Models.SecurityQuestions;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomerPictures;
import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@DynamicUpdate
@Table(name = "MW_SECUR_QUESTIONS")
public class SecurityQuestions implements IEntity<Long>{

    @Id
    @GeneratedValue(generator="MW_SECUR_QUEST_ID_SEQ-gen")
    @GenericGenerator(name = "MW_SECUR_QUEST_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MW_SECUR_QUEST_ID_SEQ")
            })
    private Long id;

    @Column(name = "QUESTION")
    private String question;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "FRQUESTION")
    private String frQuestion;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFrQuestion() {
        return frQuestion;
    }

    public void setFrQuestion(String frQuestion) {
        this.frQuestion = frQuestion;
    }

    @Override
    public String toString() {
        return "Security Question: " + question;
    }
}

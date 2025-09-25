package com.gmail.moeez.spring.ui.views.SecurityQuestions.SecurityQuestions;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.vaadin.flow.data.binder.Binder;

public class SecurityQuestionsFilter {
    private String question = null;
    private String frQuestion = null;

    public Binder<SecurityQuestionsFilter> binder = null;

    public SecurityQuestionsFilter() {
        this.binder = new Binder<>();
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getFrQuestion() {
        return frQuestion;
    }

    public void setFrQuestion(String frQuestion) {
        this.frQuestion = frQuestion;
    }

    public Binder<SecurityQuestionsFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<SecurityQuestionsFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "SecurityQuestionsFilter{" +
                "question=" + question +
                ", frquestion=" + frQuestion +
                '}';
    }

}

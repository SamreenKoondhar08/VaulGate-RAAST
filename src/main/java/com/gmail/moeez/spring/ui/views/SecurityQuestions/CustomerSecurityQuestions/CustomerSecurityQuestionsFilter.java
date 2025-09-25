package com.gmail.moeez.spring.ui.views.SecurityQuestions.CustomerSecurityQuestions;

import com.gmail.moeez.spring.Backend.Models.CMS.MWCustomer;
import com.vaadin.flow.data.binder.Binder;

public class CustomerSecurityQuestionsFilter {
    private MWCustomer MWCustomer;

    public Binder<CustomerSecurityQuestionsFilter> binder = null;

    public CustomerSecurityQuestionsFilter() {
        this.binder = new Binder<>();
    }

    public MWCustomer getMWCustomer() {
        return MWCustomer;
    }

    public void setMWCustomer(MWCustomer MWCustomer) {
        this.MWCustomer = MWCustomer;
    }

    public Binder<CustomerSecurityQuestionsFilter> getBinder() {
        return binder;
    }

    public void setBinder(Binder<CustomerSecurityQuestionsFilter> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "CustomerSecurityQuestionsFilter{" +
                "MWCustomer=" + MWCustomer +
                '}';
    }

}

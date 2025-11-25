package com.gmail.moeez.spring.ui.views.SwitchResponseCodes;

import com.gmail.moeez.spring.Backend.Models.SwitchRespCodes;
import com.vaadin.flow.data.binder.Binder;

public class SwitchResponseCodesFilters {
    private String displayNameFilter  = null;
    private SwitchRespCodes switchRespCodesFilter  = null;
    private String englishDescriptionFilter = null;
   // private String frenchDescriptionFilter = null;

    public Binder<SwitchResponseCodesFilters> binder = null;

    public SwitchResponseCodesFilters() {
        this.binder = new Binder<>();
    }

    public String getDisplayNameFilter() {
        return displayNameFilter;
    }

    public void setDisplayNameFilter(String displayNameFilter) {
        this.displayNameFilter = displayNameFilter;
    }

    public SwitchRespCodes getSwitchRespCodesFilter() {
        return switchRespCodesFilter;
    }

    public void setSwitchRespCodesFilter(SwitchRespCodes switchRespCodesFilter) {
        this.switchRespCodesFilter = switchRespCodesFilter;
    }

    public String getEnglishDescriptionFilter() {
        return englishDescriptionFilter;
    }

    public void setEnglishDescriptionFilter(String englishDescriptionFilter) {
        this.englishDescriptionFilter = englishDescriptionFilter;
    }

//    public String getFrenchDescriptionFilter() {
//        return frenchDescriptionFilter;
//    }
//
//    public void setFrenchDescriptionFilter(String frenchDescriptionFilter) {
//        this.frenchDescriptionFilter = frenchDescriptionFilter;
//    }

    public Binder<SwitchResponseCodesFilters> getBinder() {
        return binder;
    }

    public void setBinder(Binder<SwitchResponseCodesFilters> binder) {
        this.binder = binder;
    }

    @Override
    public String toString() {
        return "SwitchResponseCodesFilters{" +
                "displayName=" + getDisplayNameFilter() +
                "switchRespCodesFilter=" + switchRespCodesFilter +
                "englishDescription=" + getEnglishDescriptionFilter() +
//                "frenchDescription=" + getFrenchDescriptionFilter() +
                '}';
    }

}

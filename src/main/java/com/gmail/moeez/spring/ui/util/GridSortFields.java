package com.gmail.moeez.spring.ui.util;

public class GridSortFields {
    private String propertyName;
    private boolean descending;

    public GridSortFields() {
    }

    public GridSortFields(String propertyName, boolean descending) {
        this.propertyName = propertyName;
        this.descending = descending;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public boolean isDescending() {
        return descending;
    }

    public void setDescending(boolean descending) {
        this.descending = descending;
    }
}
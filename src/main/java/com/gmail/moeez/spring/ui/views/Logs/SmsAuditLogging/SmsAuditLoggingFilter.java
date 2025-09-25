package com.gmail.moeez.spring.ui.views.Logs.SmsAuditLogging;

import com.gmail.moeez.spring.services.EnumCaptions;
import com.gmail.moeez.spring.ui.views.Logs.SmsLogs.SmslogsFilter;
import com.vaadin.flow.data.binder.Binder;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Created by Huzaifa on 10/6/2022.
 */
public class SmsAuditLoggingFilter {

        private String mobileNumberFilter = null;
        private EnumCaptions.CustomerTypeEnum customerTypeEnumFilter = null;
        private String categoryFilter = null;

        private LocalDate sentDateFromFilter = null;
        private LocalTime sentTimeFromFilter = null;

        private LocalDate sentDateToFilter = null;
        private LocalTime sentTimeToFilter = null;

        private String sentFromDateTime;
        private String sentToDateTime;

        public Binder<SmsAuditLoggingFilter> binder = null;

        public SmsAuditLoggingFilter() {
            this.binder = new Binder<>();
        }

        public String getMobileNumberFilter() {
            return mobileNumberFilter;
        }

        public void setMobileNumberFilter(String mobileNumberFilter) {
            this.mobileNumberFilter = mobileNumberFilter;
        }

        public EnumCaptions.CustomerTypeEnum getCustomerTypeEnumFilter() {
            return customerTypeEnumFilter;
        }

        public void setCustomerTypeEnumFilter(EnumCaptions.CustomerTypeEnum customerTypeEnumFilter) {
            this.customerTypeEnumFilter = customerTypeEnumFilter;
        }

        public String getCategoryFilter() {
            return categoryFilter;
        }

        public void setCategoryFilter(String categoryFilter) {
            this.categoryFilter = categoryFilter;
        }

        public LocalDate getSentDateFromFilter() {
            return sentDateFromFilter;
        }

        public void setSentDateFromFilter(LocalDate sentDateFromFilter) {
            this.sentDateFromFilter = sentDateFromFilter;
        }

        public LocalTime getSentTimeFromFilter() {
            return sentTimeFromFilter;
        }

        public void setSentTimeFromFilter(LocalTime sentTimeFromFilter) {
            this.sentTimeFromFilter = sentTimeFromFilter;
        }

        public LocalDate getSentDateToFilter() {
            return sentDateToFilter;
        }

        public void setSentDateToFilter(LocalDate sentDateToFilter) {
            this.sentDateToFilter = sentDateToFilter;
        }

        public LocalTime getSentTimeToFilter() {
            return sentTimeToFilter;
        }

        public void setSentTimeToFilter(LocalTime sentTimeToFilter) {
            this.sentTimeToFilter = sentTimeToFilter;
        }

        public void setSentFromDateTime() {
            this.sentFromDateTime =
                    (this.sentDateFromFilter != null ? this.sentDateFromFilter.format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                            .concat(
                                    this.sentTimeFromFilter != null && !this.sentTimeFromFilter.equals("") ? this.sentTimeFromFilter.format(DateTimeFormatter.ofPattern("HHmmss")) : "000000"
                            ) : null);
        }

        public String getSentFromDateTime() {
            return sentFromDateTime;
        }

        public void setSentToDateTime() {
            this.sentToDateTime =
                    (this.sentDateToFilter != null ? this.sentDateToFilter.format(DateTimeFormatter.ofPattern("yyyyMMdd"))
                            .concat(
                                    this.sentTimeToFilter != null && !this.sentTimeToFilter.equals("") ? this.sentTimeToFilter.format(DateTimeFormatter.ofPattern("HHmmss")) : "235959"
                            ) : null);
        }

        public String getSentToDateTime() {
            return sentToDateTime;
        }


        public Binder<SmsAuditLoggingFilter> getBinder() {
            return binder;
        }

        public void setBinder(Binder<SmsAuditLoggingFilter> binder) {
            this.binder = binder;
        }

    @Override
    public String toString() {
        return "SmslogsFilter{" +
                "mobileNumber=" + mobileNumberFilter +
                ", customerType=" + customerTypeEnumFilter +
                ", category=" + categoryFilter +
                ", sentDateTimeFrom=" + sentFromDateTime +
                ", sentDateTimeTo=" + sentToDateTime +
                '}';
    }

}



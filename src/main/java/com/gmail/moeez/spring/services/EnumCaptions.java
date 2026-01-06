package com.gmail.moeez.spring.services;

import com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission.Access;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.util.css.lumo.BadgeColor;
import com.gmail.moeez.spring.ui.views.ActiveTransactionMonitoring.ActiveTransactionMonitoringListView;
import com.gmail.moeez.spring.ui.views.AdvertisementConfig.AdvertisementConfigListView;
import com.gmail.moeez.spring.ui.views.CustomerConfiguration.CustomerConfigListView;
import com.gmail.moeez.spring.ui.views.CustomerNotificationsConfig.CustomerNotificationsConfigListView;
import com.gmail.moeez.spring.ui.views.CustomerSendPin.CustomerSendPINHistoryList;
import com.gmail.moeez.spring.ui.views.DeviceBind.GlobalDeviceBindChecker.GlobalDeviceBindCheckerListView;
import com.gmail.moeez.spring.ui.views.GooglemapsCustomers.GooglemapsCustomersView;
//import com.gmail.moeez.spring.ui.views.Logs.EmailsLogs.EmailsLogsListView;
//import com.gmail.moeez.spring.ui.views.Logs.EmailOTPLogs.EmailOTPListView;
import com.gmail.moeez.spring.ui.views.Logs.MWCustDeviceBindLogs.DeviceBindLogsListView;
import com.gmail.moeez.spring.ui.views.Logs.MWCustDeviceLogs.DeviceLogsListView;
import com.gmail.moeez.spring.ui.views.Logs.NotificationsLogs.NotificationsLogsListView;
import com.gmail.moeez.spring.ui.views.Logs.SmsAuditLogging.SmsAuditLoggingListView;
import com.gmail.moeez.spring.ui.views.Logs.SmsLogs.SmsLogsListView;
import com.gmail.moeez.spring.ui.views.Logs.SmsOTPAuditLogging.SmsOTPAuditLoggingListView;
import com.gmail.moeez.spring.ui.views.Logs.SmsOTPLogs.SmsOTPListView;
//import com.gmail.moeez.spring.ui.views.MWCustDeviceBindConfiguration.MWCustDeviceBindConfigListView;
import com.gmail.moeez.spring.ui.views.MWCustDeviceBindConfiguration.MWCustDeviceBindConfigListView;
import com.gmail.moeez.spring.ui.views.MWCustomer.MWCustomerListView;
import com.gmail.moeez.spring.ui.views.MWCustomerActivityLogging.MWCustomerActivityLoggingListView;
import com.gmail.moeez.spring.ui.views.MWCustomerActivityLogout.MWCustomerActivityLogoutListView;
import com.gmail.moeez.spring.ui.views.MWCustomerDeviceHistory.MWCustomerDeviceHistoryListView;
import com.gmail.moeez.spring.ui.views.MWCustomerSession.MWCustomerSessionListView;
import com.gmail.moeez.spring.ui.views.DeviceBind.DeviceBindListView;
import com.gmail.moeez.spring.ui.views.DeviceBind.DeviceBindChecker.DeviceBindCheckerView;
import com.gmail.moeez.spring.ui.views.DeviceBind.DeviceDeleteChecker.DeviceDeleteCheckerView;
//import com.gmail.moeez.spring.ui.views.MWSessionConfiguration.SessionConfigListView;
import com.gmail.moeez.spring.ui.views.MWSessionConfiguration.SessionConfigListView;
import com.gmail.moeez.spring.ui.views.MerchantActivityLogout.MWMerchantActivityLogoutListView;
import com.gmail.moeez.spring.ui.views.Merchants.MWMerchant.MWMerchantsListView;
import com.gmail.moeez.spring.ui.views.Merchants.MWMerchantSession.MWMerchantsSessionListView;
import com.gmail.moeez.spring.ui.views.NotificationsConfig.NotificationsConfigListView;
import com.gmail.moeez.spring.ui.views.RequestForCancellation.RequestForCancellationListView;
import com.gmail.moeez.spring.ui.views.SDC.MWSDC.MWSDCListView;
import com.gmail.moeez.spring.ui.views.SDC.MWSDCSession.MWSDCSessionListView;
import com.gmail.moeez.spring.ui.views.SMSConfiguration.SMSConfigListView;
import com.gmail.moeez.spring.ui.views.SdcActivityLogout.SdcActivityLogoutListView;
import com.gmail.moeez.spring.ui.views.SecurityQuestions.CustomerSecurityQuestions.CustomerSecurityQuestionsListView;
import com.gmail.moeez.spring.ui.views.SecurityQuestions.SecurityQuestions.SecurityQuestionsListView;
import com.gmail.moeez.spring.ui.views.SwitchResponseCodes.SwitchResponseCodesListView;
import com.gmail.moeez.spring.ui.views.UserManagement.Roles.UserRolesListView;
import com.gmail.moeez.spring.ui.views.UserManagement.SecurityLogging.SecurityLoggingListView;
import com.gmail.moeez.spring.ui.views.UserManagement.Users.UsersListView;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.gmail.moeez.spring.ui.views.SystemConfiguration.SystemConfigurationListView;
import com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFtOutSafListView;
import com.gmail.moeez.spring.ui.views.PACSConfiguration.PACSConfigurationListView;
import  com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFTInTracker.RaastFTInTrackerListView;
import  com.gmail.moeez.spring.ui.views.RaastFtOutSaf.RaastFTOutTracker.RaastFTOutTrackerListView;
import com.gmail.moeez.spring.ui.views.RaastAccessToken.RaastAccessTokenListView;
import com.gmail.moeez.spring.ui.views.TransactionFieldRule.TransactionFieldRuleKeyListView;
import com.gmail.moeez.spring.ui.views.RaastRejectCode.RaastRejectCodeListView;
import com.gmail.moeez.spring.ui.views.RaastMessageLog.RaastMessageLogListView;
import com.gmail.moeez.spring.ui.views.DuplicateRequest.DuplicateRequestListView;
import java.util.*;

public class EnumCaptions {

    public enum ViewsEnum {

        /**
         * Security Questions Menu
         */
//        SecurityQuestionsView(VaadinIcon.QUESTION_CIRCLE, SecurityQuestionsListView.class,"main.SecurityQuestions", Access.VDN_SECURITY_QUESTIONS_LIST,"Security Questions"),
//        CustomerSecurityQuestionsView(VaadinIcon.QUESTION_CIRCLE_O, CustomerSecurityQuestionsListView.class,"main.CustomerSecurityQuestions", Access.VDN_CUSTOMER_SECURITY_QUESTIONS_LIST,"Customer Security Questions"),
//



        ///////////////////////// Samreen Koondhar Added on 29/09/2025 - Start  //////////////////////////////
        SystemConfigurationListView(VaadinIcon.COGS, SystemConfigurationListView.class, "main.SystemConfiguration", Access.VDN_SYSTEM_CONFIG_VIEW, "System Configuration List View"),
        PACSConfigurationListView(VaadinIcon.FILE_TEXT_O, PACSConfigurationListView.class, "main.PACSConfig", Access.VDN_PACS_CONFIG_LIST, "PACS Configuration List View"),
        RaastFtOutSafListView(VaadinIcon.LIST_UL, RaastFtOutSafListView.class, "main.RaastOutboundLog", Access.VDN_RAAST_SAF_OUT_VIEW, "Raast Inquiry Records"),
        RaastFTInTrackerListView(VaadinIcon.SEARCH, RaastFTInTrackerListView.class, "main.RaastInboundTracker", Access.VDN_RAAST_FT_IN_VIEW, "Raast Fund Transfer Inbound Tracker"),
        RaastFTOutTrackerListView(VaadinIcon.SEARCH, RaastFTOutTrackerListView.class, "main.RaastOutboundTracker", Access.VDN_RAAST_FT_OUT_VIEW, "Raast Fund Transfer Outbound Tracker"),
        RaastAccessTokenListView(VaadinIcon.KEY_O, RaastAccessTokenListView.class, "main.RaastAccessToken", Access.VDN_RAAST_ACCESS_TOKEN_VIEW, "Raast Access Token List View"),
        TransactionFieldRuleListView(VaadinIcon.SAFE, TransactionFieldRuleKeyListView.class, "main.Fraud.RealTimeFraudConfiguration.TransactionFieldRule", Access.VDN_USER_LIST, "TransactionFieldRuleListView"),
        RaastRejectCodeListView(VaadinIcon.LIST_UL, RaastRejectCodeListView.class, "main.RaastRejectCode", Access.VDN_SYSTEM_CONFIG_VIEW, "Raast Reject Code List View"),
        RaastMessageLogListView(VaadinIcon.LIST_UL, RaastMessageLogListView.class, "main.raastmessagelog", Access.VDN_RAAST_MESSAGE_LOG_VIEW,"Raast Reject Code List View"),
        DuplicateRequestListView(VaadinIcon.COPY, DuplicateRequestListView.class, "main.DuplicateRequest", Access.VDN_DUPLICATE_REQUEST_VIEW, "Duplicate Request List View"),
        ///////////////////////// Samreen Koondhar Added on 00/00/2025 - End  //////////////////////////////

        RequestForCancellationListView(VaadinIcon.COPY, RequestForCancellationListView.class, "main.RequestForCancellation", Access.VDN_REQUEST_FOR_CANCELLATION_VIEW, "Request For Cancellation List View"),

        //        Moeez Updated, Dated: August 27th 2021, Subject: VT-RAW-202108261
//        Customers(VaadinIcon.USER_CHECK,  MWCustomerListView.class ,"main.MWCustomer", Access.VDN_MW_CUSTOMER_LIST,"MWCustomer"),


        ///////////////////////// Babar Added on 14/9/2022 - Start  //////////////////////////////



        CustomersSession(VaadinIcon.USER, MWCustomerSessionListView.class ,"main.MWCustomerSession", Access.VDN_SMS_LOG_VIEW,"Customers Session"),

        //      Huzaifa Elahi Customer Device Session History 20/06/25
        CustomersDeviceHistory(VaadinIcon.USER, MWCustomerDeviceHistoryListView.class ,"main.MWCustomerDeviceHistory", Access.VDN_SMS_LOG_VIEW,"Customers Session"),
        //      Huzaifa Elahi Customer Device Session History 20/06/25

        ///////////////////////// Huzaifa Added on 15/5/2024 - Start  //////////////////////////////
//        DeviceBind(VaadinIcon.USER_CHECK,  DeviceBindListView.class ,"DeviceBind.Title", Access.VDN_DEVICE_BIND_LIST_VIEW,"Device Bind Maker"),
//        GlobalDeviceBind(VaadinIcon.USER_CHECK,  GlobalDeviceBindCheckerListView.class ,"DeviceBind.GlobalChecker", Access.VDN_GLOBAL_DEVICE_BIND_CHECKER,"Global Device Bind Checker"),
//        DeviceBindChecker(VaadinIcon.USER_CHECK,  DeviceBindCheckerView.class ,"DeviceBind.CheckerTitle", Access.VDN_DEVICE_BIND_CHECKER_VIEW,"Device Bind Checker"),
//        DeviceDeleteChecker(VaadinIcon.USER_CHECK,  DeviceDeleteCheckerView.class ,"DeviceBind.DeleteTitle", Access.VDN_DEVICE_BIND_DELETE_VIEW,"Device Delete"),

        //////////////////////////// Babar Added on 14/9/2022 - End  /////////////////////////////


        ///////////////////////// Babar Added on 16/9/2022 - Start  //////////////////////////////


        CustomersActivityLogging(VaadinIcon.USER, MWCustomerActivityLoggingListView.class ,"main.MWCustomerActivityLogging", Access.VDN_SMS_LOG_VIEW,"Customer Activity Logging"),

        ///////////////////////// Babar Added on 16/9/2022 - End  //////////////////////////////


        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////


        CustomersActivityLogout(VaadinIcon.USER, MWCustomerActivityLogoutListView.class ,"main.MWCustomerActivityLogout", Access.VDN_SMS_LOG_VIEW,"Customer Activity Logout"),

        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////


//        Merchants(VaadinIcon.SHOP, MWMerchantsListView.class ,"main.MWMerchant", Access.VDN_MW_MERCHANT_LIST,"MWMerchant"),

        MerchantsSession(VaadinIcon.REFRESH, MWMerchantsSessionListView.class ,"main.MWMerchantSession", Access.VDN_SMS_LOG_VIEW,"MWMerchantSession"),


        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////

        MerchantsActivityLogout(VaadinIcon.USER, MWMerchantActivityLogoutListView.class ,"main.MerchantActivityLogout", Access.VDN_SMS_LOG_VIEW,"Customer Activity Logout"),

        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////

        SDC(VaadinIcon.MONEY_DEPOSIT, MWSDCListView.class ,"main.SDC", Access.VDN_SMS_LOG_VIEW,"MWSDC"),
        SDCSession(VaadinIcon.ARROW_UP, MWSDCSessionListView.class ,"main.MWSDCSession", Access.VDN_SMS_LOG_VIEW,"MWSDCSession"),

        ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////


        SDCActivityLogout(VaadinIcon.ARROW_UP, SdcActivityLogoutListView.class ,"main.MWSDCLogout", Access.VDN_SMS_LOG_VIEW,"SDCActivityLogout"),


        ///////////////////////// Babar Added on 19/9/2022 - End  //////////////////////////////

     //   AGENT(VaadinIcon.ACADEMY_CAP, AgentListView.class ,"main.Agent", Access.VDN_MW_AGENT_LIST,"MWAgent"),
     //   AGENTSESSION(VaadinIcon.REFRESH, AgentSessionListView.class ,"main.AgentSession", Access.VDN_MW_AGENT_SESSION_LIST,"AgentSession"),

        UsersListView(VaadinIcon.USERS, UsersListView.class,"main.Users", Access.VDN_USER_LIST,"Users"),
        RoleManagementListView(VaadinIcon.USER_CARD,  UserRolesListView.class ,"main.Roles",Access.VDN_USER_ROLE_LIST, "Roles"),
        SecurityLoggingListView(VaadinIcon.USER_HEART,  SecurityLoggingListView.class ,"main.SecurityLogging", Access.VDN_SECURITY_LOGGING_LIST, "Security Logging"),

//        SendCustomerPIN(VaadinIcon.SHOP, CustomerSendPINHistoryList.class ,"main.SendCustomerPin", Access.VDN_CUSTOMER_SEND_PIN_HISTORY_LIST,"SendCustomerPin"),

        ///// Logs Menu ////

        SMSOTPLOGSLISTVIEW(VaadinIcon.SHOP, SmsOTPListView.class ,"main.SMSOTPLOGS", Access.VDN_SMS_OTP_LOG_LIST,"SmsOTPLogs"),
        SMSOTPAUDITLOGGINGLISTVIEW(VaadinIcon.SHOP, SmsOTPAuditLoggingListView.class ,"main.SMSOTPAUDITLOGGING", Access.VDN_SMS_OTP_AUDIT_LOGGING_LIST,"SmsOTPAuditLogging"),

        SMSLogsListView(VaadinIcon.WORKPLACE, SmsLogsListView.class ,"main.SMSLOGS", Access.VDN_SMS_LOG_LIST,"SmsLogs"),
        SMSAuditLoggingListView(VaadinIcon.WORKPLACE, SmsAuditLoggingListView.class ,"main.SMSAUDITLOGGING", Access.VDN_SMS_AUDIT_LOGGING_LIST,"SmsAuditLogging"),

        NotificationsLogsListView(VaadinIcon.CHECK_SQUARE, NotificationsLogsListView.class ,"main.NotificationsLogs", Access.VDN_NOTIFICATION_LOG_LIST,"NotificationsLogs"),
        NotificationsAuditLoggingListView(VaadinIcon.CHECK_SQUARE, com.gmail.moeez.spring.ui.views.Logs.NotificationsAuditLogging.NotificationsAuditLoggingListView.class ,"main.NotificationsAuditLogging", Access.VDN_NOTIFICATION_AUDIT_LOGGING_LIST,"NotificationsAuditLogging"),

        CustomerNoficationsConfigListView(VaadinIcon.CUBE, CustomerNotificationsConfigListView.class ,"main.CustomerNotificationsConfig", Access.VDN_CUSTOMER_NOTIFICATIONS_CONFIG_LIST,"CustomerNotificationsConfig"),
//        fatima
//        CustDeviceBindLogsListView(VaadinIcon.SHOP, DeviceBindLogsListView.class ,"main.DeviceBindLogs", Access.VDN_MW_CUST_DEVICE_BIND_LOG_LIST,"MWCustDeviceBindLogs"),
//
        CustDeviceLogsListView(VaadinIcon.SHOP, DeviceLogsListView.class ,"main.DeviceLogs", Access.VDN_MW_CUST_DEVICE_LOG,"MWCustDeviceLogs"),

        ///////////////////////// Hritik Added on 14-JUNE-20223 - Start ////////////////////////
        EmailsConfigListView(VaadinIcon.CUBE, com.gmail.moeez.spring.ui.views.EmailsConfig.EmailsConfigListView.class ,"main.EmailsConfig", Access.VDN_CUSTOMER_EMAILS_CONFIG_LIST,"EmailsConfig"),
        ///////////////////////// Hritik Added on 14-JUNE-20223 - End ////////////////////////
        EmailsSettingListView(VaadinIcon.CUBE, com.gmail.moeez.spring.ui.views.Settings.EmailsSettingListView.class ,"main.EmailsSetting", Access.VDN_CUSTOMER_EMAILS_CONFIG_LIST,"EmailsConfig"),

//        fatima

        NotificationsConfigListView(VaadinIcon.GLOBE, NotificationsConfigListView.class ,"main.NotificationsConfig", Access.VDN_NOTIFICATION_CONFIG_LIST,"NotificationsConfig"),
        SmsConfigurationListView(VaadinIcon.ENVELOPE, SMSConfigListView.class ,"main.SmsConfig", Access.VDN_SMS_CONFIG_LIST,"SmsConfig"),
        ///////////////////////// Fatima Added on 20/6/25 - End ////////////////////////

        CustomerConfigurationListView(VaadinIcon.ENVELOPE, CustomerConfigListView.class ,"main.CustomerConfig", Access.VDN_CUSTOMER_CONFIG_LIST,"CustomerConfig"),
        SessionConfigurationListView(VaadinIcon.ENVELOPE, SessionConfigListView.class ,"main.SessionConfig", Access.VDN_SESSION_CONFIG_LIST,"SessionConfig"),

//        CustDeviceBindConfigurationListView(VaadinIcon.ENVELOPE, MWCustDeviceBindConfigListView.class ,"main.deviceBindConfig", Access.VDN_MW_CUST_DEVICE_BIND_CONFIG_LIST,"DeviceBindConfig"),
//        ///////////////////////// Fatima Added on 20/6/25 - End ////////////////////////

        AdvertismentConfigListView(VaadinIcon.CLIPBOARD, AdvertisementConfigListView.class ,"main.AdvertisementConfig", Access.VDN_ADVERTISEMENT_CONFIG_LIST,"AdvertisementConfig"),

        SwitchResponseCodesListView(VaadinIcon.REPLY, SwitchResponseCodesListView.class ,"main.SwitchResponseCodes", Access.VDN_SWITCH_RESPONSE_CODES_LIST,"SwitchResponseCodes"),

        TransactionLogListView(VaadinIcon.BOOK,  com.gmail.moeez.spring.ui.views.TransactionLogging.TransactionLogListView.class ,"main.TransactionLog", Access.VDN_TRANSACTION_LOG_LIST,"TransactionLog"),
        ActiveTransactionLogListView(VaadinIcon.INSTITUTION,  ActiveTransactionMonitoringListView.class ,"main.ActiveTransactions", Access.VDN_ACTIVETRANSACTION_LOG_LIST,"ActiveTransactionLog"),
        /// ///////////////// Compliance Log Added by Samreen Koondhar on 8/10/2025//////////////////////////////
        ComplianceLogListView(VaadinIcon.CLIPBOARD_TEXT, com.gmail.moeez.spring.ui.views.ComplianceLog.ComplianceLogListView.class, "main.ComplianceLog", Access.VDN_COMPLIANCE_LOG_LIST, "ComplianceLog"), // <-- Yeh naya item add ho gaya hai
//        GoogleMapsCustomersView(VaadinIcon.BOOK,  GooglemapsCustomersView.class ,"main.CustomersMaps", Access.VDN_APPUSERS_GOOGLEMAPS_LIST,"GooglemapsCustomers"),

        ///////////////////////// Babar Added on 26/9/2022 - Start  //////////////////////////////

        ChannelConfigurationListView(VaadinIcon.GLOBE_WIRE, com.gmail.moeez.spring.ui.views.ChannelConfiguration.ChannelConfigurationListView.class, "main.ChannelConfiguration", Access.VDN_CHANNELS_CONFIGURATION_LIST, "ChannelConfiguration"),

        ///////////////////////// Babar Added on 26/9/2022 - End  //////////////////////////////

        ///////////////////////// Huzaifa Added on 9/29/20222 - Start ////////////////////////

        ChannelConfigurationLoginListView(VaadinIcon.GLOBE_WIRE, com.gmail.moeez.spring.ui.views.ChannelConfigurationLogin.ChannelConfigurationLoginListView.class, "main.ChannelConfigurationLogin", Access.VDN_SMS_LOG_VIEW, "ChannelConfigurationLogin"),

        ///////////////////////// Huzaifa Added on 9/29/20222 - End ////////////////////////


        //////   Default is Home  ///////

        Home(VaadinIcon.QUESTION_CIRCLE, com.gmail.moeez.spring.ui.views.Home.class, "main.HomePage", null,"HomePage");

        private static final Map<Class, ViewsEnum> BY_KEY = new HashMap<>();
        private static final List<ViewsEnum> VIEWS_ENUMS ;

        static {
            for (ViewsEnum trueFalseEnum: values()) {
                BY_KEY.put(trueFalseEnum.key, trueFalseEnum);
            }
            VIEWS_ENUMS = new ArrayList<ViewsEnum>(EnumSet.allOf(ViewsEnum.class));

        }

        private VaadinIcon icon;
        private Class key;
        private String Title;
        private Access access;
        private String desc;

        ViewsEnum(VaadinIcon icon, Class key, String Title, Access access, String desc) {
            this.icon = icon;
            this.key = key;
            this.Title = Title;
            this.access = access;
            this.desc = desc;
        }


        public VaadinIcon getIcon() {
            return icon;
        }

        public Class getKey() {
            return key;
        }

        public String getTitle() {
            return Title;
        }

        public String getDesc() {
            return desc;
        }

        public Access getAccess() {
            return access;
        }

        public static ViewsEnum valueOfKey(Class key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, ViewsEnum.Home);
        }

        public static List<ViewsEnum> listOfValues() {
            return VIEWS_ENUMS;
        }
    }

    public enum TrueFalseEnum {
        TRUE(VaadinIcon.CLIPBOARD_CROSS, true, "TrueFalseEnum.TRUE", "True", BadgeColor.SUCCESS_PRIMARY),
        FALSE(VaadinIcon.CLIPBOARD_CROSS, false, "TrueFalseEnum.FALSE", "False", BadgeColor.ERROR_PRIMARY),
        DEFAULT(VaadinIcon.QUESTION_CIRCLE, null, "main.Unmapped", "The value is unmapped", BadgeColor.ERROR);

        private static final Map<Boolean, TrueFalseEnum> BY_KEY = new HashMap<>();
        private static final List<TrueFalseEnum> TRUE_FALSE_ENUMS;

        static {
            for (TrueFalseEnum trueFalseEnum : values()) {
                BY_KEY.put(trueFalseEnum.key, trueFalseEnum);
            }
            TRUE_FALSE_ENUMS = new ArrayList<TrueFalseEnum>(EnumSet.allOf(TrueFalseEnum.class));

        }


        private VaadinIcon icon;
        private Boolean key;
        private String name;
        private String desc;
        private BadgeColor theme;

        TrueFalseEnum(VaadinIcon icon, Boolean key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case TRUE:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case FALSE:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public Boolean getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static TrueFalseEnum valueOfKey(Boolean key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, TrueFalseEnum.DEFAULT);
        }

        public static List<TrueFalseEnum> listOfValues() {
            return TRUE_FALSE_ENUMS;
        }
    }


    public enum CreditDebitEnum {
        CREDIT(VaadinIcon.CLIPBOARD_CROSS, "Credit", "CreditDebitEnum.CREDIT", "Credit", BadgeColor.SUCCESS_PRIMARY),
        DEBIT(VaadinIcon.CLIPBOARD_CROSS, "Debit", "CreditDebitEnum.DEBIT", "Debit", BadgeColor.CONTRAST_PRIMARY),
        DEFAULT(VaadinIcon.QUESTION_CIRCLE, "", "main.Unmapped", "The value is unmapped", BadgeColor.ERROR);

        private static final Map<String, CreditDebitEnum> BY_KEY = new HashMap<>();
        private static final List<CreditDebitEnum> CREDIT_DEBIT_ENUM;

        static {
            for (CreditDebitEnum trueFalseEnum : values()) {
                BY_KEY.put(trueFalseEnum.key, trueFalseEnum);
            }
            CREDIT_DEBIT_ENUM = new ArrayList<CreditDebitEnum>(EnumSet.allOf(CreditDebitEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        CreditDebitEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case CREDIT:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case DEBIT:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static CreditDebitEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, CreditDebitEnum.DEFAULT);
        }

        public static List<CreditDebitEnum> listOfValues() {
            return CREDIT_DEBIT_ENUM;
        }
    }


    public enum TransactionStatusEnum {
        ALL("ALL", "TransactionStatusEnum.ALL"),
        CONFIRMED("APPROVED", "TransactionStatusEnum.CONFIRMED"),
        FAILED("FAILED", "TransactionStatusEnum.FAILED");

        private String id;
        private String value;

        TransactionStatusEnum(String id, String value) {
            this.id = id;
            this.value = value;
        }

        public String getId() {
            return id;
        }

        public String getValue() {
            return value;
        }
    }


    //Response Code
    public enum TransactionResponseCodeEnum {
        APPROVED(VaadinIcon.CHECK, "00", "ResponseCode.APPROVED", "Approved", BadgeColor.SUCCESS),
        LIMIT_EXCEEDED(VaadinIcon.ARROW_UP, "01", "ResponseCode.LIMIT_EXCEEDED", "Limit Exceeded", BadgeColor.ERROR),
        INVALID_ACCOUNT(VaadinIcon.ARROW_UP, "02", "ResponseCode.INVALID_ACCOUNT", "Invalid Account", BadgeColor.ERROR),
        ACCOUNT_INACTIVE(VaadinIcon.ARROW_UP, "03", "ResponseCode.ACCOUNT_INACTIVE", "Account Inactive", BadgeColor.ERROR),
        LOW_BALANCE(VaadinIcon.ARROW_UP, "04", "ResponseCode.LOW_BALANCE", "Low Balance", BadgeColor.ERROR),
        INVALID_CARD(VaadinIcon.ARROW_UP, "05", "ResponseCode.INVALID_CARD", "Invalid Card", BadgeColor.ERROR),
        INVALID_IMD(VaadinIcon.ARROW_UP, "06", "ResponseCode.INVALID_IMD", "Invalid IMD", BadgeColor.ERROR),
        INVALID_CARD_DATA(VaadinIcon.ARROW_UP, "07", "ResponseCode.INVALID_CARD_DATA", "Invalid Card Data", BadgeColor.ERROR),
        INVALID_CARD_RECORD(VaadinIcon.ARROW_UP, "08", "ResponseCode.INVALID_CARD_RECORD", "Invalid Card Record", BadgeColor.ERROR),
        FIELD_ERROR(VaadinIcon.ARROW_UP, "09", "ResponseCode.FIELD_ERROR", "Field Error", BadgeColor.ERROR),
        DUPLICATE_TRANSACTION(VaadinIcon.ARROW_UP, "10", "ResponseCode.DUPLICATE_TRANSACTION", "Duplicate Transaction", BadgeColor.ERROR),
        BAD_TRANSACTION_CODE(VaadinIcon.ARROW_UP, "11", "ResponseCode.BAD_TRANSACTION_CODE", "Bad Transaction Code", BadgeColor.ERROR),
        INVALID_CARD_STATUS(VaadinIcon.ARROW_UP, "12", "ResponseCode.INVALID_CARD_STATUS", "Invalid Card Status", BadgeColor.ERROR),
        INTERNAL_DATABASE_ERROR(VaadinIcon.ARROW_UP, "13", "ResponseCode.INTERNAL_DATABASE_ERROR", "Internal Database Error", BadgeColor.ERROR),
        WARM_CARD(VaadinIcon.ARROW_UP, "14", "ResponseCode.WARM_CARD", "Warm Card", BadgeColor.ERROR),
        HOT_CARD(VaadinIcon.ARROW_UP, "15", "ResponseCode.HOT_CARD", "Hot Card", BadgeColor.ERROR),
        BAD_CARD_STATUS(VaadinIcon.ARROW_UP, "16", "ResponseCode.BAD_CARD_STATUS", "Bad Card Status", BadgeColor.ERROR),
        UNKNOWN_AUTH_MODE(VaadinIcon.ARROW_UP, "17", "ResponseCode.UNKNOWN_AUTH_MODE", "Unknown Auth Mode", BadgeColor.ERROR),
        INVALID_TRANSATION_DATE(VaadinIcon.ARROW_UP, "18", "ResponseCode.INVALID_TRANSATION_DATE", "Invalid Transaction Date", BadgeColor.ERROR),
        INVALID_CURRENCY_CODE(VaadinIcon.ARROW_UP, "19", "ResponseCode.INVALID_CURRENCY_CODE", "Invalid Currency Code", BadgeColor.ERROR),

        NO_TRANSACTION_ON_IMD(VaadinIcon.ARROW_UP, "20", "ResponseCode.NO_TRANSACTION_ON_IMD", "No Transaction On IMD", BadgeColor.ERROR),
        NO_TRANSACTION_ON_ACCOUNT(VaadinIcon.ARROW_UP, "21", "ResponseCode.NO_TRANSACTION_ON_ACCOUNT", "No Transaction On Account", BadgeColor.ERROR),
        BAD_CARD_CYCLE_DATE(VaadinIcon.ARROW_UP, "22", "ResponseCode.BAD_CARD_CYCLE_DATE", "Bad Card Cycle Date", BadgeColor.ERROR),
        BAD_CARD_CYCLE_LENGTH(VaadinIcon.ARROW_UP, "23", "ResponseCode.BAD_CARD_CYCLE_LENGTH", "Bad Card Cycle Length", BadgeColor.ERROR),
        BAD_PIN(VaadinIcon.ARROW_UP, "24", "ResponseCode.BAD_PIN", "Bad PIN", BadgeColor.ERROR),
        CARD_EXPIRED(VaadinIcon.ARROW_UP, "25", "ResponseCode.CARD_EXPIRED", "Card Expired", BadgeColor.ERROR),
        ACCESS_TOKEN_EXPIRED_MISSING(VaadinIcon.ARROW_UP, "26", "ResponseCode.ACCESS_TOKEN_EXPIRED_MISSING", "Access Token Expired/Missing", BadgeColor.ERROR),
        DUPLICATE_CUSTOMER(VaadinIcon.ARROW_UP, "27", "ResponseCode.DUPLICATE_CUSTOMER", "Duplicate Customer", BadgeColor.ERROR),
        NO_ACCOUNTS_LINKED(VaadinIcon.ARROW_UP, "28", "ResponseCode.NO_ACCOUNTS_LINKED", "No Account Linked", BadgeColor.ERROR),
        INTERNAL_ERROR_29(VaadinIcon.ARROW_UP, "29", "ResponseCode.INTERNAL_ERROR_29", "Internal Error 29", BadgeColor.ERROR),
        ORIGINAL_TRANSACTION_NOT_FOUND(VaadinIcon.ARROW_UP, "30", "ResponseCode.ORIGINAL_TRANSACTION_NOT_FOUND", "Original Transaction Not Found", BadgeColor.ERROR),

        WALLET_IN_PROVISIONAL_STATE(VaadinIcon.ARROW_UP, "31", "ResponseCode.WALLET_IN_PROVISIONAL_STATE", "WalletGeneralLedger in Provisional State", BadgeColor.ERROR),
        MERCHANT_INACTIVE(VaadinIcon.ARROW_UP, "32", "ResponseCode.MERCHANT_INACTIVE", "Merchant Inactive", BadgeColor.ERROR),
        DUPLICATE_LINKED_ACCOUNT(VaadinIcon.ARROW_UP, "33", "ResponseCode.DUPLICATE_LINKED_ACCOUNT", "Duplicate Linked Account", BadgeColor.ERROR),
        ORIGINAL_NOT_AUTHORIZED(VaadinIcon.ARROW_UP, "34", "ResponseCode.ORIGINAL_NOT_AUTHORIZED", "Original Not Authorized", BadgeColor.ERROR),

        //        ORIGINAL_ALREADY_REVERSED(VaadinIcon.ARROW_UP,  "35","Original already reversed","Original already reversed", BadgeColor.ERROR),
        REFUND(VaadinIcon.ARROW_UP, "35", "ResponseCode.REFUND", "Refunded Transaction", BadgeColor.ERROR),

        ACQUIRER_REVERSAL(VaadinIcon.ARROW_UP, "36", "ResponseCode.ACQUIRER_REVERSAL", "Acquirer Reversal", BadgeColor.ERROR),
        INVALID_REPLACEMENT_AMOUNT(VaadinIcon.ARROW_UP, "37", "ResponseCode.INVALID_REPLACEMENT_AMOUNT", "Invalid Replacement Amount", BadgeColor.ERROR),
        TRANSACTION_CODE_MISMATCH(VaadinIcon.ARROW_UP, "38", "ResponseCode.TRANSACTION_CODE_MISMATCH", "Transaction Code Mismatch", BadgeColor.ERROR),
        BAD_TRANSACTION_TYPE(VaadinIcon.ARROW_UP, "39", "ResponseCode.BAD_TRANSACTION_TYPE", "Bad Transaction Type", BadgeColor.ERROR),
        SMS_GATEWAY_DOWN(VaadinIcon.ARROW_UP, "40", "ResponseCode.SMS_GATEWAY_DOWN", "Sms Gateway Down", BadgeColor.ERROR),
        EXPIRY_DATE_MISMATCH(VaadinIcon.ARROW_UP, "41", "ResponseCode.EXPIRY_DATE_MISMATCH", "Expiry Date Mismatch", BadgeColor.ERROR),
        ACQUIRER_ADJUSTMENT(VaadinIcon.ARROW_UP, "42", "ResponseCode.ACQUIRER_ADJUSTMENT", "Acquirer Adjustment", BadgeColor.ERROR),
        ACQUIRER_NACK(VaadinIcon.ARROW_UP, "43", "ResponseCode.ACQUIRER_NACK", "Acquirer Nack", BadgeColor.ERROR),
        ORIGINAL_ALREADY_NACKED(VaadinIcon.ARROW_UP, "44", "ResponseCode.ORIGINAL_ALREADY_NACKED", "Original Already Nacked", BadgeColor.ERROR),
        T2_DATA_MISMATCH(VaadinIcon.ARROW_UP, "45", "ResponseCode.T2_DATA_MISMATCH", "T2 Data Mismatch", BadgeColor.ERROR),
        UNABLE_TO_PROCESS(VaadinIcon.ARROW_UP, "46", "ResponseCode.UNABLE_TO_PROCESS", "Unable To Process", BadgeColor.ERROR),
        ERR_CURRENCY_CONVERSION(VaadinIcon.ARROW_UP, "47", "ResponseCode.ERR_CURRENCY_CONVERSION", "Err Currency Conversion", BadgeColor.ERROR),
        BAD_AMOUNT(VaadinIcon.ARROW_UP, "48", "ResponseCode.BAD_AMOUNT", "Bad Amount", BadgeColor.ERROR),
        INTERNAL_ERROR_49(VaadinIcon.ARROW_UP, "49", "ResponseCode.INTERNAL_ERROR_49", "Internal Error 49", BadgeColor.ERROR),
        HOST_STATUS_UNKNOWN(VaadinIcon.ARROW_UP, "50", "ResponseCode.HOST_STATUS_UNKNOWN", "Host Status Unknown", BadgeColor.ERROR),
        HOST_NOT_PROCESSING(VaadinIcon.ARROW_UP, "51", "ResponseCode.HOST_NOT_PROCESSING", "Host Not Processing", BadgeColor.ERROR),
        HOST_IN_STANDIN_MODE(VaadinIcon.ARROW_UP, "52", "ResponseCode.HOST_IN_STANDIN_MODE", "Host In Standin Mode", BadgeColor.ERROR),
        HOST_IN_BAL_DOWNLD_MODE(VaadinIcon.ARROW_UP, "53", "ResponseCode.HOST_IN_BAL_DOWNLD_MODE", "Host In Bal Downloadd Mode", BadgeColor.ERROR),

        SAF_TRANSMIT_MODE(VaadinIcon.ARROW_UP, "54", "ResponseCode.SAF_TRANSMIT_MODE", "SAF Transmit Mode", BadgeColor.ERROR),
        HOST_LINK_DOWN(VaadinIcon.ARROW_UP, "55", "ResponseCode.HOST_LINK_DOWN", "Host Link Down", BadgeColor.ERROR),


        SENT_TO_HOST(VaadinIcon.ARROW_UP, "56", "ResponseCode.SENT_TO_HOST", "Sent To Host", BadgeColor.ERROR),
        BANK_LINK_DOWN(VaadinIcon.ARROW_UP, "57", "ResponseCode.BANK_LINK_DOWN", "Bank Link Down", BadgeColor.ERROR),
        TRANSACTION_TIMEOUT(VaadinIcon.ARROW_UP, "58", "ResponseCode.TRANSACTION_TIMEOUT", "Transaction Timeout", BadgeColor.ERROR),
        HOST_REJECT(VaadinIcon.ARROW_UP, "59", "ResponseCode.HOST_REJECT", "Host Reject", BadgeColor.ERROR),
        PIN_RETRIES_EXHAUSTED(VaadinIcon.ARROW_UP, "60", "ResponseCode.PIN_RETRIES_EXHAUSTED", "PIN Retries Exhausted", BadgeColor.ERROR),
        TRANSACTION_REJECTED_SWITCH_TO_CONTACT_INTERFACE(VaadinIcon.ARROW_UP, "61", "ResponseCode.TRANSACTION_REJECTED_SWITCH_TO_CONTACT_INTERFACE", "Transaction Rejected Switch To Contact Interface", BadgeColor.ERROR),
        TRANSACTION_REJECTED_PERFORM_WITH_CARDHOLDER_AUTHENTICATION(VaadinIcon.ARROW_UP, "62", "ResponseCode.TRANSACTION_REJECTED_PERFORM_WITH_CARDHOLDER_AUTHENTICATION", "Transaction Rejected Perform With Cardholder Authentication", BadgeColor.ERROR),

        DESTINATION_NOT_FOUND(VaadinIcon.ARROW_UP, "63", "ResponseCode.DESTINATION_NOT_FOUND", "Destination Not Found", BadgeColor.ERROR),
        DESTINATION_NOT_REGISTERED(VaadinIcon.ARROW_UP, "64", "ResponseCode.DESTINATION_NOT_REGISTERED", "Destination Not Registered", BadgeColor.ERROR),
        CASH_TRANSACTION_NOT_ALLOWED(VaadinIcon.ARROW_UP, "65", "ResponseCode.CASH_TRANSACTION_NOT_ALLOWED", "Cash Transaction Not Allowed", BadgeColor.ERROR),
        NO_TRANSACTION_ALLOWED(VaadinIcon.ARROW_UP, "66", "ResponseCode.NO_TRANSACTION_ALLOWED", "No Transaction Allowed", BadgeColor.ERROR),
        INVALID_ACCOUNT_STATUS(VaadinIcon.ARROW_UP, "67", "ResponseCode.INVALID_ACCOUNT_STATUS", "Invalid Account Status", BadgeColor.ERROR),
        INVALID_TO_ACCOUNT(VaadinIcon.ARROW_UP, "68", "ResponseCode.INVALID_TO_ACCOUNT", "Invalid To Account", BadgeColor.ERROR),
        BAD_PIN_COMPARE(VaadinIcon.ARROW_UP, "69", "ResponseCode.BAD_PIN_COMPARE", "Bad Pin Compare", BadgeColor.ERROR),
        REFUSED_IMD(VaadinIcon.ARROW_UP, "70", "ResponseCode.REFUSED_IMD", "Refused Imd", BadgeColor.ERROR),
        NO_PROFILE_AVAILABLE(VaadinIcon.ARROW_UP, "71", "ResponseCode.NO_PROFILE_AVAILABLE", "No Profile Available", BadgeColor.ERROR),
        CURRENCY_NOT_ALLOWED(VaadinIcon.ARROW_UP, "72", "ResponseCode.CURRENCY_NOT_ALLOWED", "Currency Not Allowed", BadgeColor.ERROR),
        CHECK_DIGIT_FAILED(VaadinIcon.ARROW_UP, "73", "ResponseCode.CHECK_DIGIT_FAILED", "Check Digit Failed", BadgeColor.ERROR),
        TRANSACTION_SOURCE_NOT_ALLOWED(VaadinIcon.ARROW_UP, "74", "ResponseCode.TRANSACTION_SOURCE_NOT_ALLOWED", "Transaction Source Not Allowed", BadgeColor.ERROR),
        UNKNOWN_TRANSACTION_SOURCE(VaadinIcon.ARROW_UP, "75", "ResponseCode.UNKNOWN_TRANSACTION_SOURCE", "Unknown Transaction Source", BadgeColor.ERROR),
        MANUAL_ENTRY_NOT_ALLOWED(VaadinIcon.ARROW_UP, "76", "ResponseCode.MANUAL_ENTRY_NOT_ALLOWED", "Manual Entry Not Allowed", BadgeColor.ERROR),
        REFER_TO_ISSUER(VaadinIcon.ARROW_UP, "77", "ResponseCode.REFER_TO_ISSUER", "Refer To Issuer", BadgeColor.ERROR),
        INVALID_MERCHANT(VaadinIcon.ARROW_UP, "78", "ResponseCode.INVALID_MERCHANT", "Invalid Merchant", BadgeColor.ERROR),
        HONOUR_WITH_ID(VaadinIcon.ARROW_UP, "79", "ResponseCode.HONOUR_WITH_ID", "Honour With Id", BadgeColor.ERROR),
        MESSAGE_FORMAT_ERROR(VaadinIcon.ARROW_UP, "80", "ResponseCode.MESSAGE_FORMAT_ERROR", "Message Format Error", BadgeColor.ERROR),

        SECURITY_VIOLATION(VaadinIcon.ARROW_UP, "81", "ResponseCode.SECURITY_VIOLATION", "Security Violation", BadgeColor.ERROR),

        //        MAIL_ORDER_NOT_ALLOWED(VaadinIcon.ARROW_UP,  "82","Mail Order Not Allowed","Mail Order Not Allowed", BadgeColor.ERROR),
        CASH_OUT_REQUEST_MONEY_NOT_FOUND(VaadinIcon.ARROW_UP, "82", "ResponseCode.CASH_OUT_REQUEST_MONEY_NOT_FOUND", "Cash out request, Money not found", BadgeColor.ERROR),

        NO_COMMS_KEY(VaadinIcon.ARROW_UP, "83", "ResponseCode.NO_COMMS_KEY", "No Comms Key", BadgeColor.ERROR),
        NO_PIN_KEY(VaadinIcon.ARROW_UP, "84", "ResponseCode.NO_PIN_KEY", "No Pin Key", BadgeColor.ERROR),

        //        NO_DEC_TAB(VaadinIcon.ARROW_UP,  "85","No Dec Tab","No Dec Tab", BadgeColor.ERROR),
        BILL_COMPANY_NOT_FOUND(VaadinIcon.ARROW_UP, "85", "ResponseCode.BILL_COMPANY_NOT_FOUND", "Biller company not found", BadgeColor.ERROR),

        INCORRECT_PIN_LENGTH(VaadinIcon.ARROW_UP, "86", "ResponseCode.INCORRECT_PIN_LENGTH", "Incorrect Pin Length", BadgeColor.ERROR),
        CASH_RETRACT(VaadinIcon.ARROW_UP, "87", "ResponseCode.CASH_RETRACT", "Cash Retract", BadgeColor.ERROR),
        FAULTY_DISPENSE(VaadinIcon.ARROW_UP, "88", "ResponseCode.FAULTY_DISPENSE", "Faulty Dispense", BadgeColor.ERROR),
        SHORT_DISPENSE(VaadinIcon.ARROW_UP, "89", "ResponseCode.SHORT_DISPENSE", "Short Dispense", BadgeColor.ERROR),
        CUSTOMER_NOT_FOUND(VaadinIcon.ARROW_UP, "90", "ResponseCode.MERCHANT_NOT_FOUND", "Merchant Not Found", BadgeColor.ERROR),

        ISSUER_REVERSAL(VaadinIcon.ARROW_UP, "91", "ResponseCode.ISSUER_REVERSAL", "Issuer Reversal", BadgeColor.ERROR),
        ACCOUNT_LOCKED(VaadinIcon.ARROW_UP, "92", "ResponseCode.ACCOUNT_LOCKED", "Account Locked", BadgeColor.ERROR),
        CUSTOMER_RELATION_NOT_FOUND(VaadinIcon.ARROW_UP, "93", "ResponseCode.CUSTOMER_RELATION_NOT_FOUND", "Customer Relation Not Found", BadgeColor.ERROR),
        PERMISSION_DENIED(VaadinIcon.ARROW_UP, "94", "ResponseCode.PERMISSION_DENIED", "Permission Denied", BadgeColor.ERROR),
        TRANSACTION_REJECTED(VaadinIcon.ARROW_UP, "95", "ResponseCode.TRANSACTION_REJECTED", "Transaction Rejected", BadgeColor.ERROR),
        ORIGINAL_ALREADY_REJECTED(VaadinIcon.ARROW_UP, "96", "ResponseCode.ORIGINAL_ALREADY_REJECTED", "Original Already Rejected", BadgeColor.ERROR),
        BAD_EXPIRY_DATE(VaadinIcon.ARROW_UP, "97", "ResponseCode.BAD_EXPIRY_DATE", "Bad Expiry Date", BadgeColor.ERROR),
        ORIGINAL_AMOUNT_INCORRECT(VaadinIcon.ARROW_UP, "98", "ResponseCode.ORIGINAL_AMOUNT_INCORRECT", "Original Amount Incorrect", BadgeColor.ERROR),
        ORIGINAL_DATA_ELEMENT_MISMATCH(VaadinIcon.ARROW_UP, "99", "ResponseCode.ORIGINAL_DATA_ELEMENT_MISMATCH", "Original Data Element Mismatch", BadgeColor.ERROR),
        INVALID_COMPANY_CODE(VaadinIcon.ARROW_UP, "104", "ResponseCode.INVALID_COMPANY_CODE", "Invalid Company Code", BadgeColor.ERROR),
        MANDATORY_CHANGE_PIN(VaadinIcon.ARROW_UP, "101", "ResponseCode.MANDATORY_CHANGE_PIN", "Mandatory Change Pin", BadgeColor.ERROR),
        REFRENCE_NUMBER_IS_EXPIRE(VaadinIcon.ARROW_UP, "102", "ResponseCode.REFRENCE_NUMBER_IS_EXPIRE", "Refrence Number Is Expire", BadgeColor.ERROR),
        INCORRECT_ONLINE_REFNUMBER(VaadinIcon.ARROW_UP, "103", "ResponseCode.INCORRECT_ONLINE_REFNUMBER", "Incorrect Online Ref number", BadgeColor.ERROR),
        HOTCARD_NOT_APPROVED(VaadinIcon.ARROW_UP, "105", "ResponseCode.HOTCARD_NOT_APPROVED", "Hotcard Not Approved", BadgeColor.ERROR),
        RESTRICTED_MIN_WITHDRAWAL_AMOUNT(VaadinIcon.ARROW_UP, "161", "ResponseCode.RESTRICTED_MIN_WITHDRAWAL_AMOUNT", "Restricted Min Withdrawal Amount", BadgeColor.ERROR),


        //Raza Adding for NayaPay start
        ERROR_MOBILENUM(VaadinIcon.ARROW_UP, "E01", "ResponseCode.ERROR_MOBILENUM", "Error Mobile num", BadgeColor.ERROR),
        ERROR_CNIC(VaadinIcon.ARROW_UP, "E02", "ResponseCode.ERROR_CNIC", "Error Cnic", BadgeColor.ERROR),
        ERROR_CNIC_PIC(VaadinIcon.ARROW_UP, "E03", "ResponseCode.ERROR_CNIC_PIC", "Error Cnic Pic", BadgeColor.ERROR),
        ERROR_CUST_PIC(VaadinIcon.ARROW_UP, "E04", "ResponseCode.ERROR_CUST_PIC", "Error Cust Pic", BadgeColor.ERROR),
        ERROR_MOTHERNAME(VaadinIcon.ARROW_UP, "E05", "ResponseCode.ERROR_MOTHERNAME", "Error Mother name", BadgeColor.ERROR),
        ERROR_FATHERNAME(VaadinIcon.ARROW_UP, "E06", "ResponseCode.ERROR_FATHERNAME", "Error Father name", BadgeColor.ERROR),
        ERROR_DATEOFBIRTH(VaadinIcon.ARROW_UP, "E07", "ResponseCode.ERROR_DATEOFBIRTH", "Error Date of birth", BadgeColor.ERROR),
        ERROR_RAWBANKID(VaadinIcon.ARROW_UP, "E08", "ResponseCode.ERROR_RAWBANKID", "Error Nayapay id", BadgeColor.ERROR),
        ERROR_ACCOUNTNUM(VaadinIcon.ARROW_UP, "E09", "ResponseCode.ERROR_ACCOUNTNUM", "Error Account num", BadgeColor.ERROR),
        ERROR_ORIGPINDATA(VaadinIcon.ARROW_UP, "E10", "ResponseCode.ERROR_ORIGPINDATA", "Error Orig pin data", BadgeColor.ERROR),
        ERROR_NEWPINDATA(VaadinIcon.ARROW_UP, "E11", "ResponseCode.ERROR_NEWPINDATA", "Error New pin data", BadgeColor.ERROR),
        ERROR_BANKCODE(VaadinIcon.ARROW_UP, "E12", "ResponseCode.ERROR_BANKCODE", "Error Bank code", BadgeColor.ERROR),
        ERROR_BANKNAME(VaadinIcon.ARROW_UP, "E13", "ResponseCode.ERROR_BANKNAME", "Error Bank name", BadgeColor.ERROR),
        ERROR_OTP(VaadinIcon.ARROW_UP, "E14", "ResponseCode.ERROR_OTP", "Error Otp", BadgeColor.ERROR),
        ERROR_WALLETCURRENCY(VaadinIcon.ARROW_UP, "E15", "ResponseCode.ERROR_WALLETCURRENCY", "Error WalletGeneralLedger currency", BadgeColor.ERROR),
        ERROR_PINDATA(VaadinIcon.ARROW_UP, "E16", "ResponseCode.ERROR_PINDATA", "Error Pin data", BadgeColor.ERROR),
        ERROR_BIOMETRICDATA(VaadinIcon.ARROW_UP, "E17", "ResponseCode.ERROR_BIOMETRICDATA", "Error Biometric data", BadgeColor.ERROR),
        ERROR_BANKFORMDATA(VaadinIcon.ARROW_UP, "E18", "ResponseCode.ERROR_BANKFORMDATA", "Error Bank form data", BadgeColor.ERROR),
        ERROR_AMOUNT(VaadinIcon.ARROW_UP, "E19", "ResponseCode.ERROR_AMOUNT", "Error Amount", BadgeColor.ERROR),
        ERROR_WALLETACCOUNT(VaadinIcon.ARROW_UP, "E20", "ResponseCode.ERROR_WALLETACCOUNT", "Error WalletGeneralLedger account", BadgeColor.ERROR),
        ERROR_ACCOUNTCURRENCY(VaadinIcon.ARROW_UP, "E21", "ResponseCode.ERROR_ACCOUNTCURRENCY", "Error Account currency", BadgeColor.ERROR),
        ERROR_SRCCHARGES(VaadinIcon.ARROW_UP, "E22", "ResponseCode.ERROR_SRCCHARGES", "Error Src charges", BadgeColor.ERROR),
        ERROR_DESTCHARGES(VaadinIcon.ARROW_UP, "E23", "ResponseCode.ERROR_DESTCHARGES", "Error Dest  charges", BadgeColor.ERROR),
        ERROR_DESTWALLETACCOUNT(VaadinIcon.ARROW_UP, "E24", "ResponseCode.ERROR_DESTWALLETACCOUNT", "Error Dest WalletGeneralLedger Account", BadgeColor.ERROR),
        ERROR_DESTWALLETCURRENCY(VaadinIcon.ARROW_UP, "E25", "ResponseCode.ERROR_DESTWALLETCURRENCY", "Error Dest WalletGeneralLedger Currency", BadgeColor.ERROR),
        ERROR_GENERALERROR(VaadinIcon.ARROW_UP, "E26", "ResponseCode.ERROR_GENERALERROR", "Error General Error", BadgeColor.ERROR),
        ERROR_TXNREFNUM(VaadinIcon.ARROW_UP, "E27", "ResponseCode.ERROR_TXNREFNUM", "Error Txn Ref Num", BadgeColor.ERROR),
        ERROR_TRANSDATETIME(VaadinIcon.ARROW_UP, "E28", "ResponseCode.ERROR_TRANSDATETIME", "Error Trans Date Time", BadgeColor.ERROR),
        ERROR_DUPLICATECUSTOMER(VaadinIcon.ARROW_UP, "E29", "ResponseCode.ERROR_DUPLICATECUSTOMER", "Error Duplicate Customer", BadgeColor.ERROR),
        ERROR_INVALIDCNIC(VaadinIcon.ARROW_UP, "E30", "ResponseCode.ERROR_INVALIDCNIC", "Error Invalid Cnic", BadgeColor.ERROR),
        ERROR_INVALIDMOBILENUMBER(VaadinIcon.ARROW_UP, "E31", "ResponseCode.ERROR_INVALIDMOBILENUMBER", "Error Invalid Mobile Number", BadgeColor.ERROR),
        ERROR_UNKNOWN(VaadinIcon.ARROW_UP, "E32", "ResponseCode.ERROR_UNKNOWN", "Error Unknown", BadgeColor.ERROR),
        ERROR_CNICEXPIRY(VaadinIcon.ARROW_UP, "E33", "ResponseCode.ERROR_CNICEXPIRY", "Error Cnic Expiry", BadgeColor.ERROR),
        ERROR_PROVINCE(VaadinIcon.ARROW_UP, "E34", "ResponseCode.ERROR_PROVINCE", "Error Province", BadgeColor.ERROR),
        ERROR_PLACEOFBIRTH(VaadinIcon.ARROW_UP, "E35", "ResponseCode.ERROR_PLACEOFBIRTH", "Error Place of birth", BadgeColor.ERROR),
        ERROR_TELECOMPROVIDER(VaadinIcon.ARROW_UP, "E36", "ResponseCode.ERROR_TELECOMPROVIDER", "Error Telecom Provider", BadgeColor.ERROR),
        ERROR_DESTBANKCODE(VaadinIcon.ARROW_UP, "E37", "ResponseCode.ERROR_DESTBANKCODE", "Error Dest Bank Code", BadgeColor.ERROR),
        ERROR_DESTACCOUNT(VaadinIcon.ARROW_UP, "E38", "ResponseCode.ERROR_DESTACCOUNT", "Error Dest Account", BadgeColor.ERROR),
        ERROR_DESTACCOUNTCURRENCY(VaadinIcon.ARROW_UP, "E39", "ResponseCode.ERROR_DESTACCOUNTCURRENCY", "Error Dest Account Currency", BadgeColor.ERROR),
        ERROR_DESTCNIC(VaadinIcon.ARROW_UP, "E40", "ResponseCode.ERROR_DESTCNIC", "Error Dest Cnic", BadgeColor.ERROR),
        ERROR_CUSTOMERNAME(VaadinIcon.ARROW_UP, "E41", "ResponseCode.ERROR_CUSTOMERNAME", "Error Customer Name", BadgeColor.ERROR),
        ERROR_INVALIDRAWBANKID(VaadinIcon.ARROW_UP, "E42", "ResponseCode.ERROR_INVALIDRAWBANKID", "Error Invalid Rawbank Id", BadgeColor.ERROR),
        ERROR_INVALIDBANKCODE(VaadinIcon.ARROW_UP, "E43", "ResponseCode.ERROR_INVALIDBANKCODE", "Error Invalid Bank Code", BadgeColor.ERROR),
        ERROR_ORIGDATAELEMENT(VaadinIcon.ARROW_UP, "E44", "ResponseCode.ERROR_ORIGDATAELEMENT", "Error Orig Data Element", BadgeColor.ERROR),
        ERROR_ATMID(VaadinIcon.ARROW_UP, "E45", "ResponseCode.ERROR_ATMID", "Error Atm Id", BadgeColor.ERROR),
        ERROR_RESPCODE(VaadinIcon.ARROW_UP, "E46", "ResponseCode.ERROR_RESPCODE", "Error Resp Code", BadgeColor.ERROR),
        ERROR_COREBANKCODE(VaadinIcon.ARROW_UP, "E47", "ResponseCode.ERROR_COREBANKCODE", "Error Core Bank Code", BadgeColor.ERROR),
        ERROR_COREACCOUNT(VaadinIcon.ARROW_UP, "E48", "ResponseCode.ERROR_COREACCOUNT", "Error Core Account", BadgeColor.ERROR),
        ERROR_CORECURRENCY(VaadinIcon.ARROW_UP, "E49", "ResponseCode.ERROR_CORECURRENCY", "Error Core Currency", BadgeColor.ERROR),
        ERROR_CARDNUM(VaadinIcon.ARROW_UP, "E50", "ResponseCode.ERROR_CARDNUM", "Error Card Num", BadgeColor.ERROR),
        ERROR_CARDPIN(VaadinIcon.ARROW_UP, "E51", "ResponseCode.ERROR_CARDPIN", "Error Card Pin", BadgeColor.ERROR),
        ERROR_ENCRYPTDATA(VaadinIcon.ARROW_UP, "E52", "ResponseCode.ERROR_ENCRYPTDATA", "Error Encrypt Data", BadgeColor.ERROR),
        ERROR_ENABLEFLAG(VaadinIcon.ARROW_UP, "E53", "ResponseCode.ERROR_ENABLEFLAG", "Error Enable Flag", BadgeColor.ERROR),
        ERROR_INVALIDCOREACCOUNT(VaadinIcon.ARROW_UP, "E54", "ResponseCode.ERROR_INVALIDCOREACCOUNT", "Error Invalid Core Account", BadgeColor.ERROR),
        ERROR_INVALIDDESTRAWBANKID(VaadinIcon.ARROW_UP, "E55", "ResponseCode.ERROR_INVALIDDESTRAWBANKID", "Error Invalid Dest Nayapay Id", BadgeColor.ERROR),
        ERROR_INVALIDDESTBANKCODE(VaadinIcon.ARROW_UP, "E56", "ResponseCode.ERROR_INVALIDDESTBANKCODE", "Error Invalid Dest Bank Code", BadgeColor.ERROR),

        //Raza Adding for NayaPay Askari start
        ERROR_TOTALAMOUNT(VaadinIcon.ARROW_UP, "E57", "ResponseCode.ERROR_TOTALAMOUNT", "Error Total Amount", BadgeColor.ERROR),
        ERROR_BANKCHARGES(VaadinIcon.ARROW_UP, "E58", "ResponseCode.ERROR_BANKCHARGES", "Error Bank Charges", BadgeColor.ERROR),
        ERROR_BANKTAXAMOUNT(VaadinIcon.ARROW_UP, "E59", "ResponseCode.ERROR_BANKTAXAMOUNT", "Error Bank Tax Amount", BadgeColor.ERROR),
        ERROR_RAWBANKCHARGES(VaadinIcon.ARROW_UP, "E60", "ResponseCode.ERROR_RAWBANKCHARGES", "Error Rawbank Charges", BadgeColor.ERROR),
        ERROR_RAWBANKTAXAMOUNT(VaadinIcon.ARROW_UP, "E61", "ResponseCode.ERROR_RAWBANKTAXAMOUNT", "Error Nayapay Tax Amount", BadgeColor.ERROR),
        ERROR_DEPOSITAMOUNT(VaadinIcon.ARROW_UP, "E62", "ResponseCode.ERROR_DEPOSITAMOUNT", "Error Deposit Amount", BadgeColor.ERROR),
        ERROR_CREDITTXNREFNUM(VaadinIcon.ARROW_UP, "E63", "ResponseCode.ERROR_CREDITTXNREFNUM", "Error Credit Txn Ref Num", BadgeColor.ERROR),
        ERROR_CREDITTRNDATETIME(VaadinIcon.ARROW_UP, "E64", "ResponseCode.ERROR_CREDITTRNDATETIME", "Error Credit Trn Date Time", BadgeColor.ERROR),
        ERROR_BRANCHCODE(VaadinIcon.ARROW_UP, "E65", "ResponseCode.ERROR_BRANCHCODE", "Error Branch Code", BadgeColor.ERROR),
        ERROR_BRANCHNAME(VaadinIcon.ARROW_UP, "E66", "ResponseCode.ERROR_BRANCHNAME", "Error Branch Name", BadgeColor.ERROR),
        ERROR_DEPOSITSLIP(VaadinIcon.ARROW_UP, "E67", "ResponseCode.ERROR_DEPOSITSLIP", "Error Deposit Slip", BadgeColor.ERROR),
        ERROR_TELLERID(VaadinIcon.ARROW_UP, "E68", "ResponseCode.ERROR_TELLERID", "Error Teller Id", BadgeColor.ERROR),
        ERROR_CHEQUEISS_BANKCODE(VaadinIcon.ARROW_UP, "E69", "ResponseCode.ERROR_CHEQUEISS_BANKCODE", "Error Chequeiss Bank Code", BadgeColor.ERROR),
        ERROR_CHEQUEISS_BANKNAME(VaadinIcon.ARROW_UP, "E70", "ResponseCode.ERROR_CHEQUEISS_BANKNAME", "Error Chequeiss Bank Name", BadgeColor.ERROR),
        ERROR_CHEQUEISS_BRANCHNAME(VaadinIcon.ARROW_UP, "E71", "ResponseCode.ERROR_CHEQUEISS_BRANCHNAME", "Error Chequeiss Branch Name", BadgeColor.ERROR),
        ERROR_INSTRUMENTNUMBER(VaadinIcon.ARROW_UP, "E72", "ResponseCode.ERROR_INSTRUMENTNUMBER", "Error Instrument Number", BadgeColor.ERROR),
        ERROR_CHEQUEPIC(VaadinIcon.ARROW_UP, "E73", "ResponseCode.ERROR_CHEQUEPIC", "Error Cheque Pic", BadgeColor.ERROR),
        ERROR_CHEQUEBOUNCECODE(VaadinIcon.ARROW_UP, "E74", "ResponseCode.ERROR_CHEQUEBOUNCECODE", "Error Cheque Bounce Code", BadgeColor.ERROR),
        ERROR_CHEQUEBOUNCEDESC(VaadinIcon.ARROW_UP, "E75", "ResponseCode.ERROR_CHEQUEBOUNCEDESC", "Error Cheque Bounce Desc", BadgeColor.ERROR),
        ERROR_ETACHEQUECLEARING(VaadinIcon.ARROW_UP, "E76", "ResponseCode.ERROR_ETACHEQUECLEARING", "Error Eta Cheque Clearing", BadgeColor.ERROR),
        ERROR_CHEQUETRANSDATETIME(VaadinIcon.ARROW_UP, "E77", "ResponseCode.ERROR_CHEQUETRANSDATETIME", "Error Cheque Trans Date Time", BadgeColor.ERROR),
        ERROR_PRINCIPALAMOUNT(VaadinIcon.ARROW_UP, "E78", "ResponseCode.ERROR_PRINCIPALAMOUNT", "Error Principal Amount", BadgeColor.ERROR),
        ERROR_TRANCURRENCY(VaadinIcon.ARROW_UP, "E79", "ResponseCode.ERROR_TRANCURRENCY", "Error Tran Currency", BadgeColor.ERROR),
        //Raza Adding for NayaPay Askari end

        ERROR_MERCHANTID(VaadinIcon.ARROW_UP, "E80", "ResponseCode.ERROR_MERCHANTID", "Error Merchant Id", BadgeColor.ERROR),
        ERROR_MERCHANTCATLIST(VaadinIcon.ARROW_UP, "E81", "ResponseCode.ERROR_MERCHANTCATLIST", "Error Merchant Cat List", BadgeColor.ERROR),
        ERROR_MERCHANTLIST(VaadinIcon.ARROW_UP, "E82", "ResponseCode.ERROR_MERCHANTLIST", "Error Merchant List", BadgeColor.ERROR),
        ERROR_DAILYLIMIT(VaadinIcon.ARROW_UP, "E83", "ResponseCode.ERROR_DAILYLIMIT", "Error Daily Limit", BadgeColor.ERROR),
        ERROR_MONTHLYLIMIT(VaadinIcon.ARROW_UP, "E84", "ResponseCode.ERROR_MONTHLYLIMIT", "Error Monthly Limit", BadgeColor.ERROR),
        ERROR_YEARLYLIMIT(VaadinIcon.ARROW_UP, "E85", "ResponseCode.ERROR_YEARLYLIMIT", "Error Yearly Limit", BadgeColor.ERROR),
        ERROR_MERCHANTNOFOUND(VaadinIcon.ARROW_UP, "E86", "ResponseCode.ERROR_MERCHANTNOFOUND", "Error Merchant No Found", BadgeColor.ERROR),
        ERROR_MERCHANTLISTNOFOUND(VaadinIcon.ARROW_UP, "E87", "ResponseCode.ERROR_MERCHANTLISTNOFOUND", "Error Merchant List No Found", BadgeColor.ERROR),
        ERROR_MERCHANTCATLISTNOFOUND(VaadinIcon.ARROW_UP, "E88", "ResponseCode.ERROR_MERCHANTCATLISTNOFOUND", "Error Merchant Cat List No Found", BadgeColor.ERROR),
        ERROR_FRAUDPROFILENOTFOUND(VaadinIcon.ARROW_UP, "E89", "ResponseCode.ERROR_FRAUDPROFILENOTFOUND", "Error Fraud Profile Not Found", BadgeColor.ERROR),
        ERROR_CHANNELID(VaadinIcon.ARROW_UP, "E90", "ResponseCode.ERROR_CHANNELID", "Error ChannelParams Id", BadgeColor.ERROR),
        ERROR_ALLOWEDFLAG(VaadinIcon.ARROW_UP, "E91", "ResponseCode.ERROR_ALLOWEDFLAG", "Error Allowed Flag", BadgeColor.ERROR),
        ERROR_DELETETYPE(VaadinIcon.ARROW_UP, "E92", "ResponseCode.ERROR_DELETETYPE", "Error Delete Type", BadgeColor.ERROR),
        ERROR_COMMENTS(VaadinIcon.ARROW_UP, "E93", "ResponseCode.ERROR_COMMENTS", "Error Comments", BadgeColor.ERROR),
        ERROR_USERID(VaadinIcon.ARROW_UP, "E94", "ResponseCode.ERROR_USERID", "Error User Id", BadgeColor.ERROR),
        ERROR_STAN(VaadinIcon.ARROW_UP, "E95", "ResponseCode.ERROR_STAN", "Error Stan", BadgeColor.ERROR),
        ERROR_RRN(VaadinIcon.ARROW_UP, "E96", "ResponseCode.ERROR_RRN", "Error Rrn", BadgeColor.ERROR),
        ERROR_ACCTID(VaadinIcon.ARROW_UP, "E97", "ResponseCode.ERROR_ACCTID", "Error Acct Id", BadgeColor.ERROR),
        ERROR_ACCTALIAS(VaadinIcon.ARROW_UP, "E98", "ResponseCode.ERROR_ACCTALIAS", "Error Acct Alias", BadgeColor.ERROR),
        ERROR_PRIMARY(VaadinIcon.ARROW_UP, "E99", "ResponseCode.ERROR_PRIMARY", "Error Primary", BadgeColor.ERROR),
        ERROR_ACCTBALANCE(VaadinIcon.ARROW_UP, "E100", "ResponseCode.ERROR_ACCTBALANCE", "Error Acct Balance", BadgeColor.ERROR),
        ERROR_ACCTLIMIT(VaadinIcon.ARROW_UP, "E101", "ResponseCode.ERROR_ACCTLIMIT", "Error Acct Limit", BadgeColor.ERROR),
        ERROR_DESTUSERID(VaadinIcon.ARROW_UP, "E102", "ResponseCode.ERROR_DESTUSERID", "Error Dest User Id", BadgeColor.ERROR),
        ERROR_ADDRESS(VaadinIcon.ARROW_UP, "E103", "ResponseCode.ERROR_ADDRESS", "Error Address", BadgeColor.ERROR),
        ERROR_CITY(VaadinIcon.ARROW_UP, "E104", "ResponseCode.ERROR_CITY", "Error City", BadgeColor.ERROR),
        ERROR_COUNTRY(VaadinIcon.ARROW_UP, "E105", "ResponseCode.ERROR_COUNTRY", "Error Country", BadgeColor.ERROR),
        ERROR_ADVFLAG(VaadinIcon.ARROW_UP, "E106", "ResponseCode.ERROR_ADVFLAG", "Error Adv Flag", BadgeColor.ERROR),
        ERROR_SECNUM(VaadinIcon.ARROW_UP, "E107", "ResponseCode.ERROR_SECNUM", "Error Sec Num", BadgeColor.ERROR),
        ERROR_AVAILLIMIT(VaadinIcon.ARROW_UP, "E108", "ResponseCode.ERROR_AVAILLIMIT", "Error Avail Limit", BadgeColor.ERROR),
        ERROR_AVAILFREQ(VaadinIcon.ARROW_UP, "E109", "ResponseCode.ERROR_AVAILFREQ", "Error Avail Freq", BadgeColor.ERROR),
        ERROR_STATE(VaadinIcon.ARROW_UP, "E110", "ResponseCode.ERROR_STATE", "Error State", BadgeColor.ERROR),
        ERROR_REQTIME(VaadinIcon.ARROW_UP, "E111", "ResponseCode.ERROR_REQTIME", "Error Reqtime", BadgeColor.ERROR),
        ERROR_ACTTIME(VaadinIcon.ARROW_UP, "E112", "ResponseCode.ERROR_ACTTIME", "Error Acttime", BadgeColor.ERROR),
        ERROR_STATUS(VaadinIcon.ARROW_UP, "E113", "ResponseCode.ERROR_STATUS", "Error Status", BadgeColor.ERROR),
        ERROR_NPLIMIT(VaadinIcon.ARROW_UP, "E114", "ResponseCode.ERROR_NPLIMIT", "Error Np Limit", BadgeColor.ERROR),
        ERROR_LNKACCOUNTS(VaadinIcon.ARROW_UP, "E115", "ResponseCode.ERROR_LNKACCOUNTS", "Error Lnk Accounts", BadgeColor.ERROR),
        ERROR_PROVWALLET(VaadinIcon.ARROW_UP, "E116", "ResponseCode.ERROR_PROVWALLET", "Error Prov WalletGeneralLedger", BadgeColor.ERROR),
        ERROR_CURRENCY(VaadinIcon.ARROW_UP, "E117", "ResponseCode.ERROR_CURRENCY", "Error Currency", BadgeColor.ERROR),
        ERROR_TRANSACTIONS(VaadinIcon.ARROW_UP, "E118", "ResponseCode.ERROR_TRANSACTIONS", "Error Transactions", BadgeColor.ERROR),
        ERROR_ACCTLIST(VaadinIcon.ARROW_UP, "E119", "ResponseCode.ERROR_ACCTLIST", "Error Acct List", BadgeColor.ERROR),
        ERROR_USERTOKEN(VaadinIcon.ARROW_UP, "E120", "ResponseCode.ERROR_USERTOKEN", "Error User Token", BadgeColor.ERROR),
        ERROR_INOUTFILTER(VaadinIcon.ARROW_UP, "E121", "ResponseCode.ERROR_INOUTFILTER", "Error In Out Filter", BadgeColor.ERROR),
        ERROR_TYPEFILTER(VaadinIcon.ARROW_UP, "E122", "ResponseCode.ERROR_TYPEFILTER", "Error Type Filter", BadgeColor.ERROR),
        ERROR_SEARCHTEXT(VaadinIcon.ARROW_UP, "E123", "ResponseCode.ERROR_SEARCHTEXT", "Error Utility Text", BadgeColor.ERROR),
        ERROR_USERNAME(VaadinIcon.ARROW_UP, "E124", "ResponseCode.ERROR_USERNAME", "Error User Name", BadgeColor.ERROR),
        ERROR_GPSLATITUDE(VaadinIcon.ARROW_UP, "E125", "ResponseCode.ERROR_GPSLATITUDE", "Error Gps Latitude", BadgeColor.ERROR),
        ERROR_GPSLONGITUDE(VaadinIcon.ARROW_UP, "E126", "ResponseCode.ERROR_GPSLONGITUDE", "Error Gps Longitude", BadgeColor.ERROR),
        ERROR_PARENTID(VaadinIcon.ARROW_UP, "E127", "ResponseCode.ERROR_PARENTID", "Error Parent Id", BadgeColor.ERROR),
        ERROR_MERCHANTNAME(VaadinIcon.ARROW_UP, "E128", "ResponseCode.ERROR_MERCHANTNAME", "Error Merchant Name", BadgeColor.ERROR),
        ERROR_MERCHANTCATID(VaadinIcon.ARROW_UP, "E129", "ResponseCode.ERROR_MERCHANTCATID", "Error Merchant Cat Id", BadgeColor.ERROR),
        ERROR_TRUSTEDFLAG(VaadinIcon.ARROW_UP, "E130", "ResponseCode.ERROR_TRUSTEDFLAG", "Error Trusted Flag", BadgeColor.ERROR),
        ERROR_PHONENUMBER(VaadinIcon.ARROW_UP, "E131", "ResponseCode.ERROR_PHONENUMBER", "Error Phone Number", BadgeColor.ERROR),
        ERROR_TXNLIMIT(VaadinIcon.ARROW_UP, "E132", "ResponseCode.ERROR_TXNLIMIT", "Error Txn Limit", BadgeColor.ERROR),
        ERROR_MERCHANTCATNAME(VaadinIcon.ARROW_UP, "E133", "ResponseCode.ERROR_MERCHANTCATNAME", "Error Merchant Cat Name", BadgeColor.ERROR),
        ERROR_MERCHANTSTATE(VaadinIcon.ARROW_UP, "E134", "ResponseCode.ERROR_MERCHANTSTATE", "Error Merchant State", BadgeColor.ERROR),
        ERROR_MERCHANTENABLED(VaadinIcon.ARROW_UP, "E135", "ResponseCode.ERROR_MERCHANTENABLED", "Error Merchant Enabled", BadgeColor.ERROR),
        ERROR_MERCHANTBLOCKED(VaadinIcon.ARROW_UP, "E136", "ResponseCode.ERROR_MERCHANTBLOCKED", "Error Merchant Blocked", BadgeColor.ERROR),
        ERROR_MINAMOUNT(VaadinIcon.ARROW_UP, "E137", "ResponseCode.ERROR_MINAMOUNT", "Error Min Amount", BadgeColor.ERROR),
        ERROR_MAXAMOUNT(VaadinIcon.ARROW_UP, "E138", "ResponseCode.ERROR_MAXAMOUNT", "Error Max Amount", BadgeColor.ERROR),
        ERROR_SRCCHARGETYPE(VaadinIcon.ARROW_UP, "E139", "ResponseCode.ERROR_SRCCHARGETYPE", "Error Src Charge Type", BadgeColor.ERROR),
        ERROR_DESTCHARGETYPE(VaadinIcon.ARROW_UP, "E140", "ResponseCode.ERROR_DESTCHARGETYPE", "Error Dest Charge Type", BadgeColor.ERROR),
        ERROR_CONSUMERNUM(VaadinIcon.ARROW_UP, "E141", "ResponseCode.ERROR_CONSUMERNUM", "Error Consumer Num", BadgeColor.ERROR),
        ERROR_UTILCOMPID(VaadinIcon.ARROW_UP, "E142", "ResponseCode.ERROR_UTILCOMPID", "Error Util Comp Id", BadgeColor.ERROR),
        ERROR_CONSUMERDETAIL(VaadinIcon.ARROW_UP, "E143", "ResponseCode.ERROR_CONSUMERDETAIL", "Error Consumer Detail", BadgeColor.ERROR),
        ERROR_BILLSTATUS(VaadinIcon.ARROW_UP, "E144", "ResponseCode.ERROR_BILLSTATUS", "Error Bill Status", BadgeColor.ERROR),
        ERROR_DUEDATE(VaadinIcon.ARROW_UP, "E145", "ResponseCode.ERROR_DUEDATE", "Error Due Date", BadgeColor.ERROR),
        ERROR_AMTWITHINDUEDATE(VaadinIcon.ARROW_UP, "E146", "ResponseCode.ERROR_AMTWITHINDUEDATE", "Error AMT Within Due Date", BadgeColor.ERROR),
        ERROR_AMTAFTERDUEDATE(VaadinIcon.ARROW_UP, "E147", "ResponseCode.ERROR_AMTAFTERDUEDATE", "Error AMT After Due Date", BadgeColor.ERROR),
        ERROR_BILLMONTH(VaadinIcon.ARROW_UP, "E148", "ResponseCode.ERROR_BILLMONTH", "Error Bill Month", BadgeColor.ERROR),
        ERROR_DATEPAID(VaadinIcon.ARROW_UP, "E149", "ResponseCode.ERROR_DATEPAID", "Error Date Paid", BadgeColor.ERROR),
        ERROR_AMTPAID(VaadinIcon.ARROW_UP, "E150", "ResponseCode.ERROR_AMTPAID", "Error AMT Paid", BadgeColor.ERROR),
        ERROR_TRNAUTHID(VaadinIcon.ARROW_UP, "E151", "ResponseCode.ERROR_TRNAUTHID", "Error Trn Auth Id", BadgeColor.ERROR),
        ERROR_RESERVED(VaadinIcon.ARROW_UP, "E152", "ResponseCode.ERROR_RESERVED", "Error Reserved", BadgeColor.ERROR),
        ERROR_IDENTNO(VaadinIcon.ARROW_UP, "E153", "ResponseCode.ERROR_IDENTNO", "Error Ident No", BadgeColor.ERROR),
        ERROR_PING(VaadinIcon.ARROW_UP, "E154", "ResponseCode.ERROR_PING", "Error Ping", BadgeColor.ERROR),
        ERROR_RAWBANKTRNTYPE(VaadinIcon.ARROW_UP, "E155", "ResponseCode.ERROR_RAWBANKTRNTYPE", "Error Nayapay Trn Type", BadgeColor.ERROR),
        ERROR_DESTRAWBANKID(VaadinIcon.ARROW_UP, "E156", "ResponseCode.ERROR_DESTRAWBANKID", "Error Dest Nayapay Id", BadgeColor.ERROR),
        ERROR_DESTUSERNAME(VaadinIcon.ARROW_UP, "E157", "ResponseCode.ERROR_DESTUSERNAME", "Error Dest User Name", BadgeColor.ERROR),
        ERROR_AGENTID(VaadinIcon.ARROW_UP, "E158", "ResponseCode.ERROR_AGENTID", "Error Agent Id", BadgeColor.ERROR),
        ERROR_REFNO(VaadinIcon.ARROW_UP, "E159", "ResponseCode.ERROR_REFNO", "Error Ref No", BadgeColor.ERROR),
        ERROR_INVOICEID(VaadinIcon.ARROW_UP, "E160", "ResponseCode.ERROR_INVOICEID", "Error Invoice Id", BadgeColor.ERROR),
        ERROR_VERIFIEDFLAG(VaadinIcon.ARROW_UP, "E161", "ResponseCode.ERROR_VERIFIEDFLAG", "Error Verified Flag", BadgeColor.ERROR),
        ERROR_STARTDATE(VaadinIcon.ARROW_UP, "E162", "ResponseCode.ERROR_STARTDATE", "Error Start Date", BadgeColor.ERROR),
        ERROR_ENDDATE(VaadinIcon.ARROW_UP, "E163", "ResponseCode.ERROR_ENDDATE", "Error End Date", BadgeColor.ERROR),
        ERROR_BANKTXNFLAG(VaadinIcon.ARROW_UP, "E164", "ResponseCode.ERROR_BANKTXNFLAG", "Error Bank Txn Flag", BadgeColor.ERROR),
        ERROR_BLOCKEDFLAG(VaadinIcon.ARROW_UP, "E165", "ResponseCode.ERROR_BLOCKEDFLAG", "Error Blocked Flag", BadgeColor.ERROR),
        ERROR_RAWBANKTXNID(VaadinIcon.ARROW_UP, "E166", "ResponseCode.ERROR_RAWBANKTXNID", "Error Nayapay Txn Id", BadgeColor.ERROR),
        ERROR_USERTXNS(VaadinIcon.ARROW_UP, "E167", "ResponseCode.ERROR_USERTXNS", "Error User Txns", BadgeColor.ERROR),
        ERROR_CREATEDATE(VaadinIcon.ARROW_UP, "E168", "ResponseCode.ERROR_CREATEDATE", "Error Create Date", BadgeColor.ERROR),
        ERROR_MERCHANTRATES(VaadinIcon.ARROW_UP, "E169", "ResponseCode.ERROR_MERCHANTRATES", "Error Merchant Rates", BadgeColor.ERROR),
        ERROR_MERCHANTCATEGORY(VaadinIcon.ARROW_UP, "E170", "ResponseCode.ERROR_MERCHANTCATEGORY", "Error Merchant Category", BadgeColor.ERROR),
        ERROR_MERCHANTCATEGORYRATES(VaadinIcon.ARROW_UP, "E171", "ResponseCode.ERROR_MERCHANTCATEGORYRATES", "Error Merchant Category Rates", BadgeColor.ERROR),
        ERROR_MERCHANTTRANSACTIONLIST(VaadinIcon.ARROW_UP, "E172", "ResponseCode.ERROR_MERCHANTTRANSACTIONLIST", "Error Merchant Transaction List", BadgeColor.ERROR),
        ERROR_MERCHANTTRANSACTIONNOTFOUND(VaadinIcon.ARROW_UP, "E173", "ResponseCode.ERROR_MERCHANTTRANSACTIONNOTFOUND", "Error Merchantt Ransaction Not Found", BadgeColor.ERROR),
        ERROR_TXNDETAIL(VaadinIcon.ARROW_UP, "E174", "ResponseCode.ERROR_TXNDETAIL", "Error Txn Detail", BadgeColor.ERROR),
        ERROR_LIMIT_EXHAUSTED(VaadinIcon.ARROW_UP, "E175", "ResponseCode.ERROR_LIMIT_EXHAUSTED", "Error Limit Exhausted", BadgeColor.ERROR),
        ERROR_ACQBIN(VaadinIcon.ARROW_UP, "E176", "ResponseCode.ERROR_ACQBIN", "Error Acq Bin", BadgeColor.ERROR),
        ERROR_SLIPNUMBER(VaadinIcon.ARROW_UP, "E177", "ResponseCode.ERROR_SLIPNUMBER", "Error Slip Number", BadgeColor.ERROR),
        ERROR_ENCRYPTKEY(VaadinIcon.ARROW_UP, "E200", "ResponseCode.ERROR_ENCRYPTKEY", "Error Encrypt Key", BadgeColor.ERROR),
        //Raza Adding for NayaPay end

////        Raza Adding for Device start
//        DEVICE_APPROVED(VaadinIcon.CHECK,  "1000","Device Approved","Device Approved", BadgeColor.SUCCESS),
//        DEVICE_DUPLICATE_CUSTOMER(VaadinIcon.ARROW_UP,  "1001","Device Duplicate Customer","Device Duplicate Customer", BadgeColor.ERROR),
//        DEVICE_PERMISSION_DENIED(VaadinIcon.ARROW_UP,  "1002","Device Permission Denied","Device Permission Denied", BadgeColor.ERROR),
//        DEVICE_USER_ALREADY_LOGGEDIN(VaadinIcon.ARROW_UP,  "1003","Device User Already Logged In","Device User Already Logged In", BadgeColor.ERROR),
//        DEVICE_CUSTOMER_NOT_FOUND(VaadinIcon.ARROW_UP,  "1004","Device Customer Not Found","Device Customer Not Found", BadgeColor.ERROR),
//        DEVICE_INVALID_MOBILE_SESSION(VaadinIcon.ARROW_UP,  "1005","Device Invalid Mobile Session","Device Invalid Mobile Session", BadgeColor.ERROR),
//        DEVICE_SESSION_EXPIRED(VaadinIcon.ARROW_UP,  "1006","Device Session Expired","Device Session Expired", BadgeColor.ERROR),
////        Raza Adding for Device end

//        //Raza Adding for Agent Portal start
//        AGENT_APPROVED(VaadinIcon.CHECK,  "1000","Agent Approved","Agent Approved", BadgeColor.SUCCESS),
//        AGENT_DUPLICATE_AGENT(VaadinIcon.ARROW_UP,  "1001","Duplicate Agent","Agent Duplicate Agent", BadgeColor.ERROR),
//        AGENT_NO_AGENT_FOUND(VaadinIcon.ARROW_UP,  "1002","No Agent Found","Agent No Agent Found", BadgeColor.ERROR),
//        AGENT_NOT_FOUND(VaadinIcon.ARROW_UP,  "1003","Not Found","Agent Not Found", BadgeColor.ERROR),
//        AGENT_INVALID_STATUS(VaadinIcon.ARROW_UP,  "1004","Agent Invalid Status","Agent Invalid Status", BadgeColor.ERROR),
//        AGENT_INVALID_USERNAME_PASS(VaadinIcon.ARROW_UP,  "1005","Agent Invalid Username Pass","Agent Invalid Username Pass", BadgeColor.ERROR),
//        AGENT_PERMISSION_DENIED(VaadinIcon.ARROW_UP,  "1006","Agent Permission Denied","Agent Permission Denied", BadgeColor.ERROR),
//        AGENT_ALREADY_LOGGEDIN(VaadinIcon.ARROW_UP,  "1007","Agent Already Logged In","Agent Already Logged In", BadgeColor.ERROR),
//        AGENT_INVALID_PORTAL_SESSION(VaadinIcon.ARROW_UP,  "1008","Agent Invalid Portal Session","Agent Invalid Portal Session", BadgeColor.ERROR),
//        AGENT_SESSION_EXPIRED(VaadinIcon.ARROW_UP,  "1009","Agent Session Expired","Agent Session Expired", BadgeColor.ERROR),
//        AGENT_FIRST_LOGIN(VaadinIcon.ARROW_UP,  "1010","Agent First Login","Agent First Login", BadgeColor.ERROR),
//        AGENT_CHANGE_PASSWORD(VaadinIcon.ARROW_UP,  "1011","Agent Change Password","Agent Change Password", BadgeColor.ERROR),
//        AGENT_DUPLICATE_USERNAME(VaadinIcon.ARROW_UP,  "1012","Agent Duplicate Username","Agent Duplicate Username", BadgeColor.ERROR),
//        //Raza Adding for Agent Portal end

        //Raza Adding for Merchant Portal start
//        MERCHANT_APPROVED(VaadinIcon.CHECK,  "1000","Merchant Approved","Merchant Approved", BadgeColor.SUCCESS),
//        MERCHANT_DUPLICATE_MERCHANT(VaadinIcon.ARROW_UP,  "1001","Merchant Duplicate Merchant","Merchant Duplicate Merchant", BadgeColor.ERROR),
//        MERCHANT_NO_MERCHANT_FOUND(VaadinIcon.ARROW_UP,  "1002","Merchant No Merchant Found","Merchant No Merchant Found", BadgeColor.ERROR),
//        MERCHANT_NOT_FOUND(VaadinIcon.ARROW_UP,  "1003","Merchant Not Found","Merchant Not Found", BadgeColor.ERROR),
//        MERCHANT_INVALID_STATUS(VaadinIcon.ARROW_UP,  "1004","Merchant Invalid Status","Merchant Invalid Status", BadgeColor.ERROR),
//        MERCHANT_INVALID_USERNAME_PASS(VaadinIcon.ARROW_UP,  "1005","Merchant Invalid Username Pass","Merchant Invalid Username Pass", BadgeColor.ERROR),
//        MERCHANT_PERMISSION_DENIED(VaadinIcon.ARROW_UP,  "1006","Merchant Permission Denied","Merchant Permission Denied", BadgeColor.ERROR),
//        MERCHANT_ALREADY_LOGGEDIN(VaadinIcon.ARROW_UP,  "1007","Merchant Already Logged In","Merchant Already Logged In", BadgeColor.ERROR),
//        MERCHANT_INVALID_PORTAL_SESSION(VaadinIcon.ARROW_UP,  "1008","Merchant Invalid Portal Session","Merchant Invalid Portal Session", BadgeColor.ERROR),
//        MERCHANT_SESSION_EXPIRED(VaadinIcon.ARROW_UP,  "1009","Merchant Session Expired","Merchant Session Expired", BadgeColor.ERROR),
//        MERCHANT_FIRST_LOGIN(VaadinIcon.ARROW_UP,  "1010","Merchant First Login","Merchant First Login", BadgeColor.ERROR),
//        MERCHANT_CHANGE_PASSWORD(VaadinIcon.ARROW_UP,  "1011","Merchant Change Password","Merchant Change Password", BadgeColor.ERROR),
//        MERCHANT_DUPLICATE_USERNAME(VaadinIcon.ARROW_UP,  "1012","Merchant Duplicate Username","Merchant Duplicate Username", BadgeColor.ERROR),
        //Raza Adding for Merchant Portal end

        //Not supposed to in Raza version, Remove it later
//        ERROR_TRANSACTION_INVALID(VaadinIcon.ARROW_UP,  "12","Error Transaction Invalid","Error Transaction Invalid", BadgeColor.ERROR),
//        TRANSACTION_INVALID(VaadinIcon.ARROW_UP,  "12","Transaction Invalid","Transaction Invalid", BadgeColor.ERROR),


        //Raza Adding for Agent Portal start
        AGENT_APPROVED(VaadinIcon.CHECK, "1000", "ResponseCode.AGENT_APPROVED", "Agent Approved", BadgeColor.SUCCESS),
        AGENT_DUPLICATE_AGENT(VaadinIcon.ARROW_UP, "1001", "ResponseCode.AGENT_DUPLICATE_AGENT", "Agent Duplicate Agent", BadgeColor.ERROR),
        AGENT_PERMISSION_DENIED(VaadinIcon.ARROW_UP, "1002", "ResponseCode.AGENT_PERMISSION_DENIED", "Permission Denied", BadgeColor.ERROR),
        AGENT_ALREADY_LOGGED_IN(VaadinIcon.ARROW_UP, "1003", "ResponseCode.AGENT_ALREADY_LOGGED_IN", "Agent already logged in", BadgeColor.ERROR),
        AGENT_NOT_FOUND(VaadinIcon.ARROW_UP, "1004", "ResponseCode.AGENT_NOT_FOUND", "Agent not found", BadgeColor.ERROR),
        AGENT_INVALID_MOBILE_SESSION(VaadinIcon.ARROW_UP, "1005", "ResponseCode.AGENT_INVALID_MOBILE_SESSION", "Agent Invalid Username Pass", BadgeColor.ERROR),
        AGENT_SESSION_EXPIRED(VaadinIcon.ARROW_UP, "1006", "ResponseCode.AGENT_SESSION_EXPIRED", "Agent Session Expired", BadgeColor.ERROR),
        AGENT_INVALID_OLDPASSWORD(VaadinIcon.ARROW_UP, "1007", "ResponseCode.AGENT_INVALID_OLDPASSWORD", "Agent Invalid Old Password", BadgeColor.ERROR),
        AGENT_INVALID_CUSTOMER_STATUS(VaadinIcon.ARROW_UP, "1008", "ResponseCode.AGENT_INVALID_CUSTOMER_STATUS", "Invalid Agent Status", BadgeColor.ERROR),
        AGENT_INVALID_USERNAME_PASS(VaadinIcon.ARROW_UP, "1009", "ResponseCode.AGENT_INVALID_USERNAME_PASS", "Invalid Username/Password", BadgeColor.ERROR),

        AGENT_FIRST_LOGIN(VaadinIcon.ARROW_UP, "1010", "ResponseCode.AGENT_FIRST_LOGIN", "Agent First Login", BadgeColor.ERROR),
        AGENT_CHANGE_PASSWORD(VaadinIcon.ARROW_UP, "1011", "ResponseCode.AGENT_CHANGE_PASSWORD", "Agent Change Password", BadgeColor.ERROR),
        AGENT_DUPLICATE_USERNAME(VaadinIcon.ARROW_UP, "1012", "ResponseCode.AGENT_DUPLICATE_USERNAME", "Agent Duplicate Username", BadgeColor.ERROR),
        AGENT_INVALID_OTP(VaadinIcon.ARROW_UP, "1013", "ResponseCode.AGENT_INVALID_OTP", "Invalid OTP", BadgeColor.ERROR),
        //Raza Adding for Agent Portal end


        //        Added on 19th December 2019, recieved through email
        AP_SUPERAGENT_INACTIVE(VaadinIcon.ARROW_UP, "2001", "ResponseCode.AP_SUPERAGENT_INACTIVE", "Super Agent In-active", BadgeColor.ERROR),
        AP_DUPLICATE_AGENT(VaadinIcon.ARROW_UP, "2002", "ResponseCode.AP_DUPLICATE_AGENT", "Duplicate Agent", BadgeColor.ERROR),
        AP_SUPERAGENT_NOTFOUND(VaadinIcon.ARROW_UP, "2003", "ResponseCode.AP_SUPERAGENT_NOTFOUND", "Super Agent Not Found", BadgeColor.ERROR),
        AP_AGENT_NOTFOUND(VaadinIcon.ARROW_UP, "2004", "ResponseCode.AP_AGENT_NOTFOUND", "Agent Not Found", BadgeColor.ERROR),
        AP_SUBAGENT_NOTFOUND(VaadinIcon.ARROW_UP, "2005", "ResponseCode.AP_SUBAGENT_NOTFOUND", "Sub Agent Not Found", BadgeColor.ERROR),
        AP_DIRECTAGENT_NOTFOUND(VaadinIcon.ARROW_UP, "2006", "ResponseCode.AP_DIRECTAGENT_NOTFOUND", "Direct Agent Not Found", BadgeColor.ERROR),
        AP_SUPERAGENT_NOTALLOWED(VaadinIcon.ARROW_UP, "2007", "ResponseCode.AP_SUPERAGENT_NOTALLOWED", "Super Agent Not Allowed", BadgeColor.ERROR),
        AP_INVALID_AGENTTYPE(VaadinIcon.ARROW_UP, "2008", "ResponseCode.AP_INVALID_AGENTTYPE", "Invalid Agent Type", BadgeColor.ERROR),
        AP_AGENT_DISABLED(VaadinIcon.ARROW_UP, "2009", "ResponseCode.AP_AGENT_DISABLED", "Merchant Disabled", BadgeColor.ERROR),
        AP_AGENT_CLOSED(VaadinIcon.ARROW_UP, "2010", "ResponseCode.AP_AGENT_CLOSED", "Merchant Closed", BadgeColor.ERROR),
        AP_AGENT_INACTIVE(VaadinIcon.ARROW_UP, "2011", "ResponseCode.AP_AGENT_INACTIVE", "Agent Inactive", BadgeColor.ERROR),
        AP_BOD_INACTIVE(VaadinIcon.ARROW_UP, "2012", "ResponseCode.AP_BOD_INACTIVE", "BOD Inactive", BadgeColor.ERROR),
        AP_BOD_NOTFOUND(VaadinIcon.ARROW_UP, "2013", "ResponseCode.AP_BOD_NOTFOUND", "BOD Not Found", BadgeColor.ERROR),
        AP_AGENT_INVALID(VaadinIcon.ARROW_UP, "2014", "ResponseCode.AP_AGENT_INVALID", "Agent Invalid", BadgeColor.ERROR),
        AP_DESTAGENT_NOTFOUND(VaadinIcon.ARROW_UP, "2015", "ResponseCode.AP_DESTAGENT_NOTFOUND", "Destination Agent Not Found", BadgeColor.ERROR),


//        IMPORTANT NOTE : COMMENTING OUT "05" ORIGINAL VALUE
//        FOR THE SIMULATOR TO WORK

//        SUCCESS(VaadinIcon.CHECK,  "00" ,"Success","Successful Transaction", BadgeColor.SUCCESS),
//        REFUND(VaadinIcon.QUESTION_CIRCLE,"05", "Refund", "Refunded Transaction", BadgeColor.CONTRAST),
//        TEST(VaadinIcon.QUESTION_CIRCLE,"01", "Test", "Test Transaction",BadgeColor.NORMAL),
//        FAILED(VaadinIcon.QUESTION_CIRCLE, "10", "Failed", "Failed Transaction",BadgeColor.ERROR),
//        CONFIRMED(VaadinIcon.CHECK, "Confirmed", "Payment sent successfully.", BadgeColor.SUCCESS),
//        FAILED(VaadinIcon.WARNING,"Failed", "Payment failed.", BadgeColor.ERROR)

        DEFAULT(VaadinIcon.QUESTION_CIRCLE, "", "ResponseCode.DEFAULT", "The transaction response is unmapped", BadgeColor.ERROR);

        private static final Map<String, TransactionResponseCodeEnum> BY_KEY = new HashMap<>();
        private static final List<TransactionResponseCodeEnum> TRANSACTION_RESPONSE_CODE_ENUMS;


        static {
            for (TransactionResponseCodeEnum transactionResponseCodeEnum : values()) {
                BY_KEY.put(transactionResponseCodeEnum.key, transactionResponseCodeEnum);
            }
            TRANSACTION_RESPONSE_CODE_ENUMS = new ArrayList<TransactionResponseCodeEnum>(EnumSet.allOf(TransactionResponseCodeEnum.class));
        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        TransactionResponseCodeEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case APPROVED:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case REFUND:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
//                case TEST:
//                    icon = UIUtils.createErrorIcon(this.icon);
//                    break;
//                case FAILED:
//                    icon = UIUtils.createErrorIcon(this.icon);
//                    break;
//                case CONFIRMED:
//                    icon = UIUtils.createSuccessIcon(this.icon);
//                    break;
                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static TransactionResponseCodeEnum valueOfKey(String key) {
            return BY_KEY.getOrDefault(key, TransactionResponseCodeEnum.DEFAULT);
        }

        public static List<TransactionResponseCodeEnum> listOfValues() {
            return TRANSACTION_RESPONSE_CODE_ENUMS;
        }


    }

    public enum TransactionPaymentMethodEnum {
        CARD(VaadinIcon.CHECK, "CARD", "TransactionPaymentMethodEnum.CARD", "Card Transaction", BadgeColor.CONTRAST),
        QRCODE(VaadinIcon.QUESTION_CIRCLE, "QRCODE", "TransactionPaymentMethodEnum.QRCODE", "QR Code Transaction", BadgeColor.NORMAL),
        WALLET(VaadinIcon.QUESTION_CIRCLE, "WALLET", "TransactionPaymentMethodEnum.WALLET", "WalletGeneralLedger Transaction", BadgeColor.NORMAL),
        COMMWALLET(VaadinIcon.QUESTION_CIRCLE, "COMMWALLET", "TransactionPaymentMethodEnum.COMMWALLET", "Commission WalletGeneralLedger Transaction", BadgeColor.NORMAL),
        ACCOUNT(VaadinIcon.QUESTION_CIRCLE, "ACCOUNT", "TransactionPaymentMethodEnum.ACCOUNT", "Account Transaction", BadgeColor.NORMAL),

//        WALLET(VaadinIcon.CHECK,  "00" ,"WalletGeneralLedger", "WalletGeneralLedger Transaction",BadgeColor.CONTRAST),
//        CREDIT_CARD(VaadinIcon.QUESTION_CIRCLE,"05", "Credit Card", "Credit Card Transaction",BadgeColor.NORMAL),
//        DEBIT_CARD(VaadinIcon.QUESTION_CIRCLE,"01", "Debit Card", "Debit Card Transaction",BadgeColor.NORMAL),

//        CONFIRMED(VaadinIcon.CHECK,
//                "Confirmed", "Payment sent successfully.",
//                BadgeColor.SUCCESS),
//        FAILED(VaadinIcon.WARNING,
//                "Failed", "Payment failed.",
//                BadgeColor.ERROR)

        DEFAULT(VaadinIcon.QUESTION_CIRCLE, "", "TransactionPaymentMethodEnum.Fallback", "The payment method is unmapped", BadgeColor.ERROR);

        private static final Map<String, TransactionPaymentMethodEnum> BY_KEY = new HashMap<>();
        private static final List<TransactionPaymentMethodEnum> TRANSACTION_PAYMENT_METHOD_ENUMS;

        static {
            for (TransactionPaymentMethodEnum transactionPaymentMethodEnum : values()) {
                BY_KEY.put(transactionPaymentMethodEnum.key, transactionPaymentMethodEnum);
            }
            TRANSACTION_PAYMENT_METHOD_ENUMS = new ArrayList<TransactionPaymentMethodEnum>(EnumSet.allOf(TransactionPaymentMethodEnum.class));
        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        TransactionPaymentMethodEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case WALLET:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case CARD:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case QRCODE:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
//                case CONFIRMED:
//                    icon = UIUtils.createSuccessIcon(this.icon);
//                    break;
                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static TransactionPaymentMethodEnum valueOfKey(String key) {
            return BY_KEY.getOrDefault(key, TransactionPaymentMethodEnum.DEFAULT);
        }

        public static List<TransactionPaymentMethodEnum> listOfValues() {
            return TRANSACTION_PAYMENT_METHOD_ENUMS;
        }


    }

    public enum WalletStatusEnum {
        ACTIVE(VaadinIcon.CHECK, "00", "WalletStatusEnum.ACTIVE", "Active", BadgeColor.CONTRAST),
        TEMPORARY_BLOCK(VaadinIcon.CHECK, "01", "WalletStatusEnum.TEMPORARY_BLOCK", "Temporary Blocked", BadgeColor.CONTRAST),
        TEMPORARY_BLOCK_SUPPORT_PORTAL(VaadinIcon.CHECK, "02", "WalletStatusEnum.TEMPORARY_BLOCK_SUPPORT_PORTAL", "Temporary Blocked", BadgeColor.CONTRAST),
        PIN_RETRIES_EXHAUSTED(VaadinIcon.CHECK, "03", "WalletStatusEnum.PIN_RETRIES_EXHAUSTED", "PIN Retries Exhausted", BadgeColor.CONTRAST),
        FRAUD_BLOCK(VaadinIcon.CHECK, "04", "WalletStatusEnum.FRAUD_BLOCK", "Fraud Block", BadgeColor.CONTRAST),
        TEMP_BLOCK_AWAIT_APP_QUESTIONS(VaadinIcon.CHECK, "05", "WalletStatusEnum.TEMP_BLOCK_AWAIT_APP_QUESTIONS", "Temporary Block (Awaiting App Questions)", BadgeColor.CONTRAST),
        TEMP_BLOCK_AWAIT_BIO_OP(VaadinIcon.CHECK, "06", "WalletStatusEnum.TEMP_BLOCK_AWAIT_BIO_OP", "Temporary Block (Awaiting Biometric Op)", BadgeColor.CONTRAST),
        KYC_BLOCK(VaadinIcon.CHECK, "07", "WalletStatusEnum.KYC_BLOCK", "KYC block", BadgeColor.CONTRAST),
        PIN_NOT_CREATED(VaadinIcon.CHECK, "08", "WalletStatusEnum.PIN_NOT_CREATED", "PIN not created (AWATING APP MPIN)", BadgeColor.CONTRAST),
        AML_BLOCK(VaadinIcon.CHECK, "09", "WalletStatusEnum.AML_BLOCK", "AML block", BadgeColor.CONTRAST),
        DE_LINKED(VaadinIcon.CHECK, "DL", "WalletStatusEnum.DE_LINKED", "De-Linked", BadgeColor.CONTRAST),
        OTP(VaadinIcon.CHECK, "OTP", "WalletStatusEnum.OTP", "OTP Pending for Link", BadgeColor.CONTRAST),
        ROTP(VaadinIcon.CHECK, "ROTP", "WalletStatusEnum.ROTP", "OTP Pending for Re-Link", BadgeColor.CONTRAST),
        PERMANENT_BLOCKED(VaadinIcon.CHECK, "90", "WalletStatusEnum.PERMANENT_BLOCKED", "Permanent Blocked (Admin Blocked)", BadgeColor.CONTRAST),


//        ACTIVE(VaadinIcon.CHECK,  "00" ,"Active","WalletGeneralLedger is Active", BadgeColor.CONTRAST),
//        PIN_BLOCK(VaadinIcon.QUESTION_CIRCLE,"01", "Pin Block", "Pin Blocked", BadgeColor.NORMAL),
//        IN_ACTIVE(VaadinIcon.QUESTION_CIRCLE,"10", "In-Active", "WalletGeneralLedger is In-Active", BadgeColor.NORMAL),

        DEFAULT(VaadinIcon.QUESTION_CIRCLE, "", "Test", "The status is unmapped", BadgeColor.ERROR);

        private static final Map<String, WalletStatusEnum> BY_KEY = new HashMap<>();
        private static final List<WalletStatusEnum> WALLET_STATUS_ENUMS;

        static {
            for (WalletStatusEnum walletStatusEnum : values()) {
                BY_KEY.put(walletStatusEnum.key, walletStatusEnum);
            }
            WALLET_STATUS_ENUMS = new ArrayList<WalletStatusEnum>(EnumSet.allOf(WalletStatusEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        WalletStatusEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case ACTIVE:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
//                case PIN_BLOCK:
//                    icon = UIUtils.createErrorIcon(this.icon);
//                    break;
//                case IN_ACTIVE:
//                    icon = UIUtils.createErrorIcon(this.icon);
//                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static WalletStatusEnum valueOfKey(String key) {
            return BY_KEY.getOrDefault(key, WalletStatusEnum.DEFAULT);
        }

        public static List<WalletStatusEnum> listOfValues() {
            return WALLET_STATUS_ENUMS;
        }


    }

    public enum AccountStatusEnum {
        ACTIVE(VaadinIcon.CHECK, "00", "AccountStatusEnum.ACTIVE", "WalletGeneralLedger is Active", BadgeColor.CONTRAST),
        TEMPORARY_BLOCK(VaadinIcon.CHECK, "01", "AccountStatusEnum.TEMPORARY_BLOCK", "Temporary Blocked", BadgeColor.CONTRAST),
        TEMPORARY_BLOCK_SUPPORT_PORTAL(VaadinIcon.CHECK, "02", "AccountStatusEnum.TEMPORARY_BLOCK_SUPPORT_PORTAL", "Temporary Blocked", BadgeColor.CONTRAST),
        PIN_RETRIES_EXHAUSTED(VaadinIcon.CHECK, "03", "AccountStatusEnum.PIN_RETRIES_EXHAUSTED", "PIN Retries Exhausted", BadgeColor.CONTRAST),
        FRAUD_BLOCK(VaadinIcon.CHECK, "04", "AccountStatusEnum.FRAUD_BLOCK", "Fraud Block", BadgeColor.CONTRAST),
        TEMP_BLOCK_AWAIT_APP_QUESTIONS(VaadinIcon.CHECK, "05", "AccountStatusEnum.TEMP_BLOCK_AWAIT_APP_QUESTIONS", "Temporary Block (Awaiting App Questions)", BadgeColor.CONTRAST),
        TEMP_BLOCK_AWAIT_BIO_OP(VaadinIcon.CHECK, "06", "AccountStatusEnum.TEMP_BLOCK_AWAIT_BIO_OP", "Temporary Block (Awaiting Biometric Op)", BadgeColor.CONTRAST),
        KYC_BLOCK(VaadinIcon.CHECK, "07", "AccountStatusEnum.KYC_BLOCK", "KYC block", BadgeColor.CONTRAST),
        PIN_NOT_CREATED(VaadinIcon.CHECK, "08", "AccountStatusEnum.PIN_NOT_CREATED", "PIN not created (AWATING APP MPIN)", BadgeColor.CONTRAST),
        AML_BLOCK(VaadinIcon.CHECK, "09", "AccountStatusEnum.AML_BLOCK", "AML block", BadgeColor.CONTRAST),
        DE_LINKED(VaadinIcon.CHECK, "DL", "AccountStatusEnum.DE_LINKED", "De-Linked", BadgeColor.CONTRAST),
        OTP(VaadinIcon.CHECK, "OTP", "AccountStatusEnum.OTP", "OTP Pending for Link", BadgeColor.CONTRAST),
        ROTP(VaadinIcon.CHECK, "ROTP", "AccountStatusEnum.ROTP", "OTP Pending for Re-Link", BadgeColor.CONTRAST),
        PERMANENT_BLOCKED(VaadinIcon.CHECK, "90", "AccountStatusEnum.PERMANENT_BLOCKED", "Permanent Blocked (Admin Blocked)", BadgeColor.CONTRAST),


//        ACTIVE(VaadinIcon.ARROWS,  "00" ,"Active","WalletGeneralLedger is Active", BadgeColor.SUCCESS_PRIMARY),
//        PIN_BLOCK(VaadinIcon.PIN,"01", "Pin Block", "Pin Blocked", BadgeColor.ERROR),
//        IN_ACTIVE(VaadinIcon.ARROWS_CROSS,"10", "In-Active", "WalletGeneralLedger is In-Active", BadgeColor.ERROR_PRIMARY),


        DEFAULT(VaadinIcon.QUESTION_CIRCLE, "", "Test", "The status is unmapped", BadgeColor.ERROR);

        private static final Map<String, AccountStatusEnum> BY_KEY = new HashMap<>();

        static {
            for (AccountStatusEnum accountStatusEnum : values()) {
                BY_KEY.put(accountStatusEnum.key, accountStatusEnum);
            }
        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        AccountStatusEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case ACTIVE:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
//                case PIN_BLOCK:
//                    icon = UIUtils.createErrorIcon(this.icon);
//                    break;
//                case IN_ACTIVE:
//                    icon = UIUtils.createErrorIcon(this.icon);
//                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static AccountStatusEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, AccountStatusEnum.DEFAULT);
        }

    }

    ////////////////Accounts View////////////////////


    public enum WalletTypesEnum {
        USD(VaadinIcon.DOLLAR, "0", "USD", "USD", BadgeColor.SUCCESS_PRIMARY),
        CDF(VaadinIcon.DIAMOND, "1", "CDF", "CDF", BadgeColor.CONTRAST),
        COMMISSION_USD(VaadinIcon.DOLLAR, "2", "Commission USD", "Commission USD", BadgeColor.SUCCESS_PRIMARY),
        COMMISSION_CDF(VaadinIcon.DIAMOND, "3", "Commission CDF", "Commission CDF", BadgeColor.CONTRAST),

//        DEFAULT(VaadinIcon.QUESTION_CIRCLE,
//                "", "Test", "The status is unmapped",
//                BadgeColor.ERROR)
        ;

        private static final Map<String, WalletTypesEnum> BY_KEY = new HashMap<>();
        private static final Map<String, WalletTypesEnum> BY_NAME = new HashMap<>();
        private static final List<WalletTypesEnum> WALLET_TYPES_ENUMS_LIST;

        static {
            for (WalletTypesEnum walletTypesEnum : values()) {
                BY_KEY.put(walletTypesEnum.key, walletTypesEnum);
                BY_NAME.put(walletTypesEnum.name, walletTypesEnum);
            }

//            WALLET_TYPES_ENUMS_LIST = new ArrayList<WalletTypesEnum>(EnumSet.allOf(WalletTypesEnum.class));
            WALLET_TYPES_ENUMS_LIST = new ArrayList<WalletTypesEnum>(EnumSet.allOf(WalletTypesEnum.class));
        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        WalletTypesEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case USD:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case CDF:
                    icon = UIUtils.createPrimaryIcon(this.icon);
                    break;
                case COMMISSION_USD:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case COMMISSION_CDF:
                    icon = UIUtils.createPrimaryIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static WalletTypesEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, WalletTypesEnum.DEFAULT);
        }

        public static WalletTypesEnum valueOfName(String name) {
            return BY_NAME.get(name);
//            return BY_KEY.getOrDefault(key, WalletTypesEnum.DEFAULT);
        }

        public static List<WalletTypesEnum> listOfValues() {
            return WALLET_TYPES_ENUMS_LIST;
        }

    }

    public enum MerchantTypesEnum {
        SUPER_MERCHANT(VaadinIcon.DOLLAR, "1", "MerchantTypesEnum.SUPER_MERCHANT", "Top Merchant", BadgeColor.SUCCESS_PRIMARY),
        MERCHANT(VaadinIcon.DIAMOND, "2", "MerchantTypesEnum.MERCHANT", "2nd level Merchant", BadgeColor.CONTRAST),
        SUB_MERCHANT(VaadinIcon.DIAMOND, "3", "MerchantTypesEnum.SUB_MERCHANT", "3rd level Merchant", BadgeColor.CONTRAST);

        private static final Map<String, MerchantTypesEnum> BY_KEY = new HashMap<>();
        private static final List<MerchantTypesEnum> MERCHANT_TYPES_ENUMS;

        static {
            for (MerchantTypesEnum walletTypesEnum : values()) {
                BY_KEY.put(walletTypesEnum.key, walletTypesEnum);
            }

            MERCHANT_TYPES_ENUMS = new ArrayList<MerchantTypesEnum>(EnumSet.allOf(MerchantTypesEnum.class));
        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        MerchantTypesEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case SUPER_MERCHANT:
                    icon = UIUtils.createPrimaryIcon(this.icon);
                    break;
                case MERCHANT:
                    icon = UIUtils.createSecondaryIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static MerchantTypesEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, MerchantTypesEnum.DEFAULT);
        }

        public static List<MerchantTypesEnum> listOfValues() {
            return MERCHANT_TYPES_ENUMS;
        }

    }

    public enum AgentTypesEnum {
        SUPER_AGENT(VaadinIcon.DOLLAR, "1", "AgentTypesEnum.SUPER_AGENT", "Top level agent", BadgeColor.SUCCESS_PRIMARY),
        //        AGENT(VaadinIcon.DIAMOND, "2", "Agent", "2nd level agent", BadgeColor.CONTRAST),
        SUB_AGENT(VaadinIcon.DIAMOND, "2", "AgentTypesEnum.SUB_AGENT", "2nd level agent", BadgeColor.CONTRAST),

        //For future tier addition
//        SUB_AGENT(VaadinIcon.DIAMOND,
//                "3", "Sub-Agent", "3rd level agent",
//                BadgeColor.CONTRAST),
//

        DIRECT_AGENT(VaadinIcon.DIAMOND, "4", "AgentTypesEnum.DIRECT_AGENT", "Independent Agent", BadgeColor.CONTRAST);

        private static final Map<String, AgentTypesEnum> BY_KEY = new HashMap<>();
        private static final List<AgentTypesEnum> AGENT_TYPES_ENUMS;

        static {
            for (AgentTypesEnum walletTypesEnum : values()) {
                BY_KEY.put(walletTypesEnum.key, walletTypesEnum);
            }

            AGENT_TYPES_ENUMS = new ArrayList<AgentTypesEnum>(EnumSet.allOf(AgentTypesEnum.class));
        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        AgentTypesEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case SUPER_AGENT:
                    icon = UIUtils.createPrimaryIcon(this.icon);
                    break;
                case SUB_AGENT:
                    icon = UIUtils.createSecondaryIcon(this.icon);
                    break;
                case DIRECT_AGENT:
                    icon = UIUtils.createSecondaryIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static AgentTypesEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, AgentTypesEnum.DEFAULT);
        }


        public static List<AgentTypesEnum> listOfValues() {
            return AGENT_TYPES_ENUMS;
        }

    }

    public enum RatingsEnum {
        FIVE(VaadinIcon.STAR, "5", "5", "Five Star", BadgeColor.SUCCESS_PRIMARY),
        FOUR(VaadinIcon.STAR, "4", "4", "Four Star", BadgeColor.SUCCESS),
        THREE(VaadinIcon.STAR, "3", "3", "Three Star", BadgeColor.NORMAL_PRIMARY),
        TWO(VaadinIcon.STAR, "2", "2", "Two Star", BadgeColor.NORMAL),
        ONE(VaadinIcon.STAR, "1", "1", "One Star", BadgeColor.ERROR_PRIMARY),;

        private static final Map<String, RatingsEnum> BY_KEY = new HashMap<>();
        private static final List<RatingsEnum> RATINGS_ENUMS;

        static {
            for (RatingsEnum ratingsEnum : values()) {
                BY_KEY.put(ratingsEnum.key, ratingsEnum);
            }
            RATINGS_ENUMS = new ArrayList<RatingsEnum>(EnumSet.allOf(RatingsEnum.class));
        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        RatingsEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case FIVE:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case FOUR:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
                case THREE:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
                case TWO:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case ONE:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;


                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static RatingsEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, RatingsEnum.DEFAULT);
        }

        public static List<RatingsEnum> listOfValues() {
            return RATINGS_ENUMS;
        }

    }

    public enum TransferAPITypeEnum {
        PUSH("0", "Push"),
        PULL("1", "Pull"),
        COMMISSION_TO_BANK("2", "Commission to Bank"),
        COMMISSION_TO_WALLET("3", "Commission to WalletGeneralLedger"),
        SUB_AGENT_WALLET_TO_SUB_AGENT_WALLET("4", "Sub Agent WalletGeneralLedger to Sub Agent WalletGeneralLedger");

        private static final Map<String, TransferAPITypeEnum> BY_KEY = new HashMap<>();
        private static final List<TransferAPITypeEnum> TRANSFER_API_TYPE_ENUMS;

        static {
            for (TransferAPITypeEnum transferAPITypeEnum : values()) {
                BY_KEY.put(transferAPITypeEnum.key, transferAPITypeEnum);
            }

            TRANSFER_API_TYPE_ENUMS = new ArrayList<TransferAPITypeEnum>(EnumSet.allOf(TransferAPITypeEnum.class));
        }

        private String key;
        private String name;

        TransferAPITypeEnum(String key, String name) {
            this.key = key;
            this.name = name;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public static TransferAPITypeEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, AgentTypesEnum.DEFAULT);
        }

        public static List<TransferAPITypeEnum> listOfValues() {
            return TRANSFER_API_TYPE_ENUMS;
        }

    }

    public enum AgentStatusEnum {
        ENABLE(VaadinIcon.CHECK, "00", "AgentMerchantStatusEnum.ENABLE", "Agent is enabled", BadgeColor.SUCCESS_PRIMARY),
        DISABLE(VaadinIcon.CLOSE_CIRCLE_O, "01", "AgentMerchantStatusEnum.DISABLE", "Agent is disabled", BadgeColor.ERROR),
        CLOSE(VaadinIcon.CLOSE, "02", "AgentMerchantStatusEnum.CLOSE", "Agent is closed", BadgeColor.ERROR_PRIMARY),

//        DEFAULT(VaadinIcon.QUESTION_CIRCLE,
//                "", "Test", "The status is unmapped",
//                BadgeColor.ERROR)
        ;

        private static final Map<String, AgentStatusEnum> BY_KEY = new HashMap<>();
        private static final List<AgentStatusEnum> AGENT_STATUS_ENUMS;

        static {
            for (AgentStatusEnum agentStatusEnum : values()) {
                BY_KEY.put(agentStatusEnum.key, agentStatusEnum);
            }
            AGENT_STATUS_ENUMS = new ArrayList<AgentStatusEnum>(EnumSet.allOf(AgentStatusEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        AgentStatusEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case ENABLE:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case DISABLE:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
                case CLOSE:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static AgentStatusEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, AgentStatusEnum.DEFAULT);
        }

        public static List<AgentStatusEnum> listOfValues() {
            return AGENT_STATUS_ENUMS;
        }
    }

    public enum MerchantStatusEnum {
//        ENABLE(VaadinIcon.CHECK,  "00" ,"Enable","Merchant is enabled", BadgeColor.SUCCESS_PRIMARY),
//        DISABLE(VaadinIcon.CLOSE_CIRCLE_O,"01", "Disable", "Merchant is disabled", BadgeColor.ERROR),
//        CLOSE(VaadinIcon.CLOSE,"02", "Close", "Merchant is closed", BadgeColor.ERROR_PRIMARY),

        ENABLE(VaadinIcon.CHECK, "00", "AgentMerchantStatusEnum.ENABLE", "Merchant is enabled", BadgeColor.SUCCESS_PRIMARY),
        DISABLE(VaadinIcon.CLOSE_CIRCLE_O, "01", "AgentMerchantStatusEnum.DISABLE", "Merchant is disabled", BadgeColor.ERROR),
        CLOSE(VaadinIcon.CLOSE, "02", "AgentMerchantStatusEnum.CLOSE", "Merchant is closed", BadgeColor.ERROR_PRIMARY),

//        DEFAULT(VaadinIcon.QUESTION_CIRCLE,
//                "", "Test", "The status is unmapped",
//                BadgeColor.ERROR)
        ;

        private static final Map<String, MerchantStatusEnum> BY_KEY = new HashMap<>();
        private static final List<MerchantStatusEnum> MERCHANT_STATUS_ENUMS;

        static {
            for (MerchantStatusEnum agentStatusEnum : values()) {
                BY_KEY.put(agentStatusEnum.key, agentStatusEnum);
            }
            MERCHANT_STATUS_ENUMS = new ArrayList<MerchantStatusEnum>(EnumSet.allOf(MerchantStatusEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        MerchantStatusEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case ENABLE:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case DISABLE:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
                case CLOSE:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static MerchantStatusEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, MerchantStatusEnum.DEFAULT);
        }

        public static List<MerchantStatusEnum> listOfValues() {
            return MERCHANT_STATUS_ENUMS;
        }
    }

    public enum IdentificationTypeEnum {
        PASSPORT(VaadinIcon.CHECK, "passport", "KYCMonitoring.passport", "Passport", BadgeColor.SUCCESS_PRIMARY),
        NATIONALITYID(VaadinIcon.CLOSE_CIRCLE_O, "nationalityid", "KYCMonitoring.nationalityid", "Nationality Id", BadgeColor.SUCCESS_PRIMARY),
        LICENSE(VaadinIcon.CLOSE, "license", "KYCMonitoring.license", "License", BadgeColor.SUCCESS_PRIMARY),
        VOTER_CARD(VaadinIcon.CLOSE, "votercard", "KYCMonitoring.votercard", "License", BadgeColor.SUCCESS_PRIMARY),
        RESIDENTID(VaadinIcon.CLOSE, "residentid", "KYCMonitoring.residentid", "Resident Id", BadgeColor.SUCCESS_PRIMARY),

        DEFAULT(VaadinIcon.QUESTION_CIRCLE,
                "", "KYCMonitoring.UnmappedIdentificationType", "The status is unmapped",
                BadgeColor.ERROR);

        private static final Map<String, IdentificationTypeEnum> BY_KEY = new HashMap<>();
        private static final List<IdentificationTypeEnum> IDENTIFICATION_TYPE_ENUMS;

        static {
            for (IdentificationTypeEnum agentStatusEnum : values()) {
                BY_KEY.put(agentStatusEnum.key, agentStatusEnum);
            }
            IDENTIFICATION_TYPE_ENUMS = new ArrayList<IdentificationTypeEnum>(EnumSet.allOf(IdentificationTypeEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        IdentificationTypeEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case LICENSE:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static IdentificationTypeEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, IdentificationTypeEnum.DEFAULT);
        }

        public static List<IdentificationTypeEnum> listOfValues() {
            return IDENTIFICATION_TYPE_ENUMS;
        }
    }

    public enum KYCFieldsEnum {
        FIRST_NAME(VaadinIcon.CLIPBOARD_CROSS, "FIRST_NAME", "KYCUpdateReasonEnum.INCOMPLETE_FIRST_NAME", "Passport", BadgeColor.NORMAL_PRIMARY),
        LAST_NAME(VaadinIcon.CLIPBOARD_CROSS, "LAST_NAME", "KYCUpdateReasonEnum.INCOMPLETE_LAST_NAME", "Passport", BadgeColor.NORMAL_PRIMARY),
        EMAIL_ID(VaadinIcon.CLIPBOARD_CROSS, "EMAIL_ID", "KYCUpdateReasonEnum.INCOMPLETE_EMAIL_ID", "Passport", BadgeColor.NORMAL_PRIMARY),
        MOBILE_NUMBER(VaadinIcon.CLIPBOARD_CROSS, "MOBILE_NUMBER", "KYCUpdateReasonEnum.INCOMPLETE_MOBILE_NUMBER", "Passport", BadgeColor.NORMAL_PRIMARY),
        IDENTIFICATION_ID(VaadinIcon.CLIPBOARD_CROSS, "IDENTIFICATION_ID", "KYCUpdateReasonEnum.INCOMPLETE_IDENTIFICATION_ID", "Passport", BadgeColor.NORMAL_PRIMARY),
        IDENTIFICATION_FRONT_PIC(VaadinIcon.CLIPBOARD_CROSS, "IDENTIFICATION_FRONT_PIC", "KYCUpdateReasonEnum.INCOMPLETE_IDENTIFICATION_FRONT_PIC", "Passport", BadgeColor.NORMAL_PRIMARY),
        IDENTIFICATION_BACK_PICTURE(VaadinIcon.CLIPBOARD_CROSS, "IDENTIFICATION_BACK_PICTURE", "KYCUpdateReasonEnum.INCOMPLETE_IDENTIFICATION_BACK_PICTURE", "Passport", BadgeColor.NORMAL_PRIMARY),
        IDENTIFICATION_CUSTOMER_PICTURE(VaadinIcon.CLIPBOARD_CROSS, "IDENTIFICATION_CUSTOMER_PICTURE", "KYCUpdateReasonEnum.INCOMPLETE_IDENTIFICATION_CUSTOMER_PICTURE", "Passport", BadgeColor.NORMAL_PRIMARY),
        COMPLETE_KYC(VaadinIcon.CHECK, "COMPLETE_KYC", "KYCUpdateReasonEnum.COMPLETE_KYC", "Complete", BadgeColor.SUCCESS_PRIMARY),

//        DEFAULT(VaadinIcon.QUESTION_CIRCLE,
//                "", "KYCMonitoring.UnmappedIdentificationType", "The status is unmapped",
//                BadgeColor.ERROR)
        ;

        private static final Map<String, KYCFieldsEnum> BY_KEY = new HashMap<>();
        private static final List<KYCFieldsEnum> KYC_FIELDS_ENUMS;

        static {
            for (KYCFieldsEnum kycStatusEnum : values()) {
                BY_KEY.put(kycStatusEnum.key, kycStatusEnum);
            }
            KYC_FIELDS_ENUMS = new ArrayList<KYCFieldsEnum>(EnumSet.allOf(KYCFieldsEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        KYCFieldsEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case COMPLETE_KYC:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static KYCFieldsEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, KYCFieldsEnum.DEFAULT);
        }

        public static List<KYCFieldsEnum> listOfValues() {
            return KYC_FIELDS_ENUMS;
        }
    }

    public enum KYCApprovedDeclinedEnum {
        APPROVED_KYC(VaadinIcon.CLIPBOARD_CROSS, "1", "KYCApprovedDeclinedEnum.ApproveKyc", "Approved Kyc", BadgeColor.NORMAL_PRIMARY),
        INCOMPLETE_KYC(VaadinIcon.CLIPBOARD_CROSS, "0", "KYCApprovedDeclinedEnum.IncompleteKyc", "Incomplete Kyc Information", BadgeColor.NORMAL_PRIMARY),
//        DEFAULT(VaadinIcon.QUESTION_CIRCLE,"", "KYCMonitoring.UnmappedIdentificationType", "The status is unmapped",BadgeColor.ERROR)
        ;

        private static final Map<String, KYCApprovedDeclinedEnum> BY_KEY = new HashMap<>();
        private static final List<KYCApprovedDeclinedEnum> KYC_APPROVED_DECLINE_ENUMS;

        static {
            for (KYCApprovedDeclinedEnum kycStatusEnum : values()) {
                BY_KEY.put(kycStatusEnum.key, kycStatusEnum);
            }
            KYC_APPROVED_DECLINE_ENUMS = new ArrayList<KYCApprovedDeclinedEnum>(EnumSet.allOf(KYCApprovedDeclinedEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        KYCApprovedDeclinedEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case APPROVED_KYC:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static KYCApprovedDeclinedEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, KYCApprovedDeclinedEnum.DEFAULT);
        }

        public static List<KYCApprovedDeclinedEnum> listOfValues() {
            return KYC_APPROVED_DECLINE_ENUMS;
        }
    }

    public enum KYCRegistrationType {
        SELF_REGISTRATION(VaadinIcon.CLIPBOARD_CROSS, "0", "KYCRegistrationType.SELF_REGISTRATION", "Self Registered Customer", BadgeColor.NORMAL_PRIMARY),
        AGENT_REGISTRATION(VaadinIcon.CLIPBOARD_CROSS, "1", "KYCRegistrationType.AGENT_REGISTRATION", "Agent Registered Customer", BadgeColor.NORMAL_PRIMARY),
        DEFAULT(VaadinIcon.QUESTION_CIRCLE, "", "KYCMonitoring.UnmappedIdentificationType", "The status is unmapped", BadgeColor.ERROR);

        private static final Map<String, KYCRegistrationType> BY_KEY = new HashMap<>();
        private static final List<KYCRegistrationType> KYC_REGISTRATION_TYPE_ENUMS;

        static {
            for (KYCRegistrationType kycStatusEnum : values()) {
                BY_KEY.put(kycStatusEnum.key, kycStatusEnum);
            }
            KYC_REGISTRATION_TYPE_ENUMS = new ArrayList<KYCRegistrationType>(EnumSet.allOf(KYCRegistrationType.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        KYCRegistrationType(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case AGENT_REGISTRATION:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static KYCRegistrationType valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, KYCRegistrationType.DEFAULT);
        }

        public static List<KYCRegistrationType> listOfValues() {
            return KYC_REGISTRATION_TYPE_ENUMS;
        }
    }

    public enum KYCStatusEnum {
        SIMPLE(VaadinIcon.CHECK, "Simple", "KYCStatusEnum.Simple", "Simple", BadgeColor.NORMAL_PRIMARY),
        PREMIUM(VaadinIcon.CHECK, "Premium", "KYCStatusEnum.Premium", "Premium", BadgeColor.NORMAL_PRIMARY);

//        PARTIAL(VaadinIcon.CHECK, "PARTIAL", "KYCStatusEnum.PARTIAL", "Passport", BadgeColor.NORMAL_PRIMARY),
//        COMPLETE(VaadinIcon.CLOSE_CIRCLE_O, "COMPLETE", "KYCStatusEnum.COMPLETED", "Complete", BadgeColor.SUCCESS_PRIMARY),
//
//        DEFAULT(VaadinIcon.QUESTION_CIRCLE,
//                "", "KYCMonitoring.UnmappedIdentificationType", "The status is unmapped",
//                BadgeColor.ERROR);

        private static final Map<String, KYCStatusEnum> BY_KEY = new HashMap<>();
        private static final List<KYCStatusEnum> KYC_STATUS_ENUMS;

        static {
            for (KYCStatusEnum kycStatusEnum : values()) {
                BY_KEY.put(kycStatusEnum.key, kycStatusEnum);
            }
            KYC_STATUS_ENUMS = new ArrayList<KYCStatusEnum>(EnumSet.allOf(KYCStatusEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        KYCStatusEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case PREMIUM:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static KYCStatusEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, KYCStatusEnum.DEFAULT);
        }

        public static List<KYCStatusEnum> listOfValues() {
            return KYC_STATUS_ENUMS;
        }
    }

    public enum CMSCustomerStatus {
        ACTIVE(VaadinIcon.CLIPBOARD_CROSS, "00", "CMSCustomerStatus.ACTIVE", "Active Customer", BadgeColor.NORMAL_PRIMARY),
        TEMP_BLOCK(VaadinIcon.CLIPBOARD_CROSS, "01", "CMSCustomerStatus.TempBlock", "TempBlock", BadgeColor.ERROR),
        PERMANENT_BLOCK(VaadinIcon.CLIPBOARD_CROSS, "02", "CMSCustomerStatus.PermanentBlock", "PermanentBlock", BadgeColor.ERROR),
        FAILED_LOGIN_ATTEMPTS_BLOCK(VaadinIcon.CLIPBOARD_CROSS, "05", "CMSCustomerStatus.FailedLoginAttempsBlock", "FailedLoginAttempsBlock", BadgeColor.ERROR),
        INVALIDFIRSTLOGIN(VaadinIcon.CLIPBOARD_CROSS,  "08" ,"CMSCustomerStatus.FIRST_LOGIN","INVALID First Login", BadgeColor.ERROR), // Added by Affan on 19-July-23
        DISABLED_FOR_UPDATE_MOBIILE(VaadinIcon.CLIPBOARD_CROSS, "10", "CMSCustomerStatus.DisabledForUpdateMobile", "DisabledForUpdateMobile", BadgeColor.ERROR),
        DEFAULT(VaadinIcon.QUESTION_CIRCLE, "", "KYCMonitoring.UnmappedIdentificationType", "The status is unmapped", BadgeColor.ERROR);

        private static final Map<String, CMSCustomerStatus> BY_KEY = new HashMap<>();
        private static final List<CMSCustomerStatus> CMS_CUSTOMER_STATUS_ENUMS;

        static {
            for (CMSCustomerStatus kycStatusEnum : values()) {
                BY_KEY.put(kycStatusEnum.key, kycStatusEnum);
            }
            CMS_CUSTOMER_STATUS_ENUMS = new ArrayList<CMSCustomerStatus>(EnumSet.allOf(CMSCustomerStatus.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        CMSCustomerStatus(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case ACTIVE:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createDisabledIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static CMSCustomerStatus valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, CMSCustomerStatus.DEFAULT);
        }

        public static List<CMSCustomerStatus> listOfValues() {
            return CMS_CUSTOMER_STATUS_ENUMS;
        }
    }

    public enum CurrencyEnum {
        USD(VaadinIcon.CLIPBOARD_CROSS, "840", "CurrencyEnum.USD", "USD", BadgeColor.NORMAL_PRIMARY),
        CDF(VaadinIcon.CLIPBOARD_CROSS, "976", "CurrencyEnum.CDF", "CDF", BadgeColor.CONTRAST_PRIMARY),
//        DEFAULT(VaadinIcon.QUESTION_CIRCLE,"", "CurrencyEnum.UnmappedCurrency", "The currency is unmapped",BadgeColor.ERROR)
        ;

        private static final Map<String, CurrencyEnum> BY_KEY = new HashMap<>();
        private static final List<CurrencyEnum> CURRENCY_ENUMS;

        static {
            for (CurrencyEnum kycStatusEnum : values()) {
                BY_KEY.put(kycStatusEnum.key, kycStatusEnum);
            }
            CURRENCY_ENUMS = new ArrayList<CurrencyEnum>(EnumSet.allOf(CurrencyEnum.class));
        }

        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        CurrencyEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case USD:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createDisabledIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static CurrencyEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, CurrencyEnum.DEFAULT);
        }

        public static List<CurrencyEnum> listOfValues() {
            return CURRENCY_ENUMS;
        }
    }

    public enum AccountTypes {
        MAIN_ACCOUNT_VALUE(VaadinIcon.CLIPBOARD_CROSS, "0", "AccountTypes.MAIN_ACCOUNT_VALUE", "USD", BadgeColor.NORMAL_PRIMARY),
        SUBSIDIARY_ACCOUNT_VALUE(VaadinIcon.CLIPBOARD_CROSS, "1", "AccountTypes.SUBSIDIARY_ACCOUNT_VALUE", "USD", BadgeColor.NORMAL_PRIMARY),
        CARD_VALUE(VaadinIcon.CLIPBOARD_CROSS, "2", "AccountTypes.CARD_VALUE", "USD", BadgeColor.NORMAL_PRIMARY),
        SAVING_VALUE(VaadinIcon.CLIPBOARD_CROSS, "10", "AccountTypes.SAVING_VALUE", "USD", BadgeColor.NORMAL_PRIMARY),
        CURRENT_VALUE(VaadinIcon.CLIPBOARD_CROSS, "20", "AccountTypes.CURRENT_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        CREDIT_VALUE(VaadinIcon.CLIPBOARD_CROSS, "30", "AccountTypes.CREDIT_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        UNIVERSAL_VALUE(VaadinIcon.CLIPBOARD_CROSS, "40", "AccountTypes.UNIVERSAL_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        DEPOSIT_VALUE(VaadinIcon.CLIPBOARD_CROSS, "13", "AccountTypes.DEPOSIT_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        UNKNOWN_VALUE(VaadinIcon.CLIPBOARD_CROSS, "-1", "AccountTypes.UNKNOWN_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        TARJIHI_VALUE(VaadinIcon.CLIPBOARD_CROSS, "3", "AccountTypes.TARJIHI_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        WALLET_VALUE(VaadinIcon.CLIPBOARD_CROSS, "50", "AccountTypes.WALLET_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        LEVEL_ZERO_VALUE(VaadinIcon.CLIPBOARD_CROSS, "0", "AccountTypes.LEVEL_ZERO_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        LEVEL_ONE_VALUE(VaadinIcon.CLIPBOARD_CROSS, "1", "AccountTypes.LEVEL_ONE_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        LEVEL_TWO_VALUE(VaadinIcon.CLIPBOARD_CROSS, "2", "AccountTypes.LEVEL_TWO_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        CAT_PROV_VALUE(VaadinIcon.CLIPBOARD_CROSS, "PROV", "AccountTypes.CAT_PROV_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        CAT_LINKED_VALUE(VaadinIcon.CLIPBOARD_CROSS, "LINK", "AccountTypes.CAT_LINKED_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        CAT_WALLET_VALUE(VaadinIcon.CLIPBOARD_CROSS, "WLLT", "AccountTypes.CAT_WALLET_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        CAT_AGNT_VALUE(VaadinIcon.CLIPBOARD_CROSS, "AGNT_WLLT", "AccountTypes.CAT_AGNT_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        CAT_AGNT_COMM_VALUE(VaadinIcon.CLIPBOARD_CROSS, "AGNT_COMM_WLLT", "AccountTypes.CAT_AGNT_COMM_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        CAT_MERCH_WALLET_VALUE(VaadinIcon.CLIPBOARD_CROSS, "MERCH_WLLT", "AccountTypes.CAT_MERCH_WALLET_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        CAT_BILLER_WLLT_VALUE(VaadinIcon.CLIPBOARD_CROSS, "BILLER_WLLT", "AccountTypes.CAT_BILLER_WLLT_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
        CAT_SETTLEMENT_WLLT_VALUE(VaadinIcon.CLIPBOARD_CROSS, "SETT_WLLT", "AccountTypes.CAT_SETTLEMENT_WLLT_VALUE", "CDF", BadgeColor.CONTRAST_PRIMARY),
//        DEFAULT(VaadinIcon.QUESTION_CIRCLE,"", "AccountTypes.UnmappedType", "The currency is unmapped",BadgeColor.ERROR)
        ;

        private static final Map<String, AccountTypes> BY_KEY = new HashMap<>();
        private static final List<AccountTypes> ACCOUNT_TYPES_ENUMS;

        static {
            for (AccountTypes kycStatusEnum : values()) {
                BY_KEY.put(kycStatusEnum.key, kycStatusEnum);
            }
            ACCOUNT_TYPES_ENUMS = new ArrayList<AccountTypes>(EnumSet.allOf(AccountTypes.class));
        }

        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        AccountTypes(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
//                case USD:
//                    icon = UIUtils.createSuccessIcon(this.icon);
//                    break;

                default:
                    icon = UIUtils.createDisabledIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static AccountTypes valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, AccountTypes.DEFAULT);
        }

        public static List<AccountTypes> listOfValues() {
            return ACCOUNT_TYPES_ENUMS;
        }
    }

    public enum KycNotificationConfigurationRecieverPointEnum {
        SMS(VaadinIcon.CLIPBOARD_CROSS, "1", "KycNotificationConfigurationRecieverPointEnum.SMS", "SMS", BadgeColor.NORMAL_PRIMARY),
        NOTIFICATION(VaadinIcon.CLIPBOARD_CROSS, "2", "KycNotificationConfigurationRecieverPointEnum.NOTIFICATION", "Notification", BadgeColor.NORMAL_PRIMARY),
        SMS_AND_NOTIFICATION(VaadinIcon.CLIPBOARD_CROSS, "3", "KycNotificationConfigurationRecieverPointEnum.SMS_AND_NOTIFICATION", "SMS and notification", BadgeColor.NORMAL_PRIMARY),;

        private static final Map<String, KycNotificationConfigurationRecieverPointEnum> BY_KEY = new HashMap<>();
        private static final List<KycNotificationConfigurationRecieverPointEnum> NOTIFICATION_REVIEVER_ENUMS;

        static {
            for (KycNotificationConfigurationRecieverPointEnum kycStatusEnum : values()) {
                BY_KEY.put(kycStatusEnum.key, kycStatusEnum);
            }
            NOTIFICATION_REVIEVER_ENUMS = new ArrayList<KycNotificationConfigurationRecieverPointEnum>(EnumSet.allOf(KycNotificationConfigurationRecieverPointEnum.class));
        }

        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        KycNotificationConfigurationRecieverPointEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
//                case USD:
//                    icon = UIUtils.createSuccessIcon(this.icon);
//                    break;

                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static KycNotificationConfigurationRecieverPointEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, KycNotificationConfigurationRecieverPointEnum.SMS);
        }

        public static List<KycNotificationConfigurationRecieverPointEnum> listOfValues() {
            return NOTIFICATION_REVIEVER_ENUMS;
        }
    }

    public enum ReportInfoFileExtensionEnum {

        TXT(VaadinIcon.CLIPBOARD_CROSS, "TXT", "TXT", "TXT", BadgeColor.NORMAL_PRIMARY),
        XLS(VaadinIcon.CLIPBOARD_CROSS, "XLS", "XLS", "XLS", BadgeColor.NORMAL_PRIMARY),
        TXT_PGP(VaadinIcon.CLIPBOARD_CROSS, "TXT.PGP", "TXT_PGP", "TXT_PGP", BadgeColor.NORMAL_PRIMARY),;

        private static final Map<String, ReportInfoFileExtensionEnum> BY_KEY = new HashMap<>();
        private static final List<ReportInfoFileExtensionEnum> REPORT_INFO_FILE_EXTENSION_ENUM_LIST;

        static {
            for (ReportInfoFileExtensionEnum reportext : values()) {
                BY_KEY.put(reportext.key, reportext);
            }
            REPORT_INFO_FILE_EXTENSION_ENUM_LIST = new ArrayList<ReportInfoFileExtensionEnum>(EnumSet.allOf(ReportInfoFileExtensionEnum.class));
        }

        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        ReportInfoFileExtensionEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
//                case USD:
//                    icon = UIUtils.createSuccessIcon(this.icon);
//                    break;

                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static ReportInfoFileExtensionEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, ReportInfoFileExtensionEnum.XLS);
        }

        public static List<ReportInfoFileExtensionEnum> listOfValues() {
            return REPORT_INFO_FILE_EXTENSION_ENUM_LIST;
        }
    }


    public enum ChannelProtocolEnum {

        UNIONPAY(VaadinIcon.SAFE, "UnionPay", "ChannelProtocolEnum.UNIONPAY", "UnionPay", BadgeColor.NORMAL_PRIMARY),
        TPSP87(VaadinIcon.SAFE, "Tpsp87", "ChannelProtocolEnum.TPSP87", "Tpsp87", BadgeColor.NORMAL_PRIMARY),
        TPSPUI(VaadinIcon.SAFE, "TpspUI", "ChannelProtocolEnum.TPSPUI", "TpspUI", BadgeColor.NORMAL_PRIMARY),
        UI(VaadinIcon.SAFE, "UI", "ChannelProtocolEnum.UI", "UI", BadgeColor.NORMAL_PRIMARY),
        VISASMS(VaadinIcon.SAFE, "VisaSMS", "ChannelProtocolEnum.VISASMS", "VisaSMS", BadgeColor.NORMAL_PRIMARY),
        WEBSERVICE(VaadinIcon.SAFE, "WebService", "ChannelProtocolEnum.WEBSERVICE", "WebService", BadgeColor.NORMAL_PRIMARY);


        private static final Map<String, ChannelProtocolEnum> BY_KEY = new HashMap<>();
        private static final List<ChannelProtocolEnum> ChannelProtocolEnum_LIST;

        static {
            for (ChannelProtocolEnum channelProtocol : values()) {
                BY_KEY.put(channelProtocol.key, channelProtocol);
            }
            ChannelProtocolEnum_LIST = new ArrayList<ChannelProtocolEnum>(EnumSet.allOf(ChannelProtocolEnum.class));
        }

        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        ChannelProtocolEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
//                case USD:
//                    icon = UIUtils.createSuccessIcon(this.icon);
//                    break;

                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static ChannelProtocolEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, ChannelProtocolEnum.UNIONPAY);
        }

        public static List<ChannelProtocolEnum> listOfValues() {
            return ChannelProtocolEnum_LIST;
        }
    }

    public enum YesNoEnum {
        YES(VaadinIcon.CLIPBOARD_CHECK, "1", "YesNoEnum.Yes", "True", BadgeColor.SUCCESS_PRIMARY),
        NO(VaadinIcon.CLIPBOARD_CROSS, "0", "YesNoEnum.No", "False", BadgeColor.ERROR_PRIMARY);

        private static final Map<String, YesNoEnum> BY_KEY = new HashMap<>();
        private static final List<YesNoEnum> YES_NO_ENUM_LIST;

        static {
            for (YesNoEnum yesNoEnum : values()) {
                BY_KEY.put(yesNoEnum.key, yesNoEnum);
            }
            YES_NO_ENUM_LIST = new ArrayList<YesNoEnum>(EnumSet.allOf(YesNoEnum.class));
        }

        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        YesNoEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case YES:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case NO:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static YesNoEnum valueOfKey(String key) {
            return BY_KEY.getOrDefault(key, YesNoEnum.NO);
        }

        public static List<YesNoEnum> listOfValues() {
            return YES_NO_ENUM_LIST;
        }
    }



    public enum YesNoEnumBoolean {
        YES(VaadinIcon.CLIPBOARD_CHECK, true, "YesNoEnum.Yes", "True", BadgeColor.SUCCESS_PRIMARY),
        NO(VaadinIcon.CLIPBOARD_CROSS, false, "YesNoEnum.No", "False", BadgeColor.ERROR_PRIMARY);

        private static final Map<Boolean, YesNoEnumBoolean> BY_KEY = new HashMap<>();
        private static final List<YesNoEnumBoolean> YES_NO_ENUM_LIST;

        static {
            for (YesNoEnumBoolean yesNoEnum : values()) {
                BY_KEY.put(yesNoEnum.key, yesNoEnum);
            }
            YES_NO_ENUM_LIST = new ArrayList<YesNoEnumBoolean>(EnumSet.allOf(YesNoEnumBoolean.class));

        }


        private VaadinIcon icon;
        private Boolean key;
        private String name;
        private String desc;
        private BadgeColor theme;

        YesNoEnumBoolean(VaadinIcon icon, Boolean key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case YES:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case NO:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public Boolean getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static YesNoEnumBoolean valueOfKey(Boolean key) {
            return BY_KEY.getOrDefault(key, YesNoEnumBoolean.NO);
        }

        public static List<YesNoEnumBoolean> listOfValues() {
            return YES_NO_ENUM_LIST;
        }
    }



    public enum ChannelTypeEnum {

        Bank(VaadinIcon.SAFE, "Bank", "ChannelTypeEnum.Bank", "Bank", BadgeColor.NORMAL_PRIMARY),
        Channel(VaadinIcon.SAFE, "Channel", "ChannelTypeEnum.Channel", "Channel", BadgeColor.NORMAL_PRIMARY),
        HSM(VaadinIcon.SAFE, "HSM", "ChannelTypeEnum.HSM", "HSM", BadgeColor.NORMAL_PRIMARY),
        CARD_BASED(VaadinIcon.SAFE, "CARD_BASED", "ChannelTypeEnum.CardBased", "CARD_BASED", BadgeColor.NORMAL_PRIMARY),
        Webserver(VaadinIcon.SAFE, "Webserver", "ChannelTypeEnum.WebServer", "Webserver", BadgeColor.NORMAL_PRIMARY),
        Webservice(VaadinIcon.SAFE, "Webservice", "ChannelTypeEnum.WebService", "Webservice", BadgeColor.NORMAL_PRIMARY);


        private static final Map<String, ChannelTypeEnum> BY_KEY = new HashMap<>();
        private static final List<ChannelTypeEnum> ChannelTypeEnum_List;

        static {
            for (ChannelTypeEnum channeltype : values()) {
                BY_KEY.put(channeltype.key, channeltype);
            }
            ChannelTypeEnum_List = new ArrayList<ChannelTypeEnum>(EnumSet.allOf(ChannelTypeEnum.class));
        }

        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        ChannelTypeEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
//                case USD:
//                    icon = UIUtils.createSuccessIcon(this.icon);
//                    break;

                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static ChannelTypeEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, ChannelTypeEnum.Bank);
        }

        public static List<ChannelTypeEnum> listOfValues() {
            return ChannelTypeEnum_List;
        }
    }


    public enum ChannelNetworkTypeEnum {

        In(VaadinIcon.CLIPBOARD_CHECK, "in", "ChannelNetworkTypeEnum.In", "In", BadgeColor.SUCCESS_PRIMARY),
        Out(VaadinIcon.CLIPBOARD_CROSS, "out", "ChannelNetworkTypeEnum.Out", "Out", BadgeColor.ERROR_PRIMARY);

        private static final Map<String, ChannelNetworkTypeEnum> BY_KEY = new HashMap<>();
        private static final List<ChannelNetworkTypeEnum> ChannelNetworkTypeEnum_LIST;

        static {
            for (ChannelNetworkTypeEnum channelNetworkTypeEnum : values()) {
                BY_KEY.put(channelNetworkTypeEnum.key, channelNetworkTypeEnum);
            }
            ChannelNetworkTypeEnum_LIST = new ArrayList<ChannelNetworkTypeEnum>(EnumSet.allOf(ChannelNetworkTypeEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        ChannelNetworkTypeEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static ChannelNetworkTypeEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, ChannelNetworkTypeEnum.Out);
        }

        public static List<ChannelNetworkTypeEnum> listOfValues() {
            return ChannelNetworkTypeEnum_LIST;
        }
    }


    public enum ChannelMethodEnum {

        AnotherSocket(VaadinIcon.CLIPBOARD_CHECK, "AnotherSocket", "ChannelMethod.AnotherSocket", "AnotherSocket", BadgeColor.SUCCESS_PRIMARY),
        SameSocket(VaadinIcon.CLIPBOARD, "SameSocket", "ChannelMethod.SameSocket", "SameSocket", BadgeColor.NORMAL_PRIMARY);

        private static final Map<String, ChannelMethodEnum> BY_KEY = new HashMap<>();
        private static final List<ChannelMethodEnum> CHANNEL_METHOD;

        static {
            for (ChannelMethodEnum channelMethodEnum : values()) {
                BY_KEY.put(channelMethodEnum.key, channelMethodEnum);
            }
            CHANNEL_METHOD = new ArrayList<ChannelMethodEnum>(EnumSet.allOf(ChannelMethodEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        ChannelMethodEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static ChannelMethodEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, ChannelMethodEnum.SameSocket);
        }

        public static List<ChannelMethodEnum> listOfValues() {
            return CHANNEL_METHOD;
        }
    }


    public enum HsmTypeEnum {

        Safenet(VaadinIcon.CLIPBOARD_CHECK, "Safenet", "HsmTypeEnum.Safenet", "Safenet", BadgeColor.SUCCESS_PRIMARY),
        Thales(VaadinIcon.CLIPBOARD, "Thales", "HsmTypeEnum.Thales", "Thales", BadgeColor.NORMAL_PRIMARY);

        private static final Map<String, HsmTypeEnum> BY_KEY = new HashMap<>();
        private static final List<HsmTypeEnum> HSM_TYPE_ENUM_LIST;

        static {
            for (HsmTypeEnum hsmTypeEnum : values()) {
                BY_KEY.put(hsmTypeEnum.key, hsmTypeEnum);
            }
            HSM_TYPE_ENUM_LIST = new ArrayList<HsmTypeEnum>(EnumSet.allOf(HsmTypeEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        HsmTypeEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static HsmTypeEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, HsmTypeEnum.Safenet);
        }

        public static List<HsmTypeEnum> listOfValues() {
            return HSM_TYPE_ENUM_LIST;
        }
    }


    public enum EndPointEnum {

        SWITCH(VaadinIcon.CLIPBOARD_CHECK, "SWITCH", "EndPoint.SWITCH", "SWITCH", BadgeColor.SUCCESS_PRIMARY),
        POS(VaadinIcon.CLIPBOARD, "POS", "EndPoint.POS", "POS", BadgeColor.NORMAL_PRIMARY),
        ATM(VaadinIcon.CLIPBOARD_CHECK, "ATM", "EndPoint.ATM", "ATM", BadgeColor.SUCCESS_PRIMARY),
        UI(VaadinIcon.CLIPBOARD, "UI", "EndPoint.UI", "UI", BadgeColor.NORMAL_PRIMARY);

        private static final Map<String, EndPointEnum> BY_KEY = new HashMap<>();
        private static final List<EndPointEnum> END_POINT_ENUM_LIST;

        static {
            for (EndPointEnum endPointEnum : values()) {
                BY_KEY.put(endPointEnum.key, endPointEnum);
            }
            END_POINT_ENUM_LIST = new ArrayList<EndPointEnum>(EnumSet.allOf(EndPointEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        EndPointEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static EndPointEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, EndPointEnum.SWITCH);
        }

        public static List<EndPointEnum> listOfValues() {
            return END_POINT_ENUM_LIST;
        }
    }

    public enum MessageInterfaceTypeEnum {

        Single(VaadinIcon.CLIPBOARD_CHECK, "Single", "MessageInterfaceType.Single", "Single", BadgeColor.SUCCESS_PRIMARY),
        Dual(VaadinIcon.CLIPBOARD, "Dual", "MessageInterfaceType.Dual", "Dual", BadgeColor.NORMAL_PRIMARY);

        private static final Map<String, MessageInterfaceTypeEnum> BY_KEY = new HashMap<>();
        private static final List<MessageInterfaceTypeEnum> MESSAGE_INTERFACE_TYPE_ENUM_LIST;

        static {
            for (MessageInterfaceTypeEnum messageInterfaceTypeEnum: values()) {
                BY_KEY.put(messageInterfaceTypeEnum.key, messageInterfaceTypeEnum);
            }
            MESSAGE_INTERFACE_TYPE_ENUM_LIST = new ArrayList<MessageInterfaceTypeEnum>(EnumSet.allOf(MessageInterfaceTypeEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        MessageInterfaceTypeEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static MessageInterfaceTypeEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, MessageInterfaceTypeEnum.Single);
        }

        public static List<MessageInterfaceTypeEnum> listOfValues() {
            return MESSAGE_INTERFACE_TYPE_ENUM_LIST;
        }
    }

    public enum OriginatorChannelIDEnum {

       channelMelliIn(VaadinIcon.CLIPBOARD_CHECK, "0003", "OriginatorChannelID.channelMelliIn", "channelMelliIn", BadgeColor.SUCCESS_PRIMARY),
       CMSOut(VaadinIcon.CLIPBOARD_CHECK, "0004", "OriginatorChannelID.CMSOut", "CMSOut", BadgeColor.SUCCESS_PRIMARY),
       CMSIn(VaadinIcon.CLIPBOARD_CHECK, "0005", "OriginatorChannelID.CMSIn", "CMSIn", BadgeColor.SUCCESS_PRIMARY),
       channelFnpEpayOutA(VaadinIcon.CLIPBOARD_CHECK, "0006", "OriginatorChannelID.channelFnpEpayOutA", "channelFnpEpayOutA", BadgeColor.SUCCESS_PRIMARY),
       channelFnpEpayInA(VaadinIcon.CLIPBOARD_CHECK, "0007", "OriginatorChannelID.channelFnpEpayInA", "channelFnpEpayInA", BadgeColor.SUCCESS_PRIMARY),
       channelPos87InA(VaadinIcon.CLIPBOARD_CHECK, "0008", "OriginatorChannelID.channelPos87InA", "channelPos87InA", BadgeColor.SUCCESS_PRIMARY),
       channelNDCProcachInA(VaadinIcon.CLIPBOARD_CHECK, "0009", "OriginatorChannelID.channelNDCProcachInA", "channelNDCProcachInA", BadgeColor.SUCCESS_PRIMARY),
       channelUI(VaadinIcon.CLIPBOARD_CHECK, "0010", "OriginatorChannelID.channelUI", "channelUI", BadgeColor.SUCCESS_PRIMARY),
       pos87HDLC(VaadinIcon.CLIPBOARD_CHECK, "0011", "OriginatorChannelID.pos87HDLC", "pos87HDLC", BadgeColor.SUCCESS_PRIMARY),
       pos87HDLC2(VaadinIcon.CLIPBOARD_CHECK, "0012", "OriginatorChannelID.pos87HDLC2", "pos87HDLC2", BadgeColor.SUCCESS_PRIMARY),
       posInfotechMeganac(VaadinIcon.CLIPBOARD_CHECK, "0013", "OriginatorChannelID.posInfotechMeganac", "posInfotechMeganac", BadgeColor.SUCCESS_PRIMARY),
       posInfotech(VaadinIcon.CLIPBOARD_CHECK, "0014", "OriginatorChannelID.posInfotech", "posInfotech", BadgeColor.SUCCESS_PRIMARY),
       posInfotechHDLC(VaadinIcon.CLIPBOARD_CHECK, "0015", "OriginatorChannelID.posInfotechHDLC", "posInfotechHDLC", BadgeColor.SUCCESS_PRIMARY),
       posInfotechHDLC2(VaadinIcon.CLIPBOARD_CHECK, "0016", "OriginatorChannelID.posInfotechHDLC2", "posInfotechHDLC2", BadgeColor.SUCCESS_PRIMARY),
       posInfotechGPRS(VaadinIcon.CLIPBOARD_CHECK, "0017", "OriginatorChannelID.posInfotechGPRS", "posInfotechGPRS", BadgeColor.SUCCESS_PRIMARY),
       Apacs70(VaadinIcon.CLIPBOARD_CHECK, "0018", "OriginatorChannelID.Apacs70", "Apacs70", BadgeColor.SUCCESS_PRIMARY),
       Apacs70Secure(VaadinIcon.CLIPBOARD_CHECK, "0019", "OriginatorChannelID.Apacs70Secure", "Apacs70Secure", BadgeColor.SUCCESS_PRIMARY),
       Apacs70SecureHDLC(VaadinIcon.CLIPBOARD_CHECK, "0020", "OriginatorChannelID.Apacs70SecureHDLC", "Apacs70SecureHDLC", BadgeColor.SUCCESS_PRIMARY),
       Apacs70GPRS(VaadinIcon.CLIPBOARD_CHECK, "0021", "OriginatorChannelID.Apacs70GPRS", "Apacs70GPRS", BadgeColor.SUCCESS_PRIMARY),
       Apacs70NCC(VaadinIcon.CLIPBOARD_CHECK, "0022", "OriginatorChannelID.Apacs70NCC", "Apacs70NCC", BadgeColor.SUCCESS_PRIMARY),
       Apacs70NCC2(VaadinIcon.CLIPBOARD_CHECK, "0023", "OriginatorChannelID.Apacs70NCC2", "Apacs70NCC2", BadgeColor.SUCCESS_PRIMARY),
       Apacs70Meganac(VaadinIcon.CLIPBOARD_CHECK, "0024", "OriginatorChannelID.Apacs70Meganac", "Apacs70Meganac", BadgeColor.SUCCESS_PRIMARY),
       pinpadApacs(VaadinIcon.CLIPBOARD_CHECK, "0025", "OriginatorChannelID.pinpadApacs", "pinpadApacs", BadgeColor.SUCCESS_PRIMARY),
       kioskSanatRayaneh(VaadinIcon.CLIPBOARD_CHECK, "0026", "OriginatorChannelID.kioskSanatRayaneh", "kioskSanatRayaneh", BadgeColor.SUCCESS_PRIMARY),
       kioskAderan(VaadinIcon.CLIPBOARD_CHECK, "0027", "OriginatorChannelID.kioskAderan", "kioskAderan", BadgeColor.SUCCESS_PRIMARY),
       cashDeposit(VaadinIcon.CLIPBOARD_CHECK, "0028", "OriginatorChannelID.cashDeposit", "cashDeposit", BadgeColor.SUCCESS_PRIMARY),
       channelSHETABOut(VaadinIcon.CLIPBOARD_CHECK, "0029", "OriginatorChannelID.channelSHETABOut", "channelSHETABOut", BadgeColor.SUCCESS_PRIMARY),
       channelSHETABIn(VaadinIcon.CLIPBOARD_CHECK, "0031", "OriginatorChannelID.channelSHETABIn", "channelSHETABIn", BadgeColor.SUCCESS_PRIMARY),
        VisaSMS(VaadinIcon.CLIPBOARD_CHECK, "0030", "OriginatorChannelID.VisaSMS", "VisaSMS", BadgeColor.SUCCESS_PRIMARY),
        UnionPay(VaadinIcon.CLIPBOARD_CHECK, "0046", "OriginatorChannelID.UnionPay", "UnionPay", BadgeColor.SUCCESS_PRIMARY),
        BankPasargadOut(VaadinIcon.CLIPBOARD_CHECK, "0001", "OriginatorChannelID.BankPasargadOut", "BankPasargadOut", BadgeColor.SUCCESS_PRIMARY),
        BankPasargadIn(VaadinIcon.CLIPBOARD_CHECK, "0002", "OriginatorChannelID.BankPasargadIn", "BankPasargadIn", BadgeColor.SUCCESS_PRIMARY),
        TpspUI(VaadinIcon.CLIPBOARD_CHECK, "9999", "OriginatorChannelID.TpspUI", "TpspUI", BadgeColor.SUCCESS_PRIMARY);

        private static final Map<String, OriginatorChannelIDEnum> BY_KEY = new HashMap<>();
        private static final List<OriginatorChannelIDEnum> ORIGINATOR_CHANNEL_ID_ENUM_LIST;

        static {
            for (OriginatorChannelIDEnum originatorChannelIDEnum : values()) {
                BY_KEY.put(originatorChannelIDEnum.key, originatorChannelIDEnum);
            }
            ORIGINATOR_CHANNEL_ID_ENUM_LIST = new ArrayList<OriginatorChannelIDEnum>(EnumSet.allOf(OriginatorChannelIDEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        OriginatorChannelIDEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createPrimaryIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static OriginatorChannelIDEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, OriginatorChannelIDEnum.VisaSMS);
        }

        public static List<OriginatorChannelIDEnum> listOfValues() {
            return ORIGINATOR_CHANNEL_ID_ENUM_LIST;
        }
    }

    public enum MTIEnum {

      NONE(VaadinIcon.CLIPBOARD_CHECK, "*", "MTI.*", "*", BadgeColor.SUCCESS_PRIMARY),
      AUTHORIZATION_REQUEST (VaadinIcon.CLIPBOARD_CHECK, "0100", "MTI.AUTHORIZATION_REQUEST", "0100", BadgeColor.SUCCESS_PRIMARY),
      AUTHORIZATION_RESPONSE (VaadinIcon.CLIPBOARD_CHECK, "0110", "MTI.AUTHORIZATION_RESPONSE", "0110", BadgeColor.SUCCESS_PRIMARY),
      FINANCIAL_REQUEST (VaadinIcon.CLIPBOARD_CHECK, "0200", "MTI.FINANCIAL_REQUEST", "0200", BadgeColor.SUCCESS_PRIMARY),
      FINANCIAL_ADVICE (VaadinIcon.CLIPBOARD_CHECK, "0220", "MTI.FINANCIAL_ADVICE", "0220", BadgeColor.SUCCESS_PRIMARY),
      FINANCIAL_ADVICE_REPEAT (VaadinIcon.CLIPBOARD_CHECK, "0221", "MTI.FINANCIAL_ADVICE_REPEAT", "0221", BadgeColor.SUCCESS_PRIMARY),
      FINANCIAL_RESPONSE (VaadinIcon.CLIPBOARD_CHECK, "0210", "MTI.FINANCIAL_RESPONSE", "0210", BadgeColor.SUCCESS_PRIMARY),
      FINANCIAL_ADVICEport_RESPONSE (VaadinIcon.CLIPBOARD_CHECK, "0230", "MTI.FINANCIAL_ADVICEport_RESPONSE", "0230", BadgeColor.SUCCESS_PRIMARY),
      REVERSAL_REQUEST (VaadinIcon.CLIPBOARD_CHECK, "0400", "MTI.REVERSAL_REQUEST", "0400", BadgeColor.SUCCESS_PRIMARY),
      REVERSAL_REQUEST_REPEAT(VaadinIcon.CLIPBOARD_CHECK, "0401", "MTI.REVERSAL_REQUEST_REPEAT", "0401", BadgeColor.SUCCESS_PRIMARY),
      REVERSAL_ADVICE(VaadinIcon.CLIPBOARD_CHECK, "0420", "MTI.REVERSAL_ADVICE", "0420", BadgeColor.SUCCESS_PRIMARY),
      REVERSAL_ADVICE_REPEAT(VaadinIcon.CLIPBOARD_CHECK, "0421", "MTI.REVERSAL_ADVICE_REPEAT", "0421", BadgeColor.SUCCESS_PRIMARY),
      REVERSAL_RESPONSE(VaadinIcon.CLIPBOARD_CHECK, "0410", "MTI.REVERSAL_RESPONSE", "0410", BadgeColor.SUCCESS_PRIMARY),
      REVERSAL_ADVICE_RESPONSE(VaadinIcon.CLIPBOARD_CHECK, "0430", "MTI.REVERSAL_ADVICE_RESPONSE", "0430", BadgeColor.SUCCESS_PRIMARY),
      NETWORK_MANAGEMENT_REQUEST(VaadinIcon.CLIPBOARD_CHECK, "0800", "MTI.NETWORK_MANAGEMENT_REQUEST", "0800", BadgeColor.SUCCESS_PRIMARY),
      NETWORK_MANAGEMENT_RESPONSE(VaadinIcon.CLIPBOARD_CHECK, "0810", "MTI.NETWORK_MANAGEMENT_RESPONSE", "0810", BadgeColor.SUCCESS_PRIMARY),
      NETWORK_MANAGEMENT_ADVICE(VaadinIcon.CLIPBOARD_CHECK, "0820", "MTI.NETWORK_MANAGEMENT_ADVICE", "0820", BadgeColor.SUCCESS_PRIMARY),
      NETWORK_MANAGEMENT_ADVICE_RESPONSE(VaadinIcon.CLIPBOARD_CHECK, "0830", "MTI.NETWORK_MANAGEMENT_ADVICE_RESPONSE", "0830", BadgeColor.SUCCESS_PRIMARY);

        private static final Map<String, MTIEnum> BY_KEY = new HashMap<>();
        private static final List<MTIEnum> MTI_ENUM_LIST;

        static {
            for (MTIEnum mtiEnum : values()) {
                BY_KEY.put(mtiEnum.key, mtiEnum);
            }
            MTI_ENUM_LIST = new ArrayList<MTIEnum>(EnumSet.allOf(MTIEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        MTIEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createPrimaryIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static MTIEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, MTIEnum.NONE);
        }

        public static List<MTIEnum> listOfValues() {
            return MTI_ENUM_LIST;
        }
    }

    public enum CheckerStatusEnum {

        Approved(VaadinIcon.CLIPBOARD, "00", "CheckerStatus.Approved", "Approved", BadgeColor.NORMAL_PRIMARY),
        Rejected(VaadinIcon.CLIPBOARD_CHECK, "02", "CheckerStatus.Rejected", "Rejected", BadgeColor.SUCCESS_PRIMARY),
        Review(VaadinIcon.CLIPBOARD, "03", "CheckerStatus.Review", "Review", BadgeColor.NORMAL_PRIMARY);

        private static final Map<String, CheckerStatusEnum> BY_KEY = new HashMap<>();
        private static final List<CheckerStatusEnum> CHECKER_STATUS_ENUM_LIST;

        static {
            for (CheckerStatusEnum checkerStatusEnum : values()) {
                BY_KEY.put(checkerStatusEnum.key, checkerStatusEnum);
            }
            CHECKER_STATUS_ENUM_LIST = new ArrayList<CheckerStatusEnum>(EnumSet.allOf(CheckerStatusEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        CheckerStatusEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static CheckerStatusEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, CheckerStatusEnum.Review);
        }

        public static List<CheckerStatusEnum> listOfValues() {
            return CHECKER_STATUS_ENUM_LIST;
        }
    }

    public enum OnlineEnum {

        OFFLINE(VaadinIcon.CLIPBOARD_CHECK, "0", "Status.Offline", "Offline", BadgeColor.SUCCESS_PRIMARY),
        ONLINE(VaadinIcon.CLIPBOARD, "1", "Status.Online", "Online", BadgeColor.NORMAL_PRIMARY);

        private static final Map<String, OnlineEnum> BY_KEY = new HashMap<>();
        private static final List<OnlineEnum> ONLINE_ENUM_LIST;

        static {
            for (OnlineEnum onlineEnum : values()) {
                BY_KEY.put(onlineEnum.key, onlineEnum);
            }
            ONLINE_ENUM_LIST = new ArrayList<OnlineEnum>(EnumSet.allOf(OnlineEnum.class));
        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        OnlineEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static OnlineEnum valueOfKey(String key) {
            return BY_KEY.get(key);
//            return BY_KEY.getOrDefault(key, OnlineEnum.OFFLINE);
        }

        public static List<OnlineEnum> listOfValues() {
            return ONLINE_ENUM_LIST;
        }
    }



    public enum CMS_Account_Types {
        Current(VaadinIcon.CLIPBOARD_CHECK, "10", "CMS_Account_Types.Current", "Current", BadgeColor.NORMAL_PRIMARY),
        Savings(VaadinIcon.CLIPBOARD_CHECK, "20", "CMS_Account_Types.Savings", "Savings", BadgeColor.NORMAL_PRIMARY);

        private static final Map<String, CMS_Account_Types> BY_KEY = new HashMap<>();
        private static final List<CMS_Account_Types> CMS_ACCOUNT_TYPES_LIST;

        static {
            for (CMS_Account_Types cms_account_types : values()) {
                BY_KEY.put(cms_account_types.key, cms_account_types);
            }
            CMS_ACCOUNT_TYPES_LIST = new ArrayList<CMS_Account_Types>(EnumSet.allOf(CMS_Account_Types.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        CMS_Account_Types(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                 default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static CMS_Account_Types valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, CMS_Account_Types.Current);
        }

        public static List<CMS_Account_Types> listOfValues() {
            return CMS_ACCOUNT_TYPES_LIST;
        }
    }


    public enum BillerStatus {
        Active(VaadinIcon.CLIPBOARD_CHECK, "00", "BillerStatus.Active", "Active", BadgeColor.SUCCESS_PRIMARY),
        TemporaryBlock(VaadinIcon.CLIPBOARD_CHECK, "01", "BillerStatus.TemporaryBlock", "Temporary Block", BadgeColor.NORMAL_PRIMARY),
        PermanentBlock(VaadinIcon.CLIPBOARD_CHECK, "02", "BillerStatus.PermanentBlock", "Permanent Block", BadgeColor.ERROR_PRIMARY);

        private static final Map<String, BillerStatus> BY_KEY = new HashMap<>();
        private static final List<BillerStatus> BILLER_STATUS_LIST;

        static {
            for (BillerStatus billerStatus : values()) {
                BY_KEY.put(billerStatus.key, billerStatus);
            }
            BILLER_STATUS_LIST = new ArrayList<BillerStatus>(EnumSet.allOf(BillerStatus.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        BillerStatus(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static BillerStatus valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, BillerStatus.Active);
        }

        public static List<BillerStatus> listOfValues() {
            return BILLER_STATUS_LIST ;
        }
    }

    public enum BillingPeriodEnum {
        Day(VaadinIcon.CLIPBOARD_CHECK, "1", "BillingPeriod.Day","Day", BadgeColor.NORMAL_PRIMARY),
        Week(VaadinIcon.CLIPBOARD_CHECK, "2", "BillingPeriod.Week","Week", BadgeColor.NORMAL_PRIMARY),
        Month(VaadinIcon.CLIPBOARD_CHECK, "3", "BillingPeriod.Month","Month", BadgeColor.NORMAL_PRIMARY),
        Year(VaadinIcon.CLIPBOARD_CHECK, "4", "BillingPeriod.Year","Year", BadgeColor.NORMAL_PRIMARY);

        private static final Map<String, BillingPeriodEnum> BY_KEY = new HashMap<>();
        private static final List<BillingPeriodEnum> BILLING_PERIOD_ENUM_LIST;

        static {
            for (BillingPeriodEnum billingPeriodEnum : values()) {
                BY_KEY.put(billingPeriodEnum.key, billingPeriodEnum);
            }
            BILLING_PERIOD_ENUM_LIST = new ArrayList<BillingPeriodEnum>(EnumSet.allOf(BillingPeriodEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        BillingPeriodEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static BillingPeriodEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, BillingPeriodEnum.Day);
        }

        public static List<BillingPeriodEnum> listOfValues() {
            return BILLING_PERIOD_ENUM_LIST ;
        }
    }

    public enum CustomerTypeEnum {
        All(VaadinIcon.CLIPBOARD_CHECK, "*", "CustomerType.All","Customer", BadgeColor.NORMAL_PRIMARY),
        Customer(VaadinIcon.CLIPBOARD_CHECK, "Customer", "CustomerType.Customer","Customer", BadgeColor.NORMAL_PRIMARY),
        Agent(VaadinIcon.CLIPBOARD_CHECK, "Agent", "CustomerType.Agent","Agent", BadgeColor.NORMAL_PRIMARY),
        Merchant(VaadinIcon.CLIPBOARD_CHECK, "Merchant", "CustomerType.Merchant","Merchant", BadgeColor.NORMAL_PRIMARY),
        AgentPortal(VaadinIcon.CLIPBOARD_CHECK, "AgentPortal", "CustomerType.AgentPortal","AgentPortal", BadgeColor.NORMAL_PRIMARY),
        AgentPOS(VaadinIcon.CLIPBOARD_CHECK, "AgentPOS", "CustomerType.AgentPOS","AgentPOS", BadgeColor.NORMAL_PRIMARY),
        MerchantPortal(VaadinIcon.CLIPBOARD_CHECK, "MerchantPortal", "CustomerType.MerchantPortal","MerchantPortal", BadgeColor.NORMAL_PRIMARY),
        MerchantPOS(VaadinIcon.CLIPBOARD_CHECK, "MerchantPOS", "CustomerType.MerchantPOS","MerchantPOS", BadgeColor.NORMAL_PRIMARY);

        private static final Map<String, CustomerTypeEnum> BY_KEY = new HashMap<>();
        private static final List<CustomerTypeEnum> CUSTOMER_TYPE_ENUM_LIST;

        static {
            for (CustomerTypeEnum customerTypeEnum : values()) {
                BY_KEY.put(customerTypeEnum.key, customerTypeEnum);
            }
            CUSTOMER_TYPE_ENUM_LIST = new ArrayList<CustomerTypeEnum>(EnumSet.allOf(CustomerTypeEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        CustomerTypeEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static CustomerTypeEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, CustomerTypeEnum.Customer);
        }

        public static List<CustomerTypeEnum> listOfValues() {
            return CUSTOMER_TYPE_ENUM_LIST ;
        }
    }

    public enum SmsCategoryEnum {
        FORGOT_PASSWORD(VaadinIcon.CLIPBOARD_CHECK, "FORGOT PASSWORD", "SmsCategory.FORGOT_PASSWORD","FORGOT PASSWORD", BadgeColor.NORMAL_PRIMARY),
        PROFILE_CREATED(VaadinIcon.CLIPBOARD_CHECK, "PROFILE CREATED", "SmsCategory.PROFILE_CREATED","PROFILE CREATED", BadgeColor.NORMAL_PRIMARY),
        PROFILE_UPDATED(VaadinIcon.CLIPBOARD_CHECK, "PROFILE UPDATED", "SmsCategory.PROFILE_UPDATED","PROFILE UPDATED", BadgeColor.NORMAL_PRIMARY),
        CREDENTIALS_CHANGED(VaadinIcon.CLIPBOARD_CHECK, "CREDENTIALS CHANGED", "SmsCategory.CREDENTIALS_CHANGED","CREDENTIALS CHANGED", BadgeColor.NORMAL_PRIMARY),
        PASSWORD_CHANGED(VaadinIcon.CLIPBOARD_CHECK, "PASSWORD CHANGED", "SmsCategory.PASSWORD_CHANGED","PASSWORD CHANGED", BadgeColor.NORMAL_PRIMARY),
        VERIFY_MOBILE_NUMBER(VaadinIcon.CLIPBOARD_CHECK, "VERIFY MOBILE NUMBER", "SmsCategory.VERIFY_MOBILE_NUMBER","VERIFY MOBILE NUMBER", BadgeColor.NORMAL_PRIMARY),
        VERIFY_MOBILE_DEVICE(VaadinIcon.CLIPBOARD_CHECK, "VERIFY MOBILE DEVICE", "SmsCategory.VERIFY_MOBILE_DEVICE","VERIFY MOBILE DEVICE", BadgeColor.NORMAL_PRIMARY),
        VERIFY_AGENT_PORTAL_DEVICE(VaadinIcon.CLIPBOARD_CHECK, "VERIFY AGENT PORTAL DEVICE", "SmsCategory.VERIFY_AGENT_PORTAL_DEVICE","VERIFY AGENT PORTAL DEVICE", BadgeColor.NORMAL_PRIMARY),
        VERIFY_AGENT_POS_DEVICE(VaadinIcon.CLIPBOARD_CHECK, "VERIFY AGENT POS DEVICE", "SmsCategory.VERIFY_AGENT_POS_DEVICE","VERIFY AGENT POS DEVICE", BadgeColor.NORMAL_PRIMARY),
        VERIFY_MERCHANT_PORTAL_DEVICE(VaadinIcon.CLIPBOARD_CHECK, "VERIFY MERCHANT PORTAL DEVICE", "SmsCategory.VERIFY_MERCHANT_PORTAL_DEVICE","VERIFY MERCHANT PORTAL DEVICE", BadgeColor.NORMAL_PRIMARY),
        VERIFY_MERCHANT_POS_DEVICE(VaadinIcon.CLIPBOARD_CHECK, "VERIFY MERCHANT POS DEVICE", "SmsCategory.VERIFY_MERCHANT_POS_DEVICE","VERIFY MERCHANT POS DEVICE", BadgeColor.NORMAL_PRIMARY),
        CUSTOMER_OTP_VERIFICATION(VaadinIcon.CLIPBOARD_CHECK, "CUSTOMER OTP VERIFICATION", "SmsCategory.CUSTOMER_OTP_VERIFICATION","CUSTOMER OTP VERIFICATION", BadgeColor.NORMAL_PRIMARY),
        AGENT_OTP_VERIFICATION(VaadinIcon.CLIPBOARD_CHECK, "AGENT OTP VERIFICATION", "SmsCategory.AGENT_OTP_VERIFICATION","AGENT OTP VERIFICATION", BadgeColor.NORMAL_PRIMARY),
        MERCHANT_OTP_VERIFICATION(VaadinIcon.CLIPBOARD_CHECK, "MERCHANT OTP VERIFICATION", "SmsCategory.MERCHANT_OTP_VERIFICATION","MERCHANT OTP VERIFICATION", BadgeColor.NORMAL_PRIMARY),
        Invitation(VaadinIcon.CLIPBOARD_CHECK, "Invitation", "SmsCategory.Invitation","Invitation", BadgeColor.NORMAL_PRIMARY),
        OTP_CONFIRMATION(VaadinIcon.CLIPBOARD_CHECK, "OTP CONFIRMATION", "SmsCategory.OTP_CONFIRMATION","OTP CONFIRMATION", BadgeColor.NORMAL_PRIMARY);

        private static final Map<String, SmsCategoryEnum> BY_KEY = new HashMap<>();
        private static final List<SmsCategoryEnum> SMS_CATEGORY_ENUM_LIST;

        static {
            for (SmsCategoryEnum smsCategoryEnum : values()) {
                BY_KEY.put(smsCategoryEnum.key, smsCategoryEnum);
            }
            SMS_CATEGORY_ENUM_LIST = new ArrayList<SmsCategoryEnum>(EnumSet.allOf(SmsCategoryEnum.class));
        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        SmsCategoryEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static SmsCategoryEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, SmsCategoryEnum.PROFILE_CREATED);
        }

        public static List<SmsCategoryEnum> listOfValues() {
            return SMS_CATEGORY_ENUM_LIST ;
        }
    }

    public enum AdvertisementCategoryEnum {
        LogIn(VaadinIcon.CLIPBOARD_CHECK, "LogIn", "AdvertisementCategory.LogIn","LogIn", BadgeColor.NORMAL_PRIMARY),
        Explore(VaadinIcon.CLIPBOARD_CHECK, "Explore", "AdvertisementCategory.Explore","Explore", BadgeColor.NORMAL_PRIMARY),
        ProfileCreation(VaadinIcon.CLIPBOARD_CHECK, "Profile Creation", "AdvertisementCategory.ProfileCreation","Profile Creation", BadgeColor.NORMAL_PRIMARY);

        private static final Map<String, AdvertisementCategoryEnum> BY_KEY = new HashMap<>();
        private static final List<AdvertisementCategoryEnum> ADVERTISEMENT_CATEGORY_ENUM_LIST;

        static {
            for (AdvertisementCategoryEnum advertisementCategoryEnum : values()) {
                BY_KEY.put(advertisementCategoryEnum.key, advertisementCategoryEnum);
            }
            ADVERTISEMENT_CATEGORY_ENUM_LIST = new ArrayList<AdvertisementCategoryEnum>(EnumSet.allOf(AdvertisementCategoryEnum.class));
        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        AdvertisementCategoryEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static AdvertisementCategoryEnum valueOfKey(String key) {
            return BY_KEY.getOrDefault(key, AdvertisementCategoryEnum.LogIn);
        }

        public static List<AdvertisementCategoryEnum> listOfValues() {
            return ADVERTISEMENT_CATEGORY_ENUM_LIST ;
        }
    }

    public enum AdvertisementTypeEnum {
        Random(VaadinIcon.CLIPBOARD_CHECK, "Random", "AdvertisementType.Random","Random", BadgeColor.NORMAL_PRIMARY),
        AutoMobiles(VaadinIcon.CLIPBOARD_CHECK, "AutoMobiles", "AdvertisementType.AutoMobiles","AutoMobiles", BadgeColor.NORMAL_PRIMARY);

        private static final Map<String, AdvertisementTypeEnum> BY_KEY = new HashMap<>();
        private static final List<AdvertisementTypeEnum> ADVERTISEMENT_TYPE_ENUM_LIST;

        static {
            for (AdvertisementTypeEnum advertisementTypeEnum : values()) {
                BY_KEY.put(advertisementTypeEnum.key, advertisementTypeEnum);
            }
            ADVERTISEMENT_TYPE_ENUM_LIST = new ArrayList<AdvertisementTypeEnum>(EnumSet.allOf(AdvertisementTypeEnum.class));
        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        AdvertisementTypeEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                default:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static AdvertisementTypeEnum valueOfKey(String key) {
            return BY_KEY.getOrDefault(key, AdvertisementTypeEnum.Random);
        }

        public static List<AdvertisementTypeEnum> listOfValues() {
            return ADVERTISEMENT_TYPE_ENUM_LIST ;
        }
    }

    public enum UIUserStatusEnum {
        ENABLED(VaadinIcon.CLIPBOARD_CROSS,  "1" ,"UIUserStatusEnum.ENABLED","ENABLED", BadgeColor.SUCCESS_PRIMARY),
        DISABLED(VaadinIcon.CLIPBOARD_CROSS,  "2" ,"UIUserStatusEnum.DISABLED","DISABLED", BadgeColor.ERROR_PRIMARY),
        SECURITY_BLOCKED(VaadinIcon.CLIPBOARD_CROSS,  "3" ,"UIUserStatusEnum.SECURITY_BLOCKED","SECURITY_BLOCKED", BadgeColor.ERROR_PRIMARY),
        ADMIN_BLOCKED(VaadinIcon.CLIPBOARD_CROSS,  "4" ,"UIUserStatusEnum.ADMIN_BLOCKED","ADMIN_BLOCKED", BadgeColor.ERROR_PRIMARY),
        EXPIRED(VaadinIcon.CLIPBOARD_CROSS,  "5" ,"UIUserStatusEnum.EXPIRED","EXPIRED", BadgeColor.ERROR_PRIMARY),
        DEFAULT(VaadinIcon.QUESTION_CIRCLE,null, "main.Unmapped", "The value is unmapped",BadgeColor.ERROR)
        ;

        private static final Map<String, UIUserStatusEnum> BY_KEY = new HashMap<>();
        private static final List<UIUserStatusEnum> UI_USER_STATUS ;

        static {
            for (UIUserStatusEnum trueFalseEnum: values()) {
                BY_KEY.put(trueFalseEnum.key, trueFalseEnum);
            }
            UI_USER_STATUS = new ArrayList<UIUserStatusEnum>(EnumSet.allOf(UIUserStatusEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        UIUserStatusEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case ENABLED:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static UIUserStatusEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, UIUserStatusEnum.DEFAULT);
        }

        public static List<UIUserStatusEnum> listOfValues() {
            UI_USER_STATUS.remove(EnumCaptions.UIUserStatusEnum.DEFAULT);
            return UI_USER_STATUS;
        }
    }

    public enum Gender {
        MALE(VaadinIcon.CLIPBOARD_CROSS,  "1" ,"Gender.MALE","MALE", BadgeColor.SUCCESS_PRIMARY),
        FEMALE(VaadinIcon.CLIPBOARD_CROSS,  "2" ,"Gender.FEMALE","FEMALE", BadgeColor.ERROR_PRIMARY),
        DEFAULT(VaadinIcon.QUESTION_CIRCLE,null, "main.Unmapped", "The value is unmapped",BadgeColor.ERROR)
        ;

        private static final Map<String, Gender> BY_KEY = new HashMap<>();
        private static final List<Gender> GENDER ;

        static {
            for (Gender trueFalseEnum: values()) {
                BY_KEY.put(trueFalseEnum.key, trueFalseEnum);
            }
            GENDER = new ArrayList<Gender>(EnumSet.allOf(Gender.class));
        }

        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        Gender(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case MALE:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static Gender valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, Gender.DEFAULT);
        }

        public static List<Gender> listOfValues() {
            GENDER.remove(EnumCaptions.Gender.DEFAULT);
            return GENDER;
        }
    }

    public enum YesNoBooleanEnum {
        YES(VaadinIcon.CLIPBOARD_CROSS,  true ,"YesNoEnum.Yes","Yes", BadgeColor.SUCCESS_PRIMARY),
        NO(VaadinIcon.CLIPBOARD_CROSS,  false ,"YesNoEnum.No","No", BadgeColor.ERROR_PRIMARY),
        DEFAULT(VaadinIcon.QUESTION_CIRCLE,null, "main.Unmapped", "The value is unmapped",BadgeColor.ERROR)
        ;

        private static final Map<Boolean, YesNoBooleanEnum> BY_KEY = new HashMap<>();
        private static final List<YesNoBooleanEnum> YES_NO_ENUMS ;

        static {
            for (YesNoBooleanEnum trueFalseEnum: values()) {
                BY_KEY.put(trueFalseEnum.key, trueFalseEnum);
            }
            YES_NO_ENUMS = new ArrayList<YesNoBooleanEnum>(EnumSet.allOf(YesNoBooleanEnum.class));

        }


        private VaadinIcon icon;
        private Boolean key;
        private String name;
        private String desc;
        private BadgeColor theme;

        YesNoBooleanEnum(VaadinIcon icon, Boolean key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case YES:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case NO:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public Boolean getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static YesNoBooleanEnum valueOfKey(Boolean key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, YesNoBooleanEnum.DEFAULT);
        }

        public static List<YesNoBooleanEnum> listOfValues() {
            return YES_NO_ENUMS;
        }
    }

    public enum ActiveInactiveEnum {
        ACTIVE(VaadinIcon.CLIPBOARD_CROSS,  "1" ,"ActiveInactiveEnum.ACTIVE","Yes", BadgeColor.SUCCESS_PRIMARY),
        INACTIVE(VaadinIcon.CLIPBOARD_CROSS,  "0" ,"ActiveInactiveEnum.INACTIVE","No", BadgeColor.ERROR_PRIMARY),
        DEFAULT(VaadinIcon.QUESTION_CIRCLE,null, "main.Unmapped", "The value is unmapped",BadgeColor.ERROR)
        ;

        private static final Map<String, ActiveInactiveEnum> BY_KEY = new HashMap<>();
        private static final List<ActiveInactiveEnum> ACTIVE_INACTIVE_ENUMS ;

        static {
            for (ActiveInactiveEnum trueFalseEnum: values()) {
                BY_KEY.put(trueFalseEnum.key, trueFalseEnum);
            }
            ACTIVE_INACTIVE_ENUMS = new ArrayList<ActiveInactiveEnum>(EnumSet.allOf(ActiveInactiveEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        ActiveInactiveEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case ACTIVE:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case INACTIVE:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static ActiveInactiveEnum valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, ActiveInactiveEnum.DEFAULT);
        }

        public static List<ActiveInactiveEnum> listOfValues() {
            ACTIVE_INACTIVE_ENUMS.remove(EnumCaptions.ActiveInactiveEnum.DEFAULT);
            return ACTIVE_INACTIVE_ENUMS;
        }
    }

    public enum CustomerType{
        bankClientLoggedIn(VaadinIcon.CLIPBOARD_CROSS,  "1" ,"MWCustomer.bankClientLoggedIn","bankClientLoggedIn", BadgeColor.SUCCESS_PRIMARY),
        bankClientNotLoggedIn(VaadinIcon.CLIPBOARD_CROSS,  "2" ,"MWCustomer.bankClientNotLoggedIn","bankClientNotLoggedIn", BadgeColor.ERROR_PRIMARY),
        nonBankClientLoggedIn(VaadinIcon.CLIPBOARD_CROSS,  "3" ,"MWCustomer.nonBankClientLoggedIn","nonBankClientLoggedIn", BadgeColor.ERROR_PRIMARY),
        nonBankClientNotLoggedIn(VaadinIcon.CLIPBOARD_CROSS,  "4" ,"MWCustomer.nonBankClientNotLoggedIn","nonBankClientNotLoggedIn", BadgeColor.ERROR_PRIMARY),
        signUpCustomer(VaadinIcon.CLIPBOARD_CROSS,  "5" ,"MWCustomer.signUpCustomer","signUpCustomer", BadgeColor.ERROR_PRIMARY),
        DEFAULT(VaadinIcon.QUESTION_CIRCLE,null, "main.Unmapped", "The value is unmapped",BadgeColor.ERROR)
        ;

        private static final Map<String, CustomerType> BY_KEY = new HashMap<>();
        private static final List<CustomerType> CUSTOMER_TYPES ;

        static {
            for (CustomerType customerType: values()) {
                BY_KEY.put(customerType.key, customerType);
            }
            CUSTOMER_TYPES = new ArrayList<CustomerType>(EnumSet.allOf(CustomerType.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        CustomerType(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case bankClientLoggedIn:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static CustomerType valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, CustomerType.DEFAULT);
        }

        public static List<CustomerType> listOfValues() {
            CUSTOMER_TYPES.remove(EnumCaptions.CustomerType.DEFAULT);
            return CUSTOMER_TYPES;
        }
    }

    //////////// Fatima on 18/6/25 ///////////////

    public enum DeviceStatus {
        ACTIVE("00", "Active"),
        INACTIVE("01", "Inactive");

        private final String code;
        private final String label;

        DeviceStatus(String code, String label) {
            this.code = code;
            this.label = label;
        }

        public String getCode() {
            return code;
        }

        public String getLabel() {
            return label;
        }

        @Override
        public String toString() {
            return label;
        }

        public static DeviceStatus fromCode(String code) {
            for (DeviceStatus status : values()) {
                if (status.code.equals(code)) return status;
            }
            return null;
        }
    }

    public enum DeviceBindStatus {
        ACTIVE("1", "Active"),
        INACTIVE("0", "Inactive");

        private final String code;
        private final String label;

        DeviceBindStatus(String code, String label) {
            this.code = code;
            this.label = label;
        }

        public String getCode() {
            return code;
        }

        public String getLabel() {
            return label;
        }

        @Override
        public String toString() {
            return label;
        }

        public static DeviceBindStatus fromCode(String code) {
            for (DeviceBindStatus status : values()) {
                if (status.code.equals(code)) return status;
            }
            return null;
        }
    }


    //////////// Fatima on 18/6/25 ///////////////





///////////Added by Samreen Koondhar on 10/10/2025///////////
    public enum OperatorConditions {
        LESS_THAN(VaadinIcon.CLIPBOARD_CROSS,  "<" ,"OperatorConditions.LESS_THAN","LESS_THAN", BadgeColor.SUCCESS_PRIMARY),
        GREATER_THAN(VaadinIcon.CLIPBOARD_CROSS,  ">" ,"OperatorConditions.GREATER_THAN","GREATER_THAN", BadgeColor.SUCCESS_PRIMARY),
        LESS_THAN_EQUAL_TO(VaadinIcon.CLIPBOARD_CROSS,  "<=" ,"OperatorConditions.LESS_THAN_EQUAL_TO","LESS_THAN_EQUAL_TO", BadgeColor.SUCCESS_PRIMARY),
        GREATER_THAN_EQUAL_TO(VaadinIcon.CLIPBOARD_CROSS,  ">=" ,"OperatorConditions.GREATER_THAN_EQUAL_TO","GREATER_THAN_EQUAL_TO", BadgeColor.SUCCESS_PRIMARY),
        NOT_EQUAL_TO(VaadinIcon.CLIPBOARD_CROSS,  "!=" ,"OperatorConditions.NOT_EQUAL_TO","NOT_EQUAL_TO", BadgeColor.SUCCESS_PRIMARY),
        EQUAL_TO(VaadinIcon.CLIPBOARD_CROSS,  "=" ,"OperatorConditions.EQUAL_TO","EQUAL_TO", BadgeColor.ERROR_PRIMARY),
        IN(VaadinIcon.CLIPBOARD_CROSS,  "in" ,"OperatorConditions.IN","IN", BadgeColor.ERROR_PRIMARY),
        NOT_IN(VaadinIcon.CLIPBOARD_CROSS,  "not in" ,"OperatorConditions.NOT_IN","NOT_IN", BadgeColor.ERROR_PRIMARY),
        RANGE(VaadinIcon.CLIPBOARD_CROSS,  "range" ,"OperatorConditions.RANGE","RANGE", BadgeColor.ERROR_PRIMARY),
        DEFAULT(VaadinIcon.CLIPBOARD_CROSS,  "" ,"OperatorConditions.NA","NA", BadgeColor.ERROR_PRIMARY),

        ;

        private static final Map<String, OperatorConditions> BY_KEY = new HashMap<>();
        private static final List<OperatorConditions> OPERATOR_CONDITIONS ;

        static {
            for (OperatorConditions trueFalseEnum: values()) {
                BY_KEY.put(trueFalseEnum.key, trueFalseEnum);
            }
            OPERATOR_CONDITIONS = new ArrayList<OperatorConditions>(EnumSet.allOf(OperatorConditions.class));
        }

        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        OperatorConditions(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case EQUAL_TO:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static OperatorConditions valueOfKey(String key) {
//            return BY_KEY.get(key);
            return BY_KEY.getOrDefault(key, OperatorConditions.DEFAULT);
        }

        public static List<OperatorConditions> listOfValues() {
            return OPERATOR_CONDITIONS;
        }
    }


    public enum EnableDisableEnum {
        ENABLED(VaadinIcon.CLIPBOARD_CROSS,  "1" ,"main.enabled","Yes", BadgeColor.SUCCESS_PRIMARY),
        DISABLED(VaadinIcon.CLIPBOARD_CROSS,  "0" ,"main.disabled","No", BadgeColor.ERROR_PRIMARY),
        DEFAULT(VaadinIcon.QUESTION_CIRCLE,null, "main.Unmapped", "The value is unmapped",BadgeColor.ERROR)
        ;

        private static final Map<String, EnableDisableEnum> BY_KEY = new HashMap<>();
        private static final List<EnableDisableEnum> ENABLE_DISABLE_ENUMS ;

        static {
            for (EnableDisableEnum trueFalseEnum: values()) {
                BY_KEY.put(trueFalseEnum.key, trueFalseEnum);
            }
            ENABLE_DISABLE_ENUMS = new ArrayList<EnableDisableEnum>(EnumSet.allOf(EnableDisableEnum.class));

        }


        private VaadinIcon icon;
        private String key;
        private String name;
        private String desc;
        private BadgeColor theme;

        EnableDisableEnum(VaadinIcon icon, String key, String name, String desc, BadgeColor theme) {
            this.icon = icon;
            this.key = key;
            this.name = name;
            this.desc = desc;
            this.theme = theme;
        }

        public Icon getIcon() {
            Icon icon;
            switch (this) {
                case ENABLED:
                    icon = UIUtils.createSuccessIcon(this.icon);
                    break;
                case DISABLED:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;

                default:
                    icon = UIUtils.createErrorIcon(this.icon);
                    break;
            }
            return icon;
        }

        public String getKey() {
            return key;
        }

        public String getName() {
            return name;
        }

        public String getDesc() {
            return desc;
        }

        public BadgeColor getTheme() {
            return theme;
        }

        public static EnableDisableEnum valueOfKey(String key) {
            return BY_KEY.getOrDefault(key, EnableDisableEnum.DEFAULT);
        }

        public static List<EnableDisableEnum> listOfValues() {
            return ENABLE_DISABLE_ENUMS;
        }
    }
}

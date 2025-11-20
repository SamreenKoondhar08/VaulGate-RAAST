//package com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission;
//
//import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
//import com.gmail.moeez.spring.Backend.Models.User.SwitchUIRuntimeException;
//import com.gmail.moeez.spring.services.BackEndUtility.Pair;
//
//import java.util.*;
//
//public enum Access {
//
//    ROOT(0, null, "Root"),
////
//
//    //Vaadin Access Starts from here.
//
//    PARENT_NODE(100, ROOT, "Illicocash Permissions"),
//
//    VDN_USER_ROLE(101, PARENT_NODE, "User Roles"),
//    VDN_USER_ROLE_LIST(102, VDN_USER_ROLE, "User Roles List"),
//    VDN_USER_ROLE_VIEW(103, VDN_USER_ROLE, "User Roles View"),
//    VDN_USER_ROLE_EDIT(104, VDN_USER_ROLE, "User Roles Edit"),
//    VDN_USER_ROLE_CREATE(105, VDN_USER_ROLE, "User Roles Create"),
//    VDN_USER_ROLE_PERMISSION_REPORT(177, VDN_USER_ROLE, "Roles Permissions Report"),
//
//    VDN_USER(106, PARENT_NODE, "Users"),
//    VDN_USER_LIST(107, VDN_USER, "Users List"),
//    VDN_USER_VIEW(108, VDN_USER, "Users View"),
//    VDN_USER_EDIT(109, VDN_USER, "Users Edit"),
//    VDN_USER_CREATE(110, VDN_USER, "Users Create"),
//    VDN_USER_CHANGE_PWD(111, VDN_USER, "Change User Password"),
//    VDN_EXPEL_USER(112, VDN_USER, "Expel User Session"),
//
//
//    VDN_SMS_LOG(113, PARENT_NODE, "SMS Log"),
//    VDN_SMS_LOG_VIEW(114, VDN_SMS_LOG, "SMS Log View"),
//    VDN_SMS_LOG_LIST(115, VDN_SMS_LOG, "SMS Log List"),
//    VDN_SMS_LOG_SENDMESSAGE(169, VDN_SMS_LOG, "SMS Log Send Message"),
//
//
//    VDN_SMS_OTP_LOG(116, PARENT_NODE, "SMS OTP Log"),
//    VDN_SMS_OTP_LOG_VIEW(117, VDN_SMS_OTP_LOG, "SMS OTP Log View"),
//    VDN_SMS_OTP_LOG_LIST(118, VDN_SMS_OTP_LOG, "SMS OTP Log List"),
//    VDN_SMS_OTP_LOG_SENDOTP(171, VDN_SMS_OTP_LOG, "SMS OTP Log Send OTP"),
//
//    VDN_NOTIFICATION_LOG(119, PARENT_NODE, "Notifications Log"),
//    VDN_NOTIFICATION_LOG_VIEW(120, VDN_NOTIFICATION_LOG, "Notifications Log View"),
//    VDN_NOTIFICATION_LOG_LIST(121, VDN_NOTIFICATION_LOG, "Notifications Log List"),
//    VDN_NOTIFICATION_LOG_SENDNOTIFICATION(170, VDN_NOTIFICATION_LOG, "Notifications Log Send Notification"),
//
//    VDN_NOTIFICATION_CONFIG(122, PARENT_NODE, "Notifications Config"),
//    VDN_NOTIFICATION_CONFIG_VIEW(123, VDN_NOTIFICATION_CONFIG, "Notifications Config View"),
//    VDN_NOTIFICATION_CONFIG_LIST(124, VDN_NOTIFICATION_CONFIG, "Notifications Config List"),
//    VDN_NOTIFICATION_CONFIG_CREATE(125, VDN_NOTIFICATION_CONFIG, "Notifications Config Create"),
//    VDN_NOTIFICATION_CONFIG_EDIT(126, VDN_NOTIFICATION_CONFIG, "Notifications Config Edit"),
//    VDN_NOTIFICATION_CONFIG_DELETE(172, VDN_NOTIFICATION_CONFIG, "Notifications Config Delete"),
//
//    VDN_SMS_CONFIG(127, PARENT_NODE, "SMS Config"),
//    VDN_SMS_CONFIG_VIEW(128, VDN_SMS_CONFIG, "SMS Config View"),
//    VDN_SMS_CONFIG_LIST(129, VDN_SMS_CONFIG, "SMS Config List"),
//    VDN_SMS_CONFIG_CREATE(130, VDN_SMS_CONFIG, "SMS Config Create"),
//    VDN_SMS_CONFIG_EDIT(131, VDN_SMS_CONFIG, "SMS Config View Edit"),
//
//    VDN_CUSTOMER_NOTIFICATIONS_CONFIG(132, PARENT_NODE, "Customer Notifications Config"),
//    VDN_CUSTOMER_NOTIFICATIONS_CONFIG_VIEW(133, VDN_CUSTOMER_NOTIFICATIONS_CONFIG, "Customer Notifications Config View"),
//    VDN_CUSTOMER_NOTIFICATIONS_CONFIG_LIST(134, VDN_CUSTOMER_NOTIFICATIONS_CONFIG, "Customer Notifications Config List"),
//    VDN_CUSTOMER_NOTIFICATIONS_CONFIG_CREATE(135, VDN_CUSTOMER_NOTIFICATIONS_CONFIG, "Customer Notifications Config Create"),
//    VDN_CUSTOMER_NOTIFICATIONS_CONFIG_EDIT(136, VDN_CUSTOMER_NOTIFICATIONS_CONFIG, "Customer Notifications Config View Edit"),
//
//    VDN_ADVERTISEMENT_CONFIG(137, PARENT_NODE, "Advertisement Config"),
//    VDN_ADVERTISEMENT_CONFIG_VIEW(138, VDN_ADVERTISEMENT_CONFIG, "Advertisement Config View"),
//    VDN_ADVERTISEMENT_CONFIG_LIST(139, VDN_ADVERTISEMENT_CONFIG, "Advertisement Config List"),
//    VDN_ADVERTISEMENT_CONFIG_CREATE(140, VDN_ADVERTISEMENT_CONFIG, "Advertisement Config Create"),
//    VDN_ADVERTISEMENT_CONFIG_EDIT(141, VDN_ADVERTISEMENT_CONFIG, "Advertisement Config View Edit"),
//
//    VDN_SECURITY_QUESTIONS(142, PARENT_NODE, "Security Questions"),
//    VDN_SECURITY_QUESTIONS_VIEW(143, VDN_SECURITY_QUESTIONS, "Security Questions View"),
//    VDN_SECURITY_QUESTIONS_LIST(144, VDN_SECURITY_QUESTIONS, "Security Questions List"),
//
//    VDN_CUSTOMER_SECURITY_QUESTIONS(145, PARENT_NODE, "Customer Security Questions"),
//    VDN_CUSTOMER_SECURITY_QUESTIONS_VIEW(146, VDN_CUSTOMER_SECURITY_QUESTIONS, "Customer Security Questions View"),
//    VDN_CUSTOMER_SECURITY_QUESTIONS_LIST(147, VDN_CUSTOMER_SECURITY_QUESTIONS, "Customer Security Questions List"),
//
//
//    VDN_SECURITY_LOGGING(148, PARENT_NODE, "Security Logging"),
//    VDN_SECURITY_LOGGING_VIEW(149, VDN_SECURITY_LOGGING, "Security Logging View"),
//    VDN_SECURITY_LOGGING_LIST(150, VDN_SECURITY_LOGGING, "Security Logging List"),
//
//    VDN_SWITCH_RESPONSE_CODES(151, PARENT_NODE, "Switch Response Codes"),
//    VDN_SWITCH_RESPONSE_CODES_VIEW(152, VDN_SWITCH_RESPONSE_CODES, "Switch Response Codes View"),
//    VDN_SWITCH_RESPONSE_CODES_LIST(153, VDN_SWITCH_RESPONSE_CODES, "Switch Response Codes List"),
//    VDN_SWITCH_RESPONSE_CODES_EDIT(154, VDN_SWITCH_RESPONSE_CODES, "Switch Response Codes View Edit"),
//
//    VDN_TRANSACTION_LOG(155, PARENT_NODE, "Transaction Log"),
//    VDN_TRANSACTION_LOG_VIEW(156, VDN_TRANSACTION_LOG, "Transaction Log View"),
//    VDN_TRANSACTION_LOG_LIST(157, VDN_TRANSACTION_LOG, "Transaction Log List"),
//    VDN_TRANSACTION_LOG_TRANSACTIONCODE_DROPDOWN(158, VDN_TRANSACTION_LOG, "Transaction Code Drop-Down"),
//
//
//    VDN_APPUSERS_GOOGLEMAPS(159, PARENT_NODE, "illico Users Google Maps"),
//    VDN_APPUSERS_GOOGLEMAPS_VIEW(160, VDN_APPUSERS_GOOGLEMAPS, "illico Users Google Maps View"),
//    VDN_APPUSERS_GOOGLEMAPS_LIST(161, VDN_APPUSERS_GOOGLEMAPS, "illico Users Google Maps List"),
//
//    VDN_CUSTOMER_SEND_PIN_HISTORY(162, PARENT_NODE, "Customer PIN SEND"),
//    VDN_CUSTOMER_SEND_PIN_HISTORY_LIST(163, VDN_CUSTOMER_SEND_PIN_HISTORY, "Customer PIN SEND List"),
//    VDN_CUSTOMER_SEND_PIN_HISTORY_ISSUE(164, VDN_CUSTOMER_SEND_PIN_HISTORY, "Customer PIN SEND Issue"),
//    VDN_CUSTOMER_SEND_PIN_HISTORY_VIEW(165, VDN_CUSTOMER_SEND_PIN_HISTORY, "Customer PIN SEND View"),
//    VDN_CUSTOMER_SEND_PIN_HISTORY_DOWNLOAD(166, VDN_CUSTOMER_SEND_PIN_HISTORY, "Customer PIN SEND Download"),
//
//
//    VDN_ACTIVETRANSACTION_LOG(167, PARENT_NODE, "Active Transaction Log"),
//    VDN_ACTIVETRANSACTION_LOG_LIST(168, VDN_ACTIVETRANSACTION_LOG, "Active Transaction Log List"),
//
//    VDN_MW_CUSTOMER(173, PARENT_NODE, "Customers"),
//    VDN_MW_CUSTOMER_VIEW(174, VDN_MW_CUSTOMER, "Customers View"),
//    VDN_MW_CUSTOMER_LIST(175, VDN_MW_CUSTOMER, "Customers List"),
//    VDN_MW_CUSTOMER_STATUS(196, VDN_MW_CUSTOMER, "Customers Status Update"),
//
//    ////// region Anas ///////
//
//    /*Added by Anas for user role permission report*/
//
//    VDN_USER_PERMISSION_REPORT(176, VDN_USER, "User Roles Permissions Report"),
//
//    ////// endregion //////
//
//    VDN_MW_MERCHANT(178, PARENT_NODE, "Merchants"),
//    VDN_MW_MERCHANT_VIEW(179, VDN_MW_CUSTOMER, "Merchants View"),
//    VDN_MW_MERCHANT_LIST(180, VDN_MW_CUSTOMER, "Merchants List"),
//
//    VDN_MW_MERCHANT_SESSION(181, PARENT_NODE, "Merchants Session"),
//    VDN_MW_MERCHANT_SESSION_VIEW(182, VDN_MW_MERCHANT_SESSION, "Merchants Session View"),
//    VDN_MW_MERCHANT_SESSION_LIST(183, VDN_MW_MERCHANT_SESSION, "Merchants Session List"),
//
//    VDN_MW_SDC(184, PARENT_NODE, "SDC"),
//    VDN_MW_SDC_VIEW(185, VDN_MW_SDC, "SDC View"),
//    VDN_MW_SDC_LIST(186, VDN_MW_SDC, "SDC List"),
//
//    VDN_MW_SDC_SESSION(187, PARENT_NODE, "SDC Session"),
//    VDN_MW_SDC_SESSION_VIEW(188, VDN_MW_SDC_SESSION, "SDC Session View"),
//    VDN_MW_SDC_SESSION_LIST(189, VDN_MW_SDC_SESSION, "SDC Session List"),
//
////    VDN_MW_AGENT(190, PARENT_NODE, "Agent"),
////    VDN_MW_AGENT_VIEW(191, VDN_MW_AGENT, "Agent View"),
////    VDN_MW_AGENT_LIST(192, VDN_MW_AGENT, "Agent List"),
////
////    VDN_MW_AGENT_SESSION(193, PARENT_NODE, "Agent Session"),
////    VDN_MW_AGENT_SESSION_VIEW(194, VDN_MW_AGENT_SESSION, "Agent Session View"),
////    VDN_MW_AGENT_SESSION_LIST(195, VDN_MW_AGENT_SESSION, "Agent Session List"),
//
//
//
//    ///////////////////////// Babar Added on 16/9/2022 - Start  //////////////////////////////
//
//
//    VDN_MW_CUSTOMER_SESSION(197, PARENT_NODE, "Customers Session"),
//    VDN_MW_CUSTOMER_SESSION_VIEW(198, VDN_MW_CUSTOMER_SESSION, "Customers Session View"),
//    VDN_MW_CUSTOMER_SESSION_LIST(199, VDN_MW_CUSTOMER_SESSION, "Customers Session List"),
//    VDN_MW_CUSTOMER_SESSION_LOGOUT(200, VDN_MW_CUSTOMER_SESSION, "Customers Session Logout"),
//
//    //      Huzaifa Elahi Customer Device Session History 20/06/25
//    VDN_MW_CUSTOMER_DEVICE_HISTORY(260, PARENT_NODE, "Customers Device History"),
//    VDN_MW_CUSTOMER_DEVICE_HISTORY_LIST_VIEW(261, VDN_MW_CUSTOMER_DEVICE_HISTORY, "Customers Session"),
//    //      Huzaifa Elahi Customer Device Session History 20/06/25
//
//
//
//    VDN_MW_SDC_SESSION_LOGOUT(201, VDN_MW_SDC_SESSION, "Sdc Session Logout"),
//    VDN_MW_MERCHANT_SESSION_LOGOUT(202, VDN_MW_MERCHANT_SESSION, "Merchant Session Logout"),
//
//
//    ///////////////////////// Babar Added on 16/9/2022 - Start  //////////////////////////////
//
//
//    ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//    VDN_MW_CUSTOMER_ACTIVITY_LOGGING(203, PARENT_NODE, "Customers Session"),
//    VDN_MW_CUSTOMER_ACTIVITY_LOGGING_LIST(204, VDN_MW_CUSTOMER_ACTIVITY_LOGGING, "Customers Session List"),
//
//
//    VDN_MW_CUSTOMER_ACTIVITY_LOGOUT(205, PARENT_NODE, "Customers Activity Logout"),
//    VDN_MW_CUSTOMER_ACTIVITY_LOGOUT_LIST(206, VDN_MW_CUSTOMER_ACTIVITY_LOGOUT, "Customers Activity Logout List"),
//
//
//    VDN_MW_MERCHANT_ACTIVITY_LOGOUT(207, PARENT_NODE, "Merchant Activity Logout"),
//    VDN_MW_MERCHANT_ACTIVITY_LOGOUT_LIST(208, VDN_MW_MERCHANT_ACTIVITY_LOGOUT, "Merchant Activity Logout List"),
//
//
//    VDN_MW_SDC_ACTIVITY_LOGOUT(209, PARENT_NODE, "Sdc Activity Logout"),
//    VDN_MW_SDC_ACTIVITY_LOGOUT_LIST(210, VDN_MW_SDC_ACTIVITY_LOGOUT, "Sdc Activity Logout List"),
//
//
//
//    ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////
//
//
//    ///////////////////////// Babar Added on 26/9/2022 - Start  //////////////////////////////
//
//
//    VDN_CHANNELS_CONFIGURATION(211, PARENT_NODE, "Channel Configuration"),
//    VDN_CHANNELS_CONFIGURATION_VIEW(212, VDN_CHANNELS_CONFIGURATION, "Channel Configuration View"),
//    VDN_CHANNELS_CONFIGURATION_LIST(213, VDN_CHANNELS_CONFIGURATION, "Channel Configuration List"),
//    VDN_CHANNELS_CONFIGURATION_EDIT(214, VDN_CHANNELS_CONFIGURATION, "Channel Configuration View Edit"),
//
//
//    ///////////////////////// Babar Added on 26/9/2022 - End  //////////////////////////////
//
/////////////////////////// Huzaifa Added on 9/29/2022 - Start ////////////////////////
//
//    VDN_CHANNELS_CONFIGURATION_LOGIN(215, PARENT_NODE, "Channel Configuration Login"),
//    VDN_CHANNELS_CONFIGURATION_LOGIN_VIEW(216, VDN_CHANNELS_CONFIGURATION_LOGIN, "Channel Configuration Login View"),
//    VDN_CHANNELS_CONFIGURATION_LOGIN_LIST(217, VDN_CHANNELS_CONFIGURATION_LOGIN, "Channel Configuration Login List"),
//    VDN_CHANNELS_CONFIGURATION_LOGIN_EDIT(218, VDN_CHANNELS_CONFIGURATION_LOGIN, "Channel Configuration View Login Edit"),
//
//    ///////////////////////// Huzaifa Added on 9/29/2022 - End ////////////////////////
//
//
//
//    ///////////////////////// Huzaifa Added on 10/6/2022 - Start ////////////////////////
//
//    VDN_SMS_OTP_AUDIT_LOGGING(219, PARENT_NODE, "SMS OTP Audit Logging"),
//    VDN_SMS_OTP_AUDIT_LOGGING_VIEW(220, VDN_SMS_OTP_AUDIT_LOGGING, "SMS OTP Audit Logging View"),
//    VDN_SMS_OTP_AUDIT_LOGGING_LIST(221, VDN_SMS_OTP_AUDIT_LOGGING, "SMS OTP Audit Logging List"),
//    VDN_SMS_OTP_AUDIT_LOGGING_SENDOTP(222, VDN_SMS_OTP_AUDIT_LOGGING, "SMS OTP Audit Logging OTP"),
//
//
//    VDN_SMS_AUDIT_LOGGING(223, PARENT_NODE, "SMS Audit Logging"),
//    VDN_SMS_AUDIT_LOGGING_VIEW(224, VDN_SMS_AUDIT_LOGGING, "SMS Audit Logging View"),
//    VDN_SMS_AUDIT_LOGGING_LIST(225, VDN_SMS_AUDIT_LOGGING, "SMS Audit Logging List"),
//    VDN_SMS_AUDIT_LOGGING_SENDOTP(226, VDN_SMS_AUDIT_LOGGING, "SMS Audit Logging OTP"),
//
//
//    VDN_NOTIFICATION_AUDIT_LOGGING(227, PARENT_NODE, "Notifications Audit Logging"),
//    VDN_NOTIFICATION_AUDIT_LOGGING_VIEW(228, VDN_NOTIFICATION_AUDIT_LOGGING, "Notifications Audit Logging View"),
//    VDN_NOTIFICATION_AUDIT_LOGGING_LIST(229, VDN_NOTIFICATION_AUDIT_LOGGING, "Notifications Audit Logging List"),
//    VDN_NOTIFICATION_AUDIT_LOGGING_SENDNOTIFICATION(230, VDN_NOTIFICATION_AUDIT_LOGGING, "Notifications Audit Logging Send Notification"),
//
//    ///////////////////////// Huzaifa Added on 10/6/2022 - End ////////////////////////
//
//    ////////////////////////////////Added by hiba 8/12/22   ///////////////////
//    VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY(231, VDN_MW_CUSTOMER, "Customer Security Questions SEND"),
//    VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY_LIST(232, VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY, "Customer Security Questions SEND List"),
//    VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY_ISSUE(233, VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY, "Customer Security Questions SEND Issue"),
//    VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY_VIEW(234, VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY, "Customer Security Questions SEND View"),
//    VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY_DOWNLOAD(235, VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY, "Customer Security Questions SEND Download"),
//
/////// END////
////    email huzaifa
/////////////////////////// Hritik Added on 14/6/2023 - Start ////////////////////////
//    VDN_CUSTOMER_EMAILS_CONFIG(251, PARENT_NODE, "Customer Emails Config"),
//    VDN_CUSTOMER_EMAILS_CONFIG_CREATE(252, VDN_CUSTOMER_EMAILS_CONFIG, "Customer Emails Config Create"),
//    VDN_CUSTOMER_EMAILS_CONFIG_VIEW(253, VDN_CUSTOMER_NOTIFICATIONS_CONFIG, "Customer Emails Config View"),
//    VDN_CUSTOMER_EMAILS_CONFIG_LIST(254, VDN_CUSTOMER_EMAILS_CONFIG, "Customer Emails Config List"),
//    VDN_CUSTOMER_EMAILS_CONFIG_EDIT(255, VDN_CUSTOMER_EMAILS_CONFIG, "Customer Emails Config View Edit"),
//    ///////////////////////// Hritik Added on 14/6/2023 - End ////////////////////////
////email huzaifa
//
//    //   HUZAIFAE Device Bind
//    VDN_DEVICE_BIND_SESSION(236, PARENT_NODE, "Device Bind"),
//    VDN_DEVICE_BIND_LIST_VIEW(237, VDN_DEVICE_BIND_SESSION, "Device Bind List"),
//    VDN_DEVICE_BIND_CHECKER_VIEW(238, VDN_DEVICE_BIND_SESSION, "Device Bind Checker List"),
//    VDN_DEVICE_BIND_DELETE_VIEW(239, VDN_DEVICE_BIND_SESSION, "Device Bind Delete List"),
//
//
//    VDN_GLOBAL_DEVICE_BIND_SESSION(240, PARENT_NODE, "Global Device Bind"),
//    VDN_GLOBAL_DEVICE_BIND_CHECKER(241, VDN_GLOBAL_DEVICE_BIND_SESSION, "Global Device Bind Checker"),
//
//    //    HUZAIFAE Device Bind
//
//    ////// added by fatima 17/06/25 //////
//    VDN_CUSTOMER_CONFIG(262, PARENT_NODE, "Customer Config"),
//    VDN_CUSTOMER_CONFIG_VIEW(263, VDN_CUSTOMER_CONFIG, "Customer Config View"),
//    VDN_CUSTOMER_CONFIG_LIST(264, VDN_CUSTOMER_CONFIG, "Customer Config List"),
//
//
//    VDN_SESSION_CONFIG(265, PARENT_NODE, "Session Config"),
//    VDN_SESSION_CONFIG_VIEW(266, VDN_SESSION_CONFIG, "Session Config View"),
//    VDN_SESSION_CONFIG_LIST(267, VDN_SESSION_CONFIG, "Session Config List"),
//
//    VDN_MW_CUST_DEVICE_LOG(268, PARENT_NODE, "Customer Device Log"),
//    VDN_MW_CUST_DEVICE_LOG_LIST(269, VDN_MW_CUST_DEVICE_LOG, "Customer Device Log List"),
//
//    VDN_MW_CUST_DEVICE_BIND_LOG(270, PARENT_NODE, "Customer Device Bind Log"),
//    VDN_MW_CUST_DEVICE_BIND_LOG_LIST(271, VDN_MW_CUST_DEVICE_BIND_LOG, "Customer Device Bind Log List"),
//
//    VDN_MW_CUST_DEVICE_BIND_CONFIG(272, PARENT_NODE, "Customer Device Bind Config"),
//    VDN_MW_CUST_DEVICE_BIND_CONFIG_LIST(273, VDN_MW_CUST_DEVICE_BIND_LOG, "Customer Device Bind Config List"),
//
//
//    //    System Configuration
//    ////// added by Samreen koondhar 29/09/25 //////
//    VDN_SYSTEM_CONFIG_SESSION(274, PARENT_NODE, "System Configuration"),
//    VDN_SYSTEM_CONFIG_VIEW(275, VDN_SYSTEM_CONFIG_SESSION, "System Configuration List"),
//
////    PACS Configuration
//    ////// added by Samreen koondhar 29/09/25 //////
//    VDN_PACS_CONFIG_SESSION(276, PARENT_NODE, "PACS Configuration"),
//    VDN_PACS_CONFIG_LIST(277, VDN_PACS_CONFIG_SESSION, "PACS Configuration List"),
//    VDN_PACS_CONFIG_VIEW(278, VDN_PACS_CONFIG_LIST, "PACS Configuration View"),
//    VDN_PACS_CONFIG_CREATE(279, VDN_PACS_CONFIG_LIST, "PACS Configuration Create"),
//    VDN_PACS_CONFIG_EDIT(280, VDN_PACS_CONFIG_LIST, "PACS Configuration Edit"),
//
//    // --- RaastFtOutSafListView Access Permissions ---
//    VDN_RAAST_SAF_OUT_SESSION(281, PARENT_NODE, "Raast SAF Outbound Log"),
//    VDN_RAAST_SAF_OUT_VIEW(282, VDN_RAAST_SAF_OUT_SESSION, "Raast Outbound Log View"),
//
//    // --- RaastFTInTrackerListView Access Permissions ---
//    VDN_RAAST_FT_IN_SESSION(283, PARENT_NODE, "Raast Inbound Tracker Log"),
//    VDN_RAAST_FT_IN_VIEW(284, VDN_RAAST_FT_IN_SESSION, "Raast Inbound Tracker View"),
//
//    // --- RaastFTOutTrackerListView Access Permissions ---
//    VDN_RAAST_FT_OUT_SESSION(285, PARENT_NODE, "Raast Outbound Tracker Log"),
//    VDN_RAAST_FT_OUT_VIEW(286, VDN_RAAST_FT_OUT_SESSION, "Raast Outbound Tracker View"),
//
//
//    // *** RaastAccessTokenListView Access Permissions (NEW) ***
//    VDN_RAAST_ACCESS_TOKEN_SESSION(287, PARENT_NODE, "Raast Access Token Management"),
//    VDN_RAAST_ACCESS_TOKEN_VIEW(288, VDN_RAAST_ACCESS_TOKEN_SESSION, "Raast Access Token View"),
//
//
//    // Compliance Log Access Permissions
//    ////// added by Samreen koondhar 08/10/25 //////
//    VDN_COMPLIANCE_LOG_SESSION(289, PARENT_NODE, "Compliance Log Monitoring"),
//    VDN_COMPLIANCE_LOG_LIST(290, VDN_COMPLIANCE_LOG_SESSION, "Compliance Log List"),
//    VDN_COMPLIANCE_LOG_VIEW(291, VDN_COMPLIANCE_LOG_LIST, "Compliance Log View"),
//    VDN_COMPLIANCE_LOG_CREATE(292, VDN_COMPLIANCE_LOG_LIST, "Compliance Log Create"),
//    VDN_COMPLIANCE_LOG_EDIT(293, VDN_COMPLIANCE_LOG_LIST, "Compliance Log Edit"),
//    VDN_COMPLIANCE_LOG_TRANSACTIONCODE_DROPDOWN(294, VDN_COMPLIANCE_LOG_LIST, "Compliance Log Transaction Code Dropdown"), // <-- Naya item yahan add hua
//
//
/////  ///////// ////// added by Samreen koondhar 10/10/25 //////
//
//FRAUD_MANAGEMENT_SYSTEM(295, PARENT_NODE, "Fraud Management System"),
//    FRM_CONFIGURATION(296, FRAUD_MANAGEMENT_SYSTEM, "Configuration"),
//    FRM_RULES(297, FRM_CONFIGURATION, "Rules"),
//
//    FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG(298, FRM_RULES, "Transaction Type Rules List"),
//    FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_LIST(299, FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG, "Transaction Type Rules List"),
//    FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_VIEW(300, FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG, "Transaction Type Rules View"),
//    FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_ENABLE_DISABLE(303, FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG, "Transaction Type Rules Enable/Disable"),
//    FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_EDIT(304, FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG, "Transaction Type Rules Edit"),
//    FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_CREATE(305, FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG, "Transaction Type Rules Create"),
//
//    FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG(306, FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG, "Transaction Type Rules Details"),
//    FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_LIST(307, FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG, "Transaction Type Rules Details List"),
//    FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_VIEW(308, FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG, "Transaction Type Rules Details View"),
//    FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_ENABLE_DISABLE(309, FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG, "Transaction Type Rules Details Enable Disable"),
//    FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_EDIT(310, FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG, "Transaction Type Rules Details Edit"),
//    FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_CREATE(311, FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG, "Transaction Type Rules Details Create"),
//
//// ********* Raast Reject Code
//    ///////////// added by Samreen koondhar 23/10/2025//////
//    VDN_RAAST_REJECT_CODE_SESSION(312, PARENT_NODE, "Raast Reject Code"),
//    VDN_RAAST_REJECT_CODE_VIEW(313, VDN_RAAST_REJECT_CODE_SESSION, "Raast Reject Code List"),
//
//    VDN_RAAST_MESSAGE_LOG_SESSION(314, PARENT_NODE, "Raast Message Log"),
//    VDN_RAAST_MESSAGE_LOG_VIEW(315, VDN_RAAST_MESSAGE_LOG_SESSION, "Raast Message Log List");
////    Edited: Max Value -> 315
//
//    ;
//
//    private static final MyLogger logger = MyLogger.getLogger(Access.class);
//    private static final Map<Integer, Access> bit2access = Collections.synchronizedMap(new HashMap<Integer, Access>());
//
//    private Integer bitNo;
//    private Access parent;
//    private Access owner;
//    private String name;
//    private List<Access> children = Collections.synchronizedList(new ArrayList<Access>());
//    private boolean doLog = true;
//    private boolean enabled = true;
//
//    Access(String name) {
//        this.name = name;
//    }
//
//    Access(Access parent, String name) {
//        this.name = name;
//        this.parent = parent;
//    }
//
//    Access(Integer bitNo, Access parent, String name) {
//        this.bitNo = bitNo;
//        this.parent = parent;
//        this.name = name;
//    }
//
//    Access(Integer bitNo, Access parent, Access owner, String name, boolean doLog) {
//        this.bitNo = bitNo;
//        this.parent = parent;
//        this.name = name;
//        this.owner = owner;
//        this.doLog = doLog;
//    }
//
//    Access(Integer bitNo, Access parent, Access owner, String name) {
//        this.bitNo = bitNo;
//        this.parent = parent;
//        this.name = name;
//        this.owner = owner;
//    }
//
//    Access(Integer bitNo, Access parent, String name, boolean doLog) {
//        this.bitNo = bitNo;
//        this.parent = parent;
//        this.name = name;
//        this.doLog = doLog;
//    }
//
//    Access(Integer bitNo, Access parent, String name, boolean doLog, boolean enabled) {
//        this.bitNo = bitNo;
//        this.parent = parent;
//        this.name = name;
//        this.doLog = doLog;
//        this.enabled = enabled;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public Integer getBitNo() {
//        return bitNo;
//    }
//
//    public Access getParent() {
//        return parent;
//    }
//
//    public List<Access> getChildren() {
//        return children;
//    }
//
//    public boolean isDoLog() {
//        return doLog;
//    }
//
//    public boolean isEnabled() {
//        return enabled;
//    }
//
//    @Override
//    public String toString() {
//        return name;
//    }
//
//    public static void init() {
//        HashSet<Integer> bitSet = new HashSet<Integer>();
//
//        //Hardcoded from wicket file
////        String disables = ConfigUtil.getProperty(ConfigUtil.APP_DISABLE_ACCESS);
//        String disables = "ISSUE_TRACKING";
//
//        if (disables == null)
//            return;
//        int max = Integer.MIN_VALUE;
//        String[] dis = disables.split(";");
//        for (Access access : Access.values()) {
//            if (access.bitNo == null) {
//                access.bitNo = access.ordinal();
//                access.doLog = false;
//                logger.warn("Undefined bit no for [%s]", access.name());
//            }
//            if (bitSet.contains(access.bitNo))
//                throw new SwitchUIRuntimeException(String.format("Duplicate bitNo for [%s]", access.name));
//            else {
//                bitSet.add(access.bitNo);
//                if (access.bitNo > max)
//                    max = access.bitNo;
//            }
//
//            if (access.parent != null)
//                access.parent.children.add(access);
//            bit2access.put(access.bitNo, access);
//
//            for (String di : dis) {
//                if (access.name().matches(di)) {
//                    access.enabled = false;
//                    logger.debug("Access Disabled: " + access.name());
//                    break;
//                }
//            }
//        }
//
//        if (logger.isDebugEnabled()) {
//            StringBuilder builder = new StringBuilder("Free bit no: ");
//            for (int i = 0; i <= max; i++)
//                if (!bitSet.contains(i))
//                    builder.append(i).append(",");
//            logger.debug(builder.toString());
//        }
//    }
//
//    public static Access findByBitNo(int bitNo) {
//        return bit2access.get(bitNo);
//    }
//
//    /* public Access getOwner() {
//        return owner;
//    }*/
//
//    public void setOwner(Access owner) {
//        this.owner = owner;
//    }
//
//    public Pair<Access, Access> getParentOwner(Access access) {
//        Access parent = access.getParent();
//        if (parent != null) {
//            if (parent.getOwner() != null)
//                return new Pair<Access, Access>(parent.getOwner(), access);
//            else
//                return getParentOwner(parent);
//        }
//        return null;
//    }
//
//    public Access getOwner() {
//        /* if (this.getOwner() != null)
//            return this.getOwner();
//        *//*else {
//            access = access.getParent();
//            if (access != null)
//                return getOwner(access);
//        }*//*
//        return null;*/
//        return owner;
//    }
//
//    public Pair<Access, Access> getChildOwner(Access access) {
//        if (access.getOwner() != null)
//            return new Pair<Access, Access>(access.getOwner(), access);
//        List<Access> children = access.getChildren();
//        for (Access child : children) {
//            if (child.getOwner() != null)
//                return new Pair<Access, Access>(child.getOwner(), child);
//            else
//                getChildOwner(child);
//        }
//        return null;
//    }
//
//}



package com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission;

import com.gmail.moeez.spring.Configuration.Logging.MyLogger;
import com.gmail.moeez.spring.Backend.Models.User.SwitchUIRuntimeException;
import com.gmail.moeez.spring.services.BackEndUtility.Pair;

import java.util.*;

public enum Access {

    ROOT(0, null, "Root"),
//

    //Vaadin Access Starts from here.

    PARENT_NODE(100, ROOT, "Illicocash Permissions"),

    VDN_USER_ROLE(101, PARENT_NODE, "User Roles"),
    VDN_USER_ROLE_LIST(102, VDN_USER_ROLE, "User Roles List"),
    VDN_USER_ROLE_VIEW(103, VDN_USER_ROLE, "User Roles View"),
    VDN_USER_ROLE_EDIT(104, VDN_USER_ROLE, "User Roles Edit"),
    VDN_USER_ROLE_CREATE(105, VDN_USER_ROLE, "User Roles Create"),
    VDN_USER_ROLE_PERMISSION_REPORT(177, VDN_USER_ROLE, "Roles Permissions Report"),

    VDN_USER(106, PARENT_NODE, "Users"),
    VDN_USER_LIST(107, VDN_USER, "Users List"),
    VDN_USER_VIEW(108, VDN_USER, "Users View"),
    VDN_USER_EDIT(109, VDN_USER, "Users Edit"),
    VDN_USER_CREATE(110, VDN_USER, "Users Create"),
    VDN_USER_CHANGE_PWD(111, VDN_USER, "Change User Password"),
    VDN_EXPEL_USER(112, VDN_USER, "Expel User Session"),


    VDN_SMS_LOG(113, PARENT_NODE, "SMS Log"),
    VDN_SMS_LOG_VIEW(114, VDN_SMS_LOG, "SMS Log View"),
    VDN_SMS_LOG_LIST(115, VDN_SMS_LOG, "SMS Log List"),
    VDN_SMS_LOG_SENDMESSAGE(169, VDN_SMS_LOG, "SMS Log Send Message"),


    VDN_SMS_OTP_LOG(116, PARENT_NODE, "SMS OTP Log"),
    VDN_SMS_OTP_LOG_VIEW(117, VDN_SMS_OTP_LOG, "SMS OTP Log View"),
    VDN_SMS_OTP_LOG_LIST(118, VDN_SMS_OTP_LOG, "SMS OTP Log List"),
    VDN_SMS_OTP_LOG_SENDOTP(171, VDN_SMS_OTP_LOG, "SMS OTP Log Send OTP"),

    VDN_NOTIFICATION_LOG(119, PARENT_NODE, "Notifications Log"),
    VDN_NOTIFICATION_LOG_VIEW(120, VDN_NOTIFICATION_LOG, "Notifications Log View"),
    VDN_NOTIFICATION_LOG_LIST(121, VDN_NOTIFICATION_LOG, "Notifications Log List"),
    VDN_NOTIFICATION_LOG_SENDNOTIFICATION(170, VDN_NOTIFICATION_LOG, "Notifications Log Send Notification"),

    VDN_NOTIFICATION_CONFIG(122, PARENT_NODE, "Notifications Config"),
    VDN_NOTIFICATION_CONFIG_VIEW(123, VDN_NOTIFICATION_CONFIG, "Notifications Config View"),
    VDN_NOTIFICATION_CONFIG_LIST(124, VDN_NOTIFICATION_CONFIG, "Notifications Config List"),
    VDN_NOTIFICATION_CONFIG_CREATE(125, VDN_NOTIFICATION_CONFIG, "Notifications Config Create"),
    VDN_NOTIFICATION_CONFIG_EDIT(126, VDN_NOTIFICATION_CONFIG, "Notifications Config Edit"),
    VDN_NOTIFICATION_CONFIG_DELETE(172, VDN_NOTIFICATION_CONFIG, "Notifications Config Delete"),

    VDN_SMS_CONFIG(127, PARENT_NODE, "SMS Config"),
    VDN_SMS_CONFIG_VIEW(128, VDN_SMS_CONFIG, "SMS Config View"),
    VDN_SMS_CONFIG_LIST(129, VDN_SMS_CONFIG, "SMS Config List"),
    VDN_SMS_CONFIG_CREATE(130, VDN_SMS_CONFIG, "SMS Config Create"),
    VDN_SMS_CONFIG_EDIT(131, VDN_SMS_CONFIG, "SMS Config View Edit"),

    VDN_CUSTOMER_NOTIFICATIONS_CONFIG(132, PARENT_NODE, "Customer Notifications Config"),
    VDN_CUSTOMER_NOTIFICATIONS_CONFIG_VIEW(133, VDN_CUSTOMER_NOTIFICATIONS_CONFIG, "Customer Notifications Config View"),
    VDN_CUSTOMER_NOTIFICATIONS_CONFIG_LIST(134, VDN_CUSTOMER_NOTIFICATIONS_CONFIG, "Customer Notifications Config List"),
    VDN_CUSTOMER_NOTIFICATIONS_CONFIG_CREATE(135, VDN_CUSTOMER_NOTIFICATIONS_CONFIG, "Customer Notifications Config Create"),
    VDN_CUSTOMER_NOTIFICATIONS_CONFIG_EDIT(136, VDN_CUSTOMER_NOTIFICATIONS_CONFIG, "Customer Notifications Config View Edit"),

    VDN_ADVERTISEMENT_CONFIG(137, PARENT_NODE, "Advertisement Config"),
    VDN_ADVERTISEMENT_CONFIG_VIEW(138, VDN_ADVERTISEMENT_CONFIG, "Advertisement Config View"),
    VDN_ADVERTISEMENT_CONFIG_LIST(139, VDN_ADVERTISEMENT_CONFIG, "Advertisement Config List"),
    VDN_ADVERTISEMENT_CONFIG_CREATE(140, VDN_ADVERTISEMENT_CONFIG, "Advertisement Config Create"),
    VDN_ADVERTISEMENT_CONFIG_EDIT(141, VDN_ADVERTISEMENT_CONFIG, "Advertisement Config View Edit"),

    VDN_SECURITY_QUESTIONS(142, PARENT_NODE, "Security Questions"),
    VDN_SECURITY_QUESTIONS_VIEW(143, VDN_SECURITY_QUESTIONS, "Security Questions View"),
    VDN_SECURITY_QUESTIONS_LIST(144, VDN_SECURITY_QUESTIONS, "Security Questions List"),

    VDN_CUSTOMER_SECURITY_QUESTIONS(145, PARENT_NODE, "Customer Security Questions"),
    VDN_CUSTOMER_SECURITY_QUESTIONS_VIEW(146, VDN_CUSTOMER_SECURITY_QUESTIONS, "Customer Security Questions View"),
    VDN_CUSTOMER_SECURITY_QUESTIONS_LIST(147, VDN_CUSTOMER_SECURITY_QUESTIONS, "Customer Security Questions List"),


    VDN_SECURITY_LOGGING(148, PARENT_NODE, "Security Logging"),
    VDN_SECURITY_LOGGING_VIEW(149, VDN_SECURITY_LOGGING, "Security Logging View"),
    VDN_SECURITY_LOGGING_LIST(150, VDN_SECURITY_LOGGING, "Security Logging List"),

    VDN_SWITCH_RESPONSE_CODES(151, PARENT_NODE, "Switch Response Codes"),
    VDN_SWITCH_RESPONSE_CODES_VIEW(152, VDN_SWITCH_RESPONSE_CODES, "Switch Response Codes View"),
    VDN_SWITCH_RESPONSE_CODES_LIST(153, VDN_SWITCH_RESPONSE_CODES, "Switch Response Codes List"),
    VDN_SWITCH_RESPONSE_CODES_EDIT(154, VDN_SWITCH_RESPONSE_CODES, "Switch Response Codes View Edit"),

    VDN_TRANSACTION_LOG(155, PARENT_NODE, "Transaction Log"),
    VDN_TRANSACTION_LOG_VIEW(156, VDN_TRANSACTION_LOG, "Transaction Log View"),
    VDN_TRANSACTION_LOG_LIST(157, VDN_TRANSACTION_LOG, "Transaction Log List"),
    VDN_TRANSACTION_LOG_TRANSACTIONCODE_DROPDOWN(158, VDN_TRANSACTION_LOG, "Transaction Code Drop-Down"),


    VDN_APPUSERS_GOOGLEMAPS(159, PARENT_NODE, "illico Users Google Maps"),
    VDN_APPUSERS_GOOGLEMAPS_VIEW(160, VDN_APPUSERS_GOOGLEMAPS, "illico Users Google Maps View"),
    VDN_APPUSERS_GOOGLEMAPS_LIST(161, VDN_APPUSERS_GOOGLEMAPS, "illico Users Google Maps List"),

    VDN_CUSTOMER_SEND_PIN_HISTORY(162, PARENT_NODE, "Customer PIN SEND"),
    VDN_CUSTOMER_SEND_PIN_HISTORY_LIST(163, VDN_CUSTOMER_SEND_PIN_HISTORY, "Customer PIN SEND List"),
    VDN_CUSTOMER_SEND_PIN_HISTORY_ISSUE(164, VDN_CUSTOMER_SEND_PIN_HISTORY, "Customer PIN SEND Issue"),
    VDN_CUSTOMER_SEND_PIN_HISTORY_VIEW(165, VDN_CUSTOMER_SEND_PIN_HISTORY, "Customer PIN SEND View"),
    VDN_CUSTOMER_SEND_PIN_HISTORY_DOWNLOAD(166, VDN_CUSTOMER_SEND_PIN_HISTORY, "Customer PIN SEND Download"),


    VDN_ACTIVETRANSACTION_LOG(167, PARENT_NODE, "Active Transaction Log"),
    VDN_ACTIVETRANSACTION_LOG_LIST(168, VDN_ACTIVETRANSACTION_LOG, "Active Transaction Log List"),

    VDN_MW_CUSTOMER(173, PARENT_NODE, "Customers"),
    VDN_MW_CUSTOMER_VIEW(174, VDN_MW_CUSTOMER, "Customers View"),
    VDN_MW_CUSTOMER_LIST(175, VDN_MW_CUSTOMER, "Customers List"),
    VDN_MW_CUSTOMER_STATUS(196, VDN_MW_CUSTOMER, "Customers Status Update"),

    ////// region Anas ///////

    /*Added by Anas for user role permission report*/

    VDN_USER_PERMISSION_REPORT(176, VDN_USER, "User Roles Permissions Report"),

    ////// endregion //////

    VDN_MW_MERCHANT(178, PARENT_NODE, "Merchants"),
    VDN_MW_MERCHANT_VIEW(179, VDN_MW_CUSTOMER, "Merchants View"),
    VDN_MW_MERCHANT_LIST(180, VDN_MW_CUSTOMER, "Merchants List"),

    VDN_MW_MERCHANT_SESSION(181, PARENT_NODE, "Merchants Session"),
    VDN_MW_MERCHANT_SESSION_VIEW(182, VDN_MW_MERCHANT_SESSION, "Merchants Session View"),
    VDN_MW_MERCHANT_SESSION_LIST(183, VDN_MW_MERCHANT_SESSION, "Merchants Session List"),

    VDN_MW_SDC(184, PARENT_NODE, "SDC"),
    VDN_MW_SDC_VIEW(185, VDN_MW_SDC, "SDC View"),
    VDN_MW_SDC_LIST(186, VDN_MW_SDC, "SDC List"),

    VDN_MW_SDC_SESSION(187, PARENT_NODE, "SDC Session"),
    VDN_MW_SDC_SESSION_VIEW(188, VDN_MW_SDC_SESSION, "SDC Session View"),
    VDN_MW_SDC_SESSION_LIST(189, VDN_MW_SDC_SESSION, "SDC Session List"),

//    VDN_MW_AGENT(190, PARENT_NODE, "Agent"),
//    VDN_MW_AGENT_VIEW(191, VDN_MW_AGENT, "Agent View"),
//    VDN_MW_AGENT_LIST(192, VDN_MW_AGENT, "Agent List"),
//
//    VDN_MW_AGENT_SESSION(193, PARENT_NODE, "Agent Session"),
//    VDN_MW_AGENT_SESSION_VIEW(194, VDN_MW_AGENT_SESSION, "Agent Session View"),
//    VDN_MW_AGENT_SESSION_LIST(195, VDN_MW_AGENT_SESSION, "Agent Session List"),



    ///////////////////////// Babar Added on 16/9/2022 - Start  //////////////////////////////


    VDN_MW_CUSTOMER_SESSION(197, PARENT_NODE, "Customers Session"),
    VDN_MW_CUSTOMER_SESSION_VIEW(198, VDN_MW_CUSTOMER_SESSION, "Customers Session View"),
    VDN_MW_CUSTOMER_SESSION_LIST(199, VDN_MW_CUSTOMER_SESSION, "Customers Session List"),
    VDN_MW_CUSTOMER_SESSION_LOGOUT(200, VDN_MW_CUSTOMER_SESSION, "Customers Session Logout"),

    //      Huzaifa Elahi Customer Device Session History 20/06/25
    VDN_MW_CUSTOMER_DEVICE_HISTORY(260, PARENT_NODE, "Customers Device History"),
    VDN_MW_CUSTOMER_DEVICE_HISTORY_LIST_VIEW(261, VDN_MW_CUSTOMER_DEVICE_HISTORY, "Customers Session Device History"),
    //      Huzaifa Elahi Customer Device Session History 20/06/25



    VDN_MW_SDC_SESSION_LOGOUT(201, VDN_MW_SDC_SESSION, "Sdc Session Logout"),
    VDN_MW_MERCHANT_SESSION_LOGOUT(202, VDN_MW_MERCHANT_SESSION, "Merchant Session Logout"),


    ///////////////////////// Babar Added on 16/9/2022 - Start  //////////////////////////////


    ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////

    VDN_MW_CUSTOMER_ACTIVITY_LOGGING(203, PARENT_NODE, "Customers Session"),
    VDN_MW_CUSTOMER_ACTIVITY_LOGGING_LIST(204, VDN_MW_CUSTOMER_ACTIVITY_LOGGING, "Customers Session List"),


    VDN_MW_CUSTOMER_ACTIVITY_LOGOUT(205, PARENT_NODE, "Customers Activity Logout"),
    VDN_MW_CUSTOMER_ACTIVITY_LOGOUT_LIST(206, VDN_MW_CUSTOMER_ACTIVITY_LOGOUT, "Customers Activity Logout List"),


    VDN_MW_MERCHANT_ACTIVITY_LOGOUT(207, PARENT_NODE, "Merchant Activity Logout"),
    VDN_MW_MERCHANT_ACTIVITY_LOGOUT_LIST(208, VDN_MW_MERCHANT_ACTIVITY_LOGOUT, "Merchant Activity Logout List"),


    VDN_MW_SDC_ACTIVITY_LOGOUT(209, PARENT_NODE, "Sdc Activity Logout"),
    VDN_MW_SDC_ACTIVITY_LOGOUT_LIST(210, VDN_MW_SDC_ACTIVITY_LOGOUT, "Sdc Activity Logout List"),



    ///////////////////////// Babar Added on 19/9/2022 - Start  //////////////////////////////


    ///////////////////////// Babar Added on 26/9/2022 - Start  //////////////////////////////


    VDN_CHANNELS_CONFIGURATION(211, PARENT_NODE, "Channel Configuration"),
    VDN_CHANNELS_CONFIGURATION_VIEW(212, VDN_CHANNELS_CONFIGURATION, "Channel Configuration View"),
    VDN_CHANNELS_CONFIGURATION_LIST(213, VDN_CHANNELS_CONFIGURATION, "Channel Configuration List"),
    VDN_CHANNELS_CONFIGURATION_EDIT(214, VDN_CHANNELS_CONFIGURATION, "Channel Configuration View Edit"),


    ///////////////////////// Babar Added on 26/9/2022 - End  //////////////////////////////

    ///////////////////////// Huzaifa Added on 9/29/2022 - Start ////////////////////////

    VDN_CHANNELS_CONFIGURATION_LOGIN(215, PARENT_NODE, "Channel Configuration Login"),
    VDN_CHANNELS_CONFIGURATION_LOGIN_VIEW(216, VDN_CHANNELS_CONFIGURATION_LOGIN, "Channel Configuration Login View"),
    VDN_CHANNELS_CONFIGURATION_LOGIN_LIST(217, VDN_CHANNELS_CONFIGURATION_LOGIN, "Channel Configuration Login List"),
    VDN_CHANNELS_CONFIGURATION_LOGIN_EDIT(218, VDN_CHANNELS_CONFIGURATION_LOGIN, "Channel Configuration View Login Edit"),

    ///////////////////////// Huzaifa Added on 9/29/2022 - End ////////////////////////



    ///////////////////////// Huzaifa Added on 10/6/2022 - Start ////////////////////////

    VDN_SMS_OTP_AUDIT_LOGGING(219, PARENT_NODE, "SMS OTP Audit Logging"),
    VDN_SMS_OTP_AUDIT_LOGGING_VIEW(220, VDN_SMS_OTP_AUDIT_LOGGING, "SMS OTP Audit Logging View"),
    VDN_SMS_OTP_AUDIT_LOGGING_LIST(221, VDN_SMS_OTP_AUDIT_LOGGING, "SMS OTP Audit Logging List"),
    VDN_SMS_OTP_AUDIT_LOGGING_SENDOTP(222, VDN_SMS_OTP_AUDIT_LOGGING, "SMS OTP Audit Logging OTP"),


    VDN_SMS_AUDIT_LOGGING(223, PARENT_NODE, "SMS Audit Logging"),
    VDN_SMS_AUDIT_LOGGING_VIEW(224, VDN_SMS_AUDIT_LOGGING, "SMS Audit Logging View"),
    VDN_SMS_AUDIT_LOGGING_LIST(225, VDN_SMS_AUDIT_LOGGING, "SMS Audit Logging List"),
    VDN_SMS_AUDIT_LOGGING_SENDOTP(226, VDN_SMS_AUDIT_LOGGING, "SMS Audit Logging OTP"),


    VDN_NOTIFICATION_AUDIT_LOGGING(227, PARENT_NODE, "Notifications Audit Logging"),
    VDN_NOTIFICATION_AUDIT_LOGGING_VIEW(228, VDN_NOTIFICATION_AUDIT_LOGGING, "Notifications Audit Logging View"),
    VDN_NOTIFICATION_AUDIT_LOGGING_LIST(229, VDN_NOTIFICATION_AUDIT_LOGGING, "Notifications Audit Logging List"),
    VDN_NOTIFICATION_AUDIT_LOGGING_SENDNOTIFICATION(230, VDN_NOTIFICATION_AUDIT_LOGGING, "Notifications Audit Logging Send Notification"),

    ///////////////////////// Huzaifa Added on 10/6/2022 - End ////////////////////////

    ////////////////////////////////Added by hiba 8/12/22   ///////////////////
    VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY(231, VDN_MW_CUSTOMER, "Customer Security Questions SEND"),
    VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY_LIST(232, VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY, "Customer Security Questions SEND List"),
    VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY_ISSUE(233, VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY, "Customer Security Questions SEND Issue"),
    VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY_VIEW(234, VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY, "Customer Security Questions SEND View"),
    VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY_DOWNLOAD(235, VDN_CUSTOMER_SEND_SECURITY_QUESTIONS_HISTORY, "Customer Security Questions SEND Download"),

///// END////
//    email huzaifa
    ///////////////////////// Hritik Added on 14/6/2023 - Start ////////////////////////
    VDN_CUSTOMER_EMAILS_CONFIG(251, PARENT_NODE, "Customer Emails Config"),
    VDN_CUSTOMER_EMAILS_CONFIG_CREATE(252, VDN_CUSTOMER_EMAILS_CONFIG, "Customer Emails Config Create"),
    VDN_CUSTOMER_EMAILS_CONFIG_VIEW(253, VDN_CUSTOMER_NOTIFICATIONS_CONFIG, "Customer Emails Config View"),
    VDN_CUSTOMER_EMAILS_CONFIG_LIST(254, VDN_CUSTOMER_EMAILS_CONFIG, "Customer Emails Config List"),
    VDN_CUSTOMER_EMAILS_CONFIG_EDIT(255, VDN_CUSTOMER_EMAILS_CONFIG, "Customer Emails Config View Edit"),
    ///////////////////////// Hritik Added on 14/6/2023 - End ////////////////////////
//email huzaifa

    //   HUZAIFAE Device Bind
    VDN_DEVICE_BIND_SESSION(236, PARENT_NODE, "Device Bind"),
    VDN_DEVICE_BIND_LIST_VIEW(237, VDN_DEVICE_BIND_SESSION, "Device Bind List"),
    VDN_DEVICE_BIND_CHECKER_VIEW(238, VDN_DEVICE_BIND_SESSION, "Device Bind Checker List"),
    VDN_DEVICE_BIND_DELETE_VIEW(239, VDN_DEVICE_BIND_SESSION, "Device Bind Delete List"),


    VDN_GLOBAL_DEVICE_BIND_SESSION(240, PARENT_NODE, "Global Device Bind"),
    VDN_GLOBAL_DEVICE_BIND_CHECKER(241, VDN_GLOBAL_DEVICE_BIND_SESSION, "Global Device Bind Checker"),

    //    HUZAIFAE Device Bind

    ////// added by fatima 17/06/25 //////
    VDN_CUSTOMER_CONFIG(262, PARENT_NODE, "Customer Config"),
    VDN_CUSTOMER_CONFIG_VIEW(263, VDN_CUSTOMER_CONFIG, "Customer Config View"),
    VDN_CUSTOMER_CONFIG_LIST(264, VDN_CUSTOMER_CONFIG, "Customer Config List"),


    VDN_SESSION_CONFIG(265, PARENT_NODE, "Session Config"),
    VDN_SESSION_CONFIG_VIEW(266, VDN_SESSION_CONFIG, "Session Config View"),
    VDN_SESSION_CONFIG_LIST(267, VDN_SESSION_CONFIG, "Session Config List"),

    VDN_MW_CUST_DEVICE_LOG(268, PARENT_NODE, "Customer Device Log"),
    VDN_MW_CUST_DEVICE_LOG_LIST(269, VDN_MW_CUST_DEVICE_LOG, "Customer Device Log List"),

    VDN_MW_CUST_DEVICE_BIND_LOG(270, PARENT_NODE, "Customer Device Bind Log"),
    VDN_MW_CUST_DEVICE_BIND_LOG_LIST(271, VDN_MW_CUST_DEVICE_BIND_LOG, "Customer Device Bind Log List"),

    VDN_MW_CUST_DEVICE_BIND_CONFIG(272, PARENT_NODE, "Customer Device Bind Config"),
    VDN_MW_CUST_DEVICE_BIND_CONFIG_LIST(273, VDN_MW_CUST_DEVICE_BIND_LOG, "Customer Device Bind Config List"),


    //    System Configuration
    ////// added by Samreen koondhar 29/09/25 //////
    VDN_SYSTEM_CONFIG_SESSION(274, PARENT_NODE, "System Configuration"),
    VDN_SYSTEM_CONFIG_VIEW(275, VDN_SYSTEM_CONFIG_SESSION, "System Configuration List"),

//    PACS Configuration
    ////// added by Samreen koondhar 29/09/25 //////
    VDN_PACS_CONFIG_SESSION(276, PARENT_NODE, "PACS Configuration"),
    VDN_PACS_CONFIG_LIST(277, VDN_PACS_CONFIG_SESSION, "PACS Configuration List"),
    VDN_PACS_CONFIG_VIEW(278, VDN_PACS_CONFIG_LIST, "PACS Configuration View"),
    VDN_PACS_CONFIG_CREATE(279, VDN_PACS_CONFIG_LIST, "PACS Configuration Create"),
    VDN_PACS_CONFIG_EDIT(280, VDN_PACS_CONFIG_LIST, "PACS Configuration Edit"),

    // --- RaastFtOutSafListView Access Permissions ---
    VDN_RAAST_SAF_OUT_SESSION(281, PARENT_NODE, "Raast SAF Outbound Log"),
    VDN_RAAST_SAF_OUT_VIEW(282, VDN_RAAST_SAF_OUT_SESSION, "Raast Outbound Log View"),

    // --- RaastFTInTrackerListView Access Permissions ---
    VDN_RAAST_FT_IN_SESSION(283, PARENT_NODE, "Raast Inbound Tracker Log"),
    VDN_RAAST_FT_IN_VIEW(284, VDN_RAAST_FT_IN_SESSION, "Raast Inbound Tracker View"),

    // --- RaastFTOutTrackerListView Access Permissions ---
    VDN_RAAST_FT_OUT_SESSION(285, PARENT_NODE, "Raast Outbound Tracker Log"),
    VDN_RAAST_FT_OUT_VIEW(286, VDN_RAAST_FT_OUT_SESSION, "Raast Outbound Tracker View"),


    // *** RaastAccessTokenListView Access Permissions (NEW) ***
    VDN_RAAST_ACCESS_TOKEN_SESSION(287, PARENT_NODE, "Raast Access Token Management"),
    VDN_RAAST_ACCESS_TOKEN_VIEW(288, VDN_RAAST_ACCESS_TOKEN_SESSION, "Raast Access Token View"),


    // Compliance Log Access Permissions
    ////// added by Samreen koondhar 08/10/25 //////
    VDN_COMPLIANCE_LOG_SESSION(289, PARENT_NODE, "Compliance Log Monitoring"),
    VDN_COMPLIANCE_LOG_LIST(290, VDN_COMPLIANCE_LOG_SESSION, "Compliance Log List"),
    VDN_COMPLIANCE_LOG_VIEW(291, VDN_COMPLIANCE_LOG_LIST, "Compliance Log View"),
    VDN_COMPLIANCE_LOG_CREATE(292, VDN_COMPLIANCE_LOG_LIST, "Compliance Log Create"),
    VDN_COMPLIANCE_LOG_EDIT(293, VDN_COMPLIANCE_LOG_LIST, "Compliance Log Edit"),
    VDN_COMPLIANCE_LOG_TRANSACTIONCODE_DROPDOWN(294, VDN_COMPLIANCE_LOG_LIST, "Compliance Log Transaction Code Dropdown"), // <-- Naya item yahan add hua


    ///  ///////// ////// added by Samreen koondhar 10/10/25 //////

    FRAUD_MANAGEMENT_SYSTEM(295, PARENT_NODE, "Fraud Management System"),
    FRM_CONFIGURATION(296, FRAUD_MANAGEMENT_SYSTEM, "Configuration"),
    FRM_RULES(297, FRM_CONFIGURATION, "Rules"),

    FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG(298, FRM_RULES, "Transaction Type Rules List"),
    FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_LIST(299, FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG, "Transaction Type Rules List"),
    FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_VIEW(300, FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG, "Transaction Type Rules View"),
    FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_ENABLE_DISABLE(303, FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG, "Transaction Type Rules Enable/Disable"),
    FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_EDIT(304, FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG, "Transaction Type Rules Edit"),
    FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG_CREATE(305, FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG, "Transaction Type Rules Create"),

    FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG(306, FRM_TRANSACTION_TYPE_RULE_KEY_CONFIG, "Transaction Type Rules Details"),
    FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_LIST(307, FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG, "Transaction Type Rules Details List"),
    FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_VIEW(308, FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG, "Transaction Type Rules Details View"),
    FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_ENABLE_DISABLE(309, FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG, "Transaction Type Rules Details Enable Disable"),
    FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_EDIT(310, FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG, "Transaction Type Rules Details Edit"),
    FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG_CREATE(311, FRM_TRANSACTION_TYPE_RULE_DETAIL_CONFIG, "Transaction Type Rules Details Create"),

// ********* Raast Reject Code
    ///////////// added by Samreen koondhar 23/10/2025//////
    VDN_RAAST_REJECT_CODE_SESSION(312, PARENT_NODE, "Raast Reject Code"),
    VDN_RAAST_REJECT_CODE_VIEW(313, VDN_RAAST_REJECT_CODE_SESSION, "Raast Reject Code List"),

    VDN_RAAST_MESSAGE_LOG_SESSION(314, PARENT_NODE, "Raast Message Log"),
    VDN_RAAST_MESSAGE_LOG_VIEW(315, VDN_RAAST_MESSAGE_LOG_SESSION, "Raast Message Log List");
//    Edited: Max Value -> 315

    ;

    private static final MyLogger logger = MyLogger.getLogger(Access.class);
    private static final Map<Integer, Access> bit2access = Collections.synchronizedMap(new HashMap<Integer, Access>());

    private Integer bitNo;
    private Access parent;
    private Access owner;
    private String name;
    private List<Access> children = Collections.synchronizedList(new ArrayList<Access>());
    private boolean doLog = true;
    private boolean enabled = true;

    // --- Constructors (No Change) ---
    Access(String name) {
        this.name = name;
    }

    Access(Access parent, String name) {
        this.name = name;
        this.parent = parent;
    }

    Access(Integer bitNo, Access parent, String name) {
        this.bitNo = bitNo;
        this.parent = parent;
        this.name = name;
    }

    Access(Integer bitNo, Access parent, Access owner, String name, boolean doLog) {
        this.bitNo = bitNo;
        this.parent = parent;
        this.name = name;
        this.owner = owner;
        this.doLog = doLog;
    }

    Access(Integer bitNo, Access parent, Access owner, String name) {
        this.bitNo = bitNo;
        this.parent = parent;
        this.name = name;
        this.owner = owner;
    }

    Access(Integer bitNo, Access parent, String name, boolean doLog) {
        this.bitNo = bitNo;
        this.parent = parent;
        this.name = name;
        this.doLog = doLog;
    }

    Access(Integer bitNo, Access parent, String name, boolean doLog, boolean enabled) {
        this.bitNo = bitNo;
        this.parent = parent;
        this.name = name;
        this.doLog = doLog;
        this.enabled = enabled;
    }
    // --- End Constructors ---

    // --- Getters and toString (No Change) ---
    public String getName() {
        return name;
    }

    public Integer getBitNo() {
        return bitNo;
    }

    public Access getParent() {
        return parent;
    }

    public List<Access> getChildren() {
        // <CHANGE> Deduplicate children using LinkedHashSet to preserve order and remove duplicates
        return new ArrayList<>(new LinkedHashSet<>(children));
    }

    public boolean isDoLog() {
        return doLog;
    }

    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public String toString() {
        return name;
    }
    // --- End Getters and toString ---


    public static void init() {
        HashSet<Integer> bitSet = new HashSet<Integer>();

        //Hardcoded from wicket file
//        String disables = ConfigUtil.getProperty(ConfigUtil.APP_DISABLE_ACCESS);
        String disables = "ISSUE_TRACKING";

        if (disables == null)
            return;
        int max = Integer.MIN_VALUE;
        String[] dis = disables.split(";");
        for (Access access : Access.values()) {
            if (access.bitNo == null) {
                access.bitNo = access.ordinal();
                access.doLog = false;
                logger.warn("Undefined bit no for [%s]", access.name());
            }
            if (bitSet.contains(access.bitNo))
                throw new SwitchUIRuntimeException(String.format("Duplicate bitNo for [%s]", access.name));
            else {
                bitSet.add(access.bitNo);
                if (access.bitNo > max)
                    max = access.bitNo;
            }


            if (access.parent != null) {
                if (!access.parent.children.contains(access)) {  // <-- CHECK FIRST
                    access.parent.children.add(access);
                } else {
                    // Log the accidental duplication attempt, which might be the underlying issue.
                    logger.warn(String.format("Duplicate child [%s] already exists in parent [%s] children list. Skipping addition.", access.name(), access.parent.name()));
                }
            }
            // *** END FIX ***

            bit2access.put(access.bitNo, access);

            for (String di : dis) {
                if (access.name().matches(di)) {
                    access.enabled = false;
                    logger.debug("Access Disabled: " + access.name());
                    break;
                }
            }
        }

        if (logger.isDebugEnabled()) {
            StringBuilder builder = new StringBuilder("Free bit no: ");
            for (int i = 0; i <= max; i++)
                if (!bitSet.contains(i))
                    builder.append(i).append(",");
            logger.debug(builder.toString());
        }
    }

    // --- Static Methods (No Change) ---
    public static Access findByBitNo(int bitNo) {
        return bit2access.get(bitNo);
    }

    public void setOwner(Access owner) {
        this.owner = owner;
    }

    public Pair<Access, Access> getParentOwner(Access access) {
        Access parent = access.getParent();
        if (parent != null) {
            if (parent.getOwner() != null)
                return new Pair<Access, Access>(parent.getOwner(), access);
            else
                return getParentOwner(parent);
        }
        return null;
    }

    public Access getOwner() {
        return owner;
    }

    public Pair<Access, Access> getChildOwner(Access access) {
        if (access.getOwner() != null)
            return new Pair<Access, Access>(access.getOwner(), access);
        List<Access> children = access.getChildren();
        for (Access child : children) {
            if (child.getOwner() != null)
                return new Pair<Access, Access>(child.getOwner(), child);
            else
                getChildOwner(child);
        }
        return null;
    }
}
package com.gmail.moeez.spring.util;

//import ir.fanap.nanoswitch.customer.Core;
//import ir.fanap.nanoswitch.security.jceadapter.JCESecurityModule;
//import ir.fanap.nanoswitch.util.encoders.Hex;
import org.apache.log4j.Logger;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class ConfigUtil {
    private static final Logger logger = Logger.getLogger(ConfigUtil.class);
    private static final Properties PROPERTIES = new Properties();

//    public static final JCESecurityModule SSM;

    public static final Key REPORT_DB_URL = new Key("report.db.url", true, false, false);
    public static final Key REPORT_DB_USERNAME = new Key("report.db.username", true, false, false);
    public static final Key REPORT_DB_PASSWORD = new Key("report.db.password", true, false, false);
    public static final Key REPORT_DB_SHOW_SQL = new Key("report.db.showSQL", true, false, false);
    public static final Key REPORT_DB_HBM2DDL = new Key("report.db.hbm2ddl", true, false, false);
    public static final Key REPORT_DB_SCHEMA = new Key("report.db.schema", true, false, false);
    //	public static final Key MAIN_DB_URL = new Key("db.url", true, false);
    public static final Key MAIN_DB_SCHEMA = new Key("db.schema", true, false, false);
/*
	public static final Key MAIN_DB_USERNAME = new Key("db.username", true, false);
	public static final Key MAIN_DB_PASSWORD = new Key("db.password", true, false);
	public static final Key MAIN_DB_SHOW_SQL = new Key("db.showSQL", true, false);
	public static final Key MAIN_DB_HBM2DDL = new Key("db.hbm2ddl", true, false);
*/

    public static final Key DEST_DB_URL = new Key("destDB.url", true, false, false);
    public static final Key DEST_DB_SCHEMA = new Key("destDB.schema", true, false, false);
    public static final Key DEST_DB_USERNAME = new Key("destDB.username", true, false, false);
    public static final Key DEST_DB_PASSWORD = new Key("destDB.password", true, false, false);
    public static final Key DEST_DB_SHOW_SQL = new Key("destDB.db.showSQL", true, false, false);
    public static final Key DEST_DB_HBM2DDL = new Key("destDB.db.hbm2ddl", true, false, false);

    public static final Key NS_ADDRESS = new Key("ns.address", true, true, false);
    public static final Key NS_PORT = new Key("ns.port", true, true, false);
    public static final Key NS_TIME_OUT = new Key("ns.timeout", true, true, false);
    public static final Key NS_REMOTE_MANAGER_PORT = new Key("ns.remote.manager.port", true, true, false);
    public static final Key NS_PID_FILE = new Key("ns.pid.file", true, true, false);
    public static final Key NS_SWITCH_ROOT_DIR = new Key("ns.switch.root.dir", true, true, false);
    // Asim Shahzad, Date : 6th Oct 2017, Desc : Added for SAF transaction count
    public static final Key SAF_COUNT = new Key("ns.saf.count", true, true, false);

    public static final Key Settle_ADDRESS = new Key("settle.address", true, true, false);
    public static final Key Settle_PORT = new Key("settle.port", true, true, false);
    public static final Key Settle_TIME_OUT = new Key("settle.timeout", true, true, false);
    public static final Key Settle_REMOTE_MANAGER_PORT = new Key("settle.remote.manager.port", true, true, false);
    public static final Key Settle_PID_FILE = new Key("settle.pid.file", true, true, false);
    public static final Key Settle_SWITCH_ROOT_DIR = new Key("settle.switch.root.dir", true, true, false);
    /**
     *  list of address and ports for remote manage that separeted by ;
     *  for examole 10.20.12.14;10.20.12.36
     */
    public static final Key Settle_REMOTE_MANAGER_ADRESSES = new Key("settle.remote.manager.addresses", true, true, false);
    public static final Key Settle_REMOTE_MANAGER_PORTS = new Key("settle.remote.manager.ports", true, true, false);

    public static final Key CORE_URL = new Key("core.url", true, false, false);
    public static final Key CORE_USERNAME = new Key("core.username", true, false, false);
    public static final Key CORE_PASSWORD = new Key("core.password", true, false, false);
    public static final Key CORE_BRANCH = new Key("core.branch", true, false, false);

    public static final Key IPG_SQLSERVER_ADDRESS = new Key("IPG.sqlServer.address", false, false, false);
    public static final Key IPG_SQLSERVER_PORT = new Key("IPG.sqlServer.port", false, false, false);
    public static final Key IPG_SQLSERVER_DATABASE = new Key("IPG.sqlServer.database", false, false, false);
    public static final Key IPG_SQLSERVER_USERNAME = new Key("IPG.sqlServer.username", false, false, false);
    public static final Key IPG_SQLSERVER_PASSWORD = new Key("IPG.sqlServer.password", false, false, false);
    public static final Key IPG_ENABLE = new Key("IPG.enable", false, false, false);

    public static final Key TMS_RMANAGER_ADDRESS = new Key("tms.rmanager.address", true, true, false);
    public static final Key TMS_RMANAGER_PORT = new Key("tms.rmanager.port", true, true, false);
    public static final Key TMS_RMANAGER_TIME_OUT = new Key("tms.rmanager.timeout", true, true, false);

    public static final Key TMS2_RMANAGER_ADDRESS = new Key("tms2.rmanager.address", true, true, false);
    public static final Key TMS2_RMANAGER_PORT = new Key("tms2.rmanager.port", true, true, false);
    public static final Key TMS2_RMANAGER_TIME_OUT = new Key("tms2.rmanager.timeout", true, true, false);

    public static final Key APP_ENABLE_DEBUG = new Key("app.enable.debug", false, false, false);
    public static final Key APP_ENABLE_SECURITY = new Key("app.enable.security", false, false, false);

    public static final Key APP_ENABLE_MONITORING = new Key("app.enable.monitoring", false, true, false);
    public static final Key APP_ENABLE_MONITORING_ISSUERI = new Key("app.enable.monitoring.issueri", false, true, false);
    public static final Key APP_ENABLE_MONITORING_SETTLEMENT = new Key("app.enable.monitoring.settlement", false, true, false);
    public static final Key APP_ENABLE_MONITORING_ATM = new Key("app.enable.monitoring.atm", false, true, false);
    public static final Key APP_ENABLE_NOTIFICATION = new Key("app.enable.notification", false, true, false);
    public static final Key APP_ENABLE_NOTIFICATION_TRX = new Key("app.enable.notification.trx", false, true, false);
    public static final Key APP_ENABLE_NOTIFICATION_ATM = new Key("app.enable.notification.atm", false, true, false);
    public static final Key APP_ENABLE_NOTIFICATION_APPNAME = new Key("app.enable.notification.appname", false, true, false);
    public static final Key APP_ENABLE_NOTIFICATION_META_MONITORING = new Key("app.enable.notification.metamonitoring", false, true, false);

    public static final Key APP_ENABLE_RESOURCE_EXCEPTION = new Key("app.enable.resource.exception", false, false, false);
    public static final Key APP_ENABLE_MULTI_WINDOW = new Key("app.enable.multiwindow", false, false, false);
    public static final Key APP_ENABLE_CORE = new Key("app.enable.core", false, false, false);
    public static final Key APP_ENABLE_CHECK_ACCOUNT = new Key("app.enable.check.account", false, false, false);
    public static final Key APP_ENABLE_SHOP_CHECK_ACCOUNT = new Key("app.enable.shop.check.account", false, false, false);
    public static final Key APP_DISABLE_ACCESS = new Key("app.disable.access", false, false, false);
    public static final Key APP_LOG_RELATIVE_PATH = new Key("app.log.relative.path", false, false, false);
    public static final Key APP_SHELL_COMMANDS = new Key("app.shell.commands", false, false, false);
    public static final Key APP_WEB_CONTEXT = new Key("app.web.context", false, false, false);
    public static final Key APP_WEB_XML_PATH = new Key("app.web.xml.path", false, false, false);

    public static final Key REPORT_PAGINATION_SIZE = new Key("report.pagination.size", false, true, false);
    public static final Key REPORT_BANK_TITLE = new Key("report.bank.title", false, true, false);
    public static final Key REPORT_BANK_LOGO = new Key("report.bank.logo", false, true, false);
    public static final Key REPORT_BANK_BG_LOGO = new Key("report.bank.bgLogo", false, true, false);
    public static final Key REPORT_SCHD_BASE_DIR = new Key("report.schd.base.dir", false, true, false);
    public static final Key BATCH_SHOP_CREATION_DIR = new Key("batch.shop.creation.dir", false, true, false);
    public static final Key ONLINE_BATCH_SHOP_CREATION_DIR = new Key("online.batch.shop.creation.dir", false, true, false);
    public static final Key TEMP_DIR = new Key("temp.dir", false, true, false);
    public static final Key FILE_PATH = new Key("file.path", false, true, false);

    public static Key SMS_SERVER_IP = new Key("sms.server.ip", false, false, false);
    public static Key SMS_SERVER_PORT = new Key("sms.server.port", false, false, false);

    public static Key JOURNAL_SERVER_IP = new Key("journal.server.ip", false, false, false);

    public static Key MONITORING_GEN_TEST_DATA = new Key("monitoring.gen.test.data", false, true, false);
    public static Key MONITORING_NOTIFICATION_WAITVAL = new Key("monitoring.notification.waitval", false, true, false);
    public static Key MONITORING_ATM_COUNT_PER_ROW = new Key("monitoring.atm.countPerRow", false, true, false);
    public static Key MONITORING_DIAGRAM_ALL_MAX_Y = new Key("monitoring.diagram.all.maxY", false, true, true);
    public static Key MONITORING_DIAGRAM_ALL_STEPS_Y = new Key("monitoring.diagram.all.stepsY", false, true, true);
    public static Key MONITORING_DIAGRAM_ISS_TERM_TYPE_MAX_Y = new Key("monitoring.diagram.issTermType.maxY", false, true, true);
    public static Key MONITORING_DIAGRAM_ISS_TERM_TYPE_STEPS_Y = new Key("monitoring.diagram.issTermType.stepsY", false, true, true);
    public static Key MONITORING_DIAGRAM_ISS_TRN_TYPE_MAX_Y = new Key("monitoring.diagram.issTrnType.maxY", false, true, true);
    public static Key MONITORING_DIAGRAM_ISS_TRN_TYPE_STEPS_Y = new Key("monitoring.diagram.issTrnType.stepsY", false, true, true);
    public static Key MONITORING_DIAGRAM_ISS_CHN_TYPE_MAX_Y = new Key("monitoring.diagram.issChnType.maxY", false, true, true);
    public static Key MONITORING_DIAGRAM_ISS_CHN_TYPE_STEPS_Y = new Key("monitoring.diagram.issChnType.stepsY", false, true, true);
    public static Key MONITORING_DIAGRAM_ACQ_TERM_TYPE_MAX_Y = new Key("monitoring.diagram.acqTermType.maxY", false, true, true);
    public static Key MONITORING_DIAGRAM_ACQ_TERM_TYPE_STEPS_Y = new Key("monitoring.diagram.acqTermType.stepsY", false, true, true);
    public static Key MONITORING_DIAGRAM_ACQ_TRN_TYPE_MAX_Y = new Key("monitoring.diagram.acqTrnType.maxY", false, true, true);
    public static Key MONITORING_DIAGRAM_ACQ_TRN_TYPE_STEPS_Y = new Key("monitoring.diagram.acqTrnType.stepsY", false, true, true);
    public static Key MONITORING_DIAGRAM_ACQ_CHN_TYPE_MAX_Y = new Key("monitoring.diagram.acqChnType.maxY", false, true, true);
    public static Key MONITORING_DIAGRAM_ACQ_CHN_TYPE_STEPS_Y = new Key("monitoring.diagram.acqChnType.stepsY", false, true, true);
    public static Key ATM_LASTTRX_INTERVAL = new Key("atm.lastTrx.interval", false, true, false);
    public static Key ATM_MAX_AMT = new Key("atm.max.amt", false, true, false);
    public static Key MONITORING_ISSUE_DOCUMENT_NO = new Key("monitoring_max_issue_document_no", false, true, false);
    public static Key ATM_ALERTING_INTERVAL = new Key("atm_alerting_interval", false, true, false);

    public static Key ATM_JOURNAL_PATH = new Key("atm.journal.path", false, false, false);
    public static Key JOURNAL_SERVER_PATH = new Key("journal.server.path", false, false, false);
    //Darvish Task1 =========================
    public static Key JOURNAL_SERVER_IP_FILE_NAME = new Key("journal.server.ip.file.name", false, false, false);
    //Darvish Task1 =========================
    public static Key ATM_IMAGE_PATH = new Key("atm.image.path", false, false, false);
    public static Key ATM_IMAGE_PATH2 = new Key("atm.image.path2", false, false, false);
    public static Key ATM_VIDEO_ARCHIVE_PATH = new Key("atm.video.archive.path", false, false, false);
    public static Key ATM_AUTH_USERNAME = new Key("atm.auth.username", false, false, false);
    public static Key ATM_AUTH_PASSWORD = new Key("atm.auth.password", false, false, false);
    public static Key JOURNAL_SERVER_USERNAME = new Key("journal.server.username", false, false, false);
    public static Key JOURNAL_SERVER_PASSWORD = new Key("journal.server.password", false, false, false);

    public static Key CHANNEL_IO_FILTERS = new Key("channel.io.filter", false, false, false);
    public static Key CHANNEL_PROTOCOL_CLASS = new Key("channel.protocol.class", false, false, false);

    public static Key LAST_EXECUTIN_IFX_TIME = new Key("last.executing.ifx.time", false, false, false);

    public static Key TMS_ACTIVE_PROFILE_GROUP = new Key("tms.active.profile.group", false, false, false);
    public static Key TMS_ROOT_DIR = new Key("tms.root.dir", false, false, false);
    public static final Key TMS_LOG_RELATIVE_PATH = new Key("tms.log.relative.path", false, false, false);
    public static Key TOMCAT_RESTART_PATH = new Key("tomcat.restart.path", false, false, false);
    public static Key HTTP_SESSION_TIMEOUT = new Key("http.session.timeout", false, false, false);


    public static Key MAX_LINE_NUM = new Key("max.line.num", false, true, false);
    public static Key REPORT_START_HOUR = new Key("report.start.hour", false, true, false);

    public static final Key CONFIG_MBI = new Key("config.mbi", false, false,false);

//    public static final ArrayList<Core> CORES_LIST = new ArrayList<Core>();

    public static final Key UI_LANGUAGE = new Key("ui.language", false, true, false);

//    static {
//        //URL resource = ConfigUtil.class.getResource("/LMK.jceks");
//        String file = ConfigUtil.class.getResource("/LMK.jceks").getFile();
//        try {
//            PROPERTIES.load(ConfigUtil.class.getResourceAsStream("/config.properties"));
//            SSM = new JCESecurityModule(file, "$3cureP@$$".toCharArray(),
//                    "org.bouncycastle.jce.provider.BouncyCastleProvider");
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//        String[] enabledCores = ConfigUtil.getProperty(ConfigUtil.APP_ENABLE_CORE).split(";");
//        for (String enabledCore : ConfigUtil.getProperty(ConfigUtil.APP_ENABLE_CORE).split(";")) {
//            if (enabledCore.equals("NEGIN_CORE"))
//                CORES_LIST.add(Core.NEGIN_CORE);
//            else if (enabledCore.equals("FANAP_CORE"))
//                CORES_LIST.add(Core.FANAP_CORE);
//            else if (enabledCore.contains("SADERAT_CORE"))
//                CORES_LIST.add(Core.Saderat_CORE);
//        }
//        logger.info("@#@ Cores: " + CORES_LIST);
//    }

    public static String getProperty(Key key) {
        return PROPERTIES.getProperty(key.getProp());
    }

    public static Boolean getBoolean(Key key) {
        String s = getProperty(key);
        return s != null ? Boolean.valueOf(s) : null;
    }

    public static Integer getInteger(Key key) {
        String s = getProperty(key);
        return s != null ? Integer.valueOf(s) : null;
    }

    public static Long getLong(Key key) {
        return Long.valueOf(getProperty(key));
    }

//    public static String getDecProperty(Key key) {
//        String value = getProperty(key);
//        if (value != null) {
//            try {
//                if (isDecryptionEnabled())
//                    return new String(SSM.rsaDecrypt(Hex.decode(value)));
//                else
//                    return getProperty(key);
//            } catch (Exception e) {
//                throw new RuntimeException(e);
//            }
//        }
//        return null;
//    }

    private static boolean isDecryptionEnabled() {
        String dec = PROPERTIES.getProperty("general.decryption.enabled", Boolean.TRUE.toString());
        return Boolean.valueOf(dec);
    }

    private static String getGroup() {
        return PROPERTIES.getProperty("general.group", "bank");
    }

    public static void storeProperty(Key key, String value) {
        String keyStr = key.getProp();
        ConfigUtil.setPropertiesValue(keyStr, value);
        try {
            InputStream is = new FileInputStream(ConfigUtil.class.getResource("/").getPath() + "config.properties");
            DataInputStream in = new DataInputStream(is);
            BufferedReader br = new BufferedReader(new InputStreamReader(in));
            String line = "", oldText = "";
            List<String> allConfig = new ArrayList<String>();
            while ((line = br.readLine()) != null) {
                allConfig.add(line);
            }
            br.close();
            allConfig.remove(allConfig.size() - 1);
            allConfig.add(keyStr + "=" + value);
            for (String s : allConfig) {
                oldText += s + "\r\n";
            }
            FileOutputStream outStream = new FileOutputStream(ConfigUtil.class.getResource("/").getPath() + "config.properties");
            outStream.write(oldText.getBytes());
            outStream.close();

        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }

    }

    public static class Key {
        private String prop;
        private boolean groupy;
        private boolean isEditable;
        private boolean isMNTRConf;

        private Key(String prop, boolean groupy, boolean isEditable, boolean isMNTRConf) {
            this.prop = prop;
            this.groupy = groupy;
            this.isEditable = isEditable;
            this.isMNTRConf = isMNTRConf;
        }

        public String getProp() {
            if (groupy)
                return String.format("%s.%s", getGroup(), prop);
            else
                return prop;
        }

        public boolean getGroupy() {
            return groupy;
        }

        public boolean getIsEditable() {
            return isEditable;
        }

        public boolean isMNTRConf() {
            return isMNTRConf;
        }

        public void setMNTRConf(boolean monitoring) {
            isMNTRConf = monitoring;
        }
    }

    public static void setPropertiesValue(String key, String value) {
        PROPERTIES.setProperty(key, value);
    }

    public static String getPropertiesValue(String key) {
        return PROPERTIES.getProperty(key);
    }

    public static void initializeProperties() throws IOException {
        PROPERTIES.load(ConfigUtil.class.getResourceAsStream("/config.properties"));
    }
}

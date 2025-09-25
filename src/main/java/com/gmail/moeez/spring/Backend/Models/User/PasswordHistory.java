package com.gmail.moeez.spring.Backend.Models.User;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Table;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Created by HP on 9/18/2019.
 */

@Entity
@Table(name = "user_pwd_history")
public class PasswordHistory implements IEntity<Long> {
    @javax.persistence.Id
    @GeneratedValue(generator="PWD_HIST_ID_SEQ-gen")
    @org.hibernate.annotations.GenericGenerator(name = "PWD_HIST_ID_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                    @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                    @org.hibernate.annotations.Parameter(name = "sequence_name", value = "PWD_HIST_ID_SEQ")
            })
    private Long id;

    @Column(name = "USER_ID")
    private String userId;

    @Column(name = "OLD_PWD")
    private String oldPwd;

    @Column(name = "SALT")
    private String salt;

    @Column(name = "NEW_PWD")
    private String newPwd;

    @Column(name = "PWD_CHANGE_DATE", updatable = false)
    private String passwordChangeDate;

    @Column(name = "PC_IP")
    private String PCIP;

    @Column(name = "MODIFIED_BY_USER")
    private String modifiedByUser;

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String iserId) {
        this.userId = iserId;
    }

    public String getOldPwd() {
        return oldPwd;
    }

    public void setOldPwd(String oldPwd) {
        this.oldPwd = oldPwd;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    public String getNewPwd() {
        return newPwd;
    }

    public void setNewPwd(String newPwd) {
        this.newPwd = newPwd;
    }

    public String getPasswordChangeDate() {
        DateFormat format = new SimpleDateFormat("yyyyMMddHHmmss", Locale.US);
        Date currDate = null;

        try {
            currDate = format.parse(passwordChangeDate);

            DateFormat df = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
            passwordChangeDate = df.format(currDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return passwordChangeDate;
    }

    public void setPasswordChangeDate(String passwordChangeDate) {
        this.passwordChangeDate = passwordChangeDate;
    }

    public String getPCIP() {
        return PCIP;
    }

    public void setPCIP(String PCIP) {
        this.PCIP = PCIP;
    }

    public String getModifiedByUser() {
        return modifiedByUser;
    }

    public void setModifiedByUser(String modifiedByUser) {
        this.modifiedByUser = modifiedByUser;
    }


}

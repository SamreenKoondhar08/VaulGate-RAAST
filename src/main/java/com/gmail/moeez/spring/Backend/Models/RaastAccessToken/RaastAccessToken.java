package com.gmail.moeez.spring.Backend.Models.RaastAccessToken;

import com.gmail.moeez.spring.Configuration.persistence.BaseEntity;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import javax.persistence.*;

/**
 * Created By Samreen Koondhar on 2025/10/1.
 */
@Entity
@DynamicUpdate
@Table(name = "RAAST_ACCESS_TOKEN")
public class RaastAccessToken extends BaseEntity<Long> {

    @Id
    @GeneratedValue(generator="RAAST_ACCESS_TOKEN_SEQ-gen")
    @GenericGenerator(name = "RAAST_ACCESS_TOKEN_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
            parameters = {
                    @Parameter(name = "optimizer", value = "pooled"),
                    @Parameter(name = "increment_size", value = "1"),
                    @Parameter(name = "sequence_name", value = "RAAST_ACCESS_TOKEN_SEQ")
            })
    @Column(name = "ID", nullable = false)
    private Long id;

    @Column(name = "ENTITY", length = 20)
    private String entity;

    @Column(name = "TOKEN", length = 4000)
    private String token;

    @Column(name = "CREATED_DATE")
    private Long createdDate;

    @Column(name = "CREATED_TIME")
    private Long createdTime;

    @Column(name = "EXPIRY_IN_SEC", length = 20)
    private String expiryInSec;

    @Column(name = "REFRESH_TOKEN", length = 4000)
    private String refreshToken;

    @Column(name = "IS_EXPIRED")
    private Integer isExpired;

    @Column(name = "REFRESH_TOKEN_EXPIRY", length = 20)
    private String refreshTokenExpiry;

    @Column(name = "USER_TYPE", length = 20)
    private String userType;

    public RaastAccessToken() {
    }

    // --- Getters and Setters ---

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }

    public String getEntity() {
        return entity;
    }

    public void setEntity(String entity) {
        this.entity = entity;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public Long getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Long createdDate) {
        this.createdDate = createdDate;
    }

    public Long getCreatedTime() {
        return createdTime;
    }

    public void setCreatedTime(Long createdTime) {
        this.createdTime = createdTime;
    }

    public String getExpiryInSec() {
        return expiryInSec;
    }

    public void setExpiryInSec(String expiryInSec) {
        this.expiryInSec = expiryInSec;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public Integer getIsExpired() {
        return isExpired;
    }

    public void setIsExpired(Integer isExpired) {
        this.isExpired = isExpired;
    }

    public String getRefreshTokenExpiry() {
        return refreshTokenExpiry;
    }

    public void setRefreshTokenExpiry(String refreshTokenExpiry) {
        this.refreshTokenExpiry = refreshTokenExpiry;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }
}
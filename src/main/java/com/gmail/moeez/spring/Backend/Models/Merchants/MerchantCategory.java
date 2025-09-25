package com.gmail.moeez.spring.Backend.Models.Merchants;

import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.*;

import javax.persistence.*;
import javax.persistence.Entity;
import javax.persistence.ForeignKey;
import javax.persistence.Table;

/**
 * Created by Dawood on 3/5/2020.
 */

@Entity
@Table(name = "MRM_MERCHANT_CATEGORY")
public class MerchantCategory implements IEntity<Long> {
        @Id
        @GeneratedValue(generator="MERCHANTCAT_SEQ-gen")
        @org.hibernate.annotations.GenericGenerator(name = "MERCHANTCAT_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
                parameters = {
                        @org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
                        @org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
                        @org.hibernate.annotations.Parameter(name = "sequence_name", value = "MERCHANTCAT_SEQ")
                })
        private Long code;

        @Column(name = "MCC_CODE")
        private String mcc_code;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "parent_cat")
        @org.hibernate.annotations.ForeignKey(name = "merchcat_parentcat_fk")
        private MerchantCategory parentCategory;

        private String name;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "creator_user")
        @org.hibernate.annotations.ForeignKey(name = "merch_cat_user_fk")
        protected User creatorUser;

//        @AttributeOverrides({
//                @AttributeOverride(name = "dayDate.date", column = @Column(name = "created_date")),
//                @AttributeOverride(name = "dayTime.dayTime", column = @Column(name = "created_time"))})
//        protected DateTime createdDateTime;

        @Column(name = "created_date")
        private String createdDate;

        @Column(name = "created_time")
        private String createdTime;

        @Column(name = "en_name", length = 150)
        private String englishName;

        @Column(name = "ISVISIBLE")
        private String isVisible;

        @Column(name = "ISASSIGNABLE")
        private String isAssignable;

        public MerchantCategory() {
        }

        public Long getId() {
            return this.getCode();
        }

        public void setId(Long id) {
            this.setCode(id);
        }

        public Long getCode() {
            return code;
        }

        public void setCode(Long code) {
            this.code = code;
        }

        public String getMcc_code() {
            return mcc_code;
        }

        public void setMcc_code(String mcc_code) {
            this.mcc_code = mcc_code;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public MerchantCategory getParentCategory() {
            return parentCategory;
        }

        public void setParentCategory(MerchantCategory parentCategory) {
            this.parentCategory = parentCategory;
        }

        public void addChild(MerchantCategory merchantCategory) {
            merchantCategory.setParentCategory(this);
        }

        public String toString() {
            return String.format("%s" /*(%s)"*/, name == null ? englishName : name/*, mcc_code*/);
        }

        public String getEnglishName() {
            return englishName;
        }

        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = prime * result + ((code == null) ? 0 : code.hashCode());
            result = prime * result + ((name == null) ? 0 : name.hashCode());
            return result;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj)
                return true;
            if (obj == null)
                return false;
            if (!(obj instanceof MerchantCategory))
                return false;
            MerchantCategory other = (MerchantCategory) obj;
            if (code == null) {
                if (other.code != null)
                    return false;
            } else if (!code.equals(other.code))
                return false;
            if (name == null) {
                if (other.name != null)
                    return false;
            } else if (!name.equals(other.name))
                return false;
            return true;
        }

        public void setEnglishName(String englishName) {
            this.englishName = englishName;
        }

/*
	public Boolean getIsVisible() {
		return isVisible;
	}

	public void setIsVisible(Boolean isVisible) {
		this.isVisible = isVisible;
	}

	public Boolean getIsAssignable() {
		return isAssignable;
	}

	public void setIsAssignable(Boolean isAssignable) {
		this.isAssignable = isAssignable;
	}
*/

        public User getCreatorUser() {
            return creatorUser;
        }

        public void setCreatorUser(User creatorUser) {
            this.creatorUser = creatorUser;
        }

//        public DateTime getCreatedDateTime() {
//            return createdDateTime;
//        }
//
//        public void setCreatedDateTime(DateTime createdDateTime) {
//            this.createdDateTime = createdDateTime;
//        }

        public String getVisible() {
            return isVisible;
        }

        public void setVisible(String visible) {
            isVisible = visible;
        }

        public String getAssignable() {
            return isAssignable;
        }

        public void setAssignable(String assignable) {
            isAssignable = assignable;
        }
}


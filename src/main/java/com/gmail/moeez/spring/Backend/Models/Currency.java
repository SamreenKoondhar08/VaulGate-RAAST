package com.gmail.moeez.spring.Backend.Models;

import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import com.gmail.moeez.spring.Backend.Models.User.User;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;

@Entity
public class Currency implements IEntity<Integer> {

	@Id
	Integer code;

	String name;
	String description;
	String pattern;

	@Column(name="DECIMAL_POSITION")
	private Integer decimalPosition; // Author: Asim Shahzad; Date: 12th Jan 2018, Desc: Changed datatype as pr SWITCH core

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "creator_user")
	@ForeignKey(name = "currency_user_fk")
	protected User creatorUser;

//	@AttributeOverrides({
//			@AttributeOverride(name = "dayDate.date", column = @Column(name = "created_date")),
//			@AttributeOverride(name = "dayTime.dayTime", column = @Column(name = "created_time"))
//	})
//	protected DateTime createdDateTime;

	public Currency() {
		this.name = "";
		this.code = 0;
		this.description = "";
		this.pattern = "0";
	}

	public Currency(Integer code) {
		this.name = Integer.toString(code);
		this.code = code;
		this.description = "";
	}

	public Currency(String name, Integer code) {
		this.name = name;
		this.code = code;
		this.description = "";
	}

	public Currency(String name, Integer code, String description) {
		this.name = name;
		this.code = code;
		this.description = description;
	}


	public Currency(String name, Integer code, String description, String pattern) {
		this.name = name;
		this.code = code;
		this.description = description;
		this.pattern = pattern;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getCode() {
		return code;
	}

	public void setCode(Integer code) {
		this.code = code;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getPattern() {
		return pattern;
	}

	public void setPattern(String pattern) {
		this.pattern = pattern;
	}

	public Integer getDecimalPosition() {
		return decimalPosition;
	}

	public void setDecimalPosition(Integer decimalPosition) {
		this.decimalPosition = decimalPosition;
	}

	@Override
	public String toString() {
		return name;
	}

	public User getCreatorUser() {
		return creatorUser;
	}

	public void setCreatorUser(User creatorUser) {
		this.creatorUser = creatorUser;
	}

//	public DateTime getCreatedDateTime() {
//		return createdDateTime;
//	}
//
//	public void setCreatedDateTime(DateTime createdDateTime) {
//		this.createdDateTime = createdDateTime;
//	}

	@Override
	public Integer getId() {
		return code;
	}

	@Override
	public void setId(Integer code) {
		this.code = code;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Currency currency = (Currency) o;
		if (code != null ? !code.equals(currency.code) : currency.code != null) return false;
		return true;
	}

	@Override
	public int hashCode() {
		int result;
		result = (code != null ? code.hashCode() : 0);
		result = 31 * result + (name != null ? name.hashCode() : 0);
		result = 31 * result + (description != null ? description.hashCode() : 0);
		result = 31 * result + (pattern != null ? pattern.hashCode() : 0);
		return result;
	}
}

package com.gmail.moeez.spring.Backend.Models.contact;


import com.gmail.moeez.spring.Backend.Models.User.User;
import com.gmail.moeez.spring.Configuration.persistence.IEntity;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;


@Entity
@Table(name = "fine_contact_country")
public class Country implements IEntity<Long> {

	@Id
//    @GeneratedValue(generator="switch-gen")
//    private Long id;
	Long code;

	@Column(name="NAME")
	String name;

	@Column(nullable = false)
	String abbreviation;


	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "creator_user")
	@ForeignKey(name = "country_user_fk")
	protected User creatorUser;

//	@AttributeOverrides({
//			@AttributeOverride(name = "dayDate.date", column = @Column(name = "created_date")),
//			@AttributeOverride(name = "dayTime.dayTime", column = @Column(name = "created_time"))
//	})
//	protected DateTime createdDateTime;

	public Country() {
	}

	public Country(String name) {
		this.name = name;
	}

	public Country(String name, Long code) {
		this.name = name;
		this.code = code;
	}

	public Long getId() {
		return getCode();
	}

	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}

	public Long getCode() {
		return code;
	}

	public void setCode(Long code) {
		this.code = code;
	}

	public String getAbbreviation() {
		return abbreviation;
	}

	public void setAbbreviation(String abbreviation) {
		this.abbreviation = abbreviation;
	}

	public void setId(Long id) {
		this.setCode(id);
	}

//	@Override
//	public String toString() {
//		return String.format("%s - %s", this.name, this.code);
//	}
	@Override
		public String toString() {
			return this.name;
		}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((abbreviation == null) ? 0 : abbreviation.hashCode());
		result = prime * result + ((code == null) ? 0 : code.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || !(o instanceof Country))
			return false;
		Country that = (Country) o;
		return code.equals(that.code) && name.equals(that.name) && abbreviation.equals(that.abbreviation);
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
}

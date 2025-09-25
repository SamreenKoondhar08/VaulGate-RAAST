package com.gmail.moeez.spring.Backend.Models.User;

//import ir.fanap.nanoswitch.calendar.DateTime;
//import ir.fanap.nanoswitch.persistence.IEntity;
//import ir.fanap.nanoswitch.ui.pages.config.entity.ConfMaskSettings;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

@Entity
@DynamicUpdate
@Table(name = "u_role")
public class Role  {	//implements IEntity<Integer>

	@Id
	@GeneratedValue(generator="U_ROLE_SEQ-gen")
	@org.hibernate.annotations.GenericGenerator(name = "U_ROLE_SEQ-gen", strategy = "org.hibernate.id.enhanced.SequenceStyleGenerator",
			parameters = {
					@org.hibernate.annotations.Parameter(name = "optimizer", value = "pooled"),
					@org.hibernate.annotations.Parameter(name = "increment_size", value = "1"),
					@org.hibernate.annotations.Parameter(name = "sequence_name", value = "U_ROLE_SEQ")
			})
	private Integer id;

	private String permissions;

	@Column(unique = true)
	private String name;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "creator_user")
//	@ForeignKey(name = "role_user_fk")
	private User creatorUser;

//	@AttributeOverrides({
//			@AttributeOverride(name = "dayDate.date", column = @Column(name = "created_date")),
//			@AttributeOverride(name = "dayTime.dayTime", column = @Column(name = "created_time"))
//	})
//	private DateTime createdDateTime = DateTime.UNKNOWN;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "MASK_SETTING_ID")
//	@ForeignKey(name = "role_maskSetting_fk")
	private ConfMaskSettings maskSetting;
	
	//Moeez Edited
	@Column(name = "STATUS")
	private String status;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Role() {
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPermissions() {
		return permissions;
	}

	public void setPermissions(String permissions) {
		this.permissions = permissions;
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

	public ConfMaskSettings getMaskSetting() {
		return maskSetting;
	}

	public void setMaskSetting(ConfMaskSettings maskSetting) {
		this.maskSetting = maskSetting;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;

		Role role = (Role) o;

		if (id != null ? !id.equals(role.id) : role.id != null) return false;
		if (name != null ? !name.equals(role.name) : role.name != null) return false;

		return true;
	}

	@Override
	public int hashCode() {
		int result = id != null ? id.hashCode() : 0;
		result = 31 * result + (permissions != null ? permissions.hashCode() : 0);
		result = 31 * result + (name != null ? name.hashCode() : 0);
		return result;
	}

	@Override
	public String toString() {
		return name;
	}

}

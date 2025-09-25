package com.gmail.moeez.spring.Backend.Models.User;

import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;


@Entity
@DynamicUpdate
@Table(name = "u_security")
public class SecurityLog extends Log {

	private String username;

	@Embedded
	@AttributeOverrides({
			@AttributeOverride(name = "action", column = @Column(name = "action"))})
	private UserAction action;

	@Column(name = "acc_name")
	private String accessName;

	@Column(name = "acc_desc", length = 4000)
	private String accessDesc;

	private boolean authorized;

	@Column(name = "req_ip")
	private String requestIp;

	public SecurityLog() {
	}

	public SecurityLog(String username, UserAction action, String requestIp, boolean authorized, String accessName, String accessDesc) {
		this.username = username;
		this.action = action;
		this.requestIp = requestIp;
		this.authorized = authorized;
		this.accessName = accessName;
		this.accessDesc = accessDesc;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public UserAction getAction() {
		return action;
	}

	public void setAction(UserAction action) {
		this.action = action;
	}

	public String getAccessName() {
		return accessName;
	}

	public void setAccessName(String accessName) {
		this.accessName = accessName;
	}

	public String getAccessDesc() {
		return accessDesc;
	}

	public void setAccessDesc(String accessDesc) {
		this.accessDesc = accessDesc;
	}

	public boolean isAuthorized() {
		return authorized;
	}

	public void setAuthorized(boolean authorized) {
		this.authorized = authorized;
	}

	public String getRequestIp() {
		return requestIp;
	}

	public void setRequestIp(String requestIp) {
		this.requestIp = requestIp;
	}
}

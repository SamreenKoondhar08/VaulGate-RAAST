package com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission;

import com.gmail.moeez.spring.Backend.Models.User.UserStatus;
import com.gmail.moeez.spring.services.EnumCaptions;

public class DisabledUserException extends Exception {
	private UserStatus userStatus;
	private EnumCaptions.UIUserStatusEnum statusEnum;

	public DisabledUserException(UserStatus userStatus) {
		this.userStatus = userStatus;
	}

	public DisabledUserException(String userStatus) {
//		this.userStatus = userStatus;
		this.statusEnum = EnumCaptions.UIUserStatusEnum.valueOfKey(userStatus);
	}

	public UserStatus getUserStatus() {
		return userStatus;
	}
}

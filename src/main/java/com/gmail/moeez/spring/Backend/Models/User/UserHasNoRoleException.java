package com.gmail.moeez.spring.Backend.Models.User;

import com.gmail.moeez.spring.services.BackEndUtility.SwitchRuntimeException;

public class UserHasNoRoleException extends SwitchRuntimeException {

	public UserHasNoRoleException() {
	}

	public UserHasNoRoleException(String message) {
		super(message);
	}

	public UserHasNoRoleException(String message, Throwable cause) {
		super(message, cause);
	}
}

package com.gmail.moeez.spring.Backend.Models.User;


import com.gmail.moeez.spring.services.BackEndUtility.SwitchRuntimeException;

public class UserNotFoundException extends SwitchRuntimeException {

	public UserNotFoundException() {
	}

	public UserNotFoundException(String message) {
		super(message);
	}

	public UserNotFoundException(String message, Throwable cause) {
		super(message, cause);
	}

}

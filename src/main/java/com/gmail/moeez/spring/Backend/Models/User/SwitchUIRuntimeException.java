package com.gmail.moeez.spring.Backend.Models.User;

public class SwitchUIRuntimeException extends RuntimeException{
	public SwitchUIRuntimeException() {
	}

	public SwitchUIRuntimeException(String message) {
		super(message);
	}

	public SwitchUIRuntimeException(String message, Throwable cause) {
		super(message, cause);
	}

	public SwitchUIRuntimeException(Throwable cause) {
		super(cause);
	}
}

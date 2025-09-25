package com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission;

import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.LOCAL_VARIABLE, ElementType.FIELD})
@Documented
@Inherited
public @interface Authorize {
	public abstract Access view();
}
package com.gmail.moeez.spring.Configuration.persistence;

import java.io.Serializable;

public interface IEnum extends Serializable {

	boolean equals(Object o);

	int hashCode();
}

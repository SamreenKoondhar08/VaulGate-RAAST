package com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class MyBitSet implements Serializable, Iterable<Integer> {
	private Set<Integer> bits = new HashSet<Integer>();

	public MyBitSet() {
	}

	public MyBitSet(String bits) {
		this(AccessService.getPermissionsBytes(bits));
	}

	public MyBitSet(byte[] bits) {
		this.bits.addAll(AccessService.decode(bits));
	}

	public MyBitSet(Set<Integer> bits) {
		this.bits.addAll(bits);
	}

	public Set<Integer> getBits() {
		return bits;
	}

	public void set(int bitNo) {
		bits.add(bitNo);
	}

	public void set(String encodedBits) {
		byte[] b = AccessService.getPermissionsBytes(encodedBits);
		bits.addAll(AccessService.decode(b));
	}

	public boolean isSet(int bitNo) {
		return bits.contains(bitNo);
	}

	public void unset(int bitNo) {
		bits.remove(bitNo);
	}

	public void clear() {
		bits.clear();
	}

	public Iterator<Integer> iterator() {
		return bits.iterator();
	}
}

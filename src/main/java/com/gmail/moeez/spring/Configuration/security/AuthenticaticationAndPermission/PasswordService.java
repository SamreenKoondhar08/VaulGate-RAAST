package com.gmail.moeez.spring.Configuration.security.AuthenticaticationAndPermission;

//import sun.misc.BASE64Encoder;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;


public class PasswordService {

	private static final int SALT_LENGTH = 8;
	private static final String ALLOWED_SALT_CHARS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";

	/**
	 * Generates a random String that can be used as a password salt.
	 *
	 * @return a random String of length 8 using only alphanumeric characters.
	 */
	public static String generateSalt() {
		final SecureRandom random = new SecureRandom();
		final StringBuilder salt = new StringBuilder();
		for (int i = 0; i < SALT_LENGTH; i++) {
			salt.append(ALLOWED_SALT_CHARS.charAt(random.nextInt(ALLOWED_SALT_CHARS.length())));
		}
		return salt.toString();
	}

	/**
	 * Encrypts the given plaintext password, using the given salt. The encrypted form is
	 * a message digest generated with the SHA-1 algorithm, and rendered in String format using Base-64
	 * encoding.
	 *
	 * @param plaintext password to encrypt
	 * @param salt	  salt to add to password to ensure encryption is secure
	 * @return encrypted password * @throws NullPointerException if either plaintext or salt are null
	 */
	public static String encrypt(final String plaintext, final String salt) {
		if (plaintext == null) {
			throw new NullPointerException();
		}
		if (salt == null) {
			throw new NullPointerException();
		}

		try {
			final MessageDigest md = MessageDigest.getInstance("SHA-256"); // For Nayapay db
//			final MessageDigest md = MessageDigest.getInstance("SHA"); // For Demo
			md.update((plaintext + salt).getBytes("UTF-8"));
//			return new BASE64Encoder().encode(md.digest());
			Base64.Encoder encoder = Base64.getEncoder();
			return encoder.encodeToString(md.digest());

		} catch (NoSuchAlgorithmException e) {
			throw new EncryptionException(e);
		} catch (UnsupportedEncodingException e) {
			throw new EncryptionException(e);
		}
	}

	public static String encrypt(final String plaintext) {
		if (plaintext == null) {
			throw new NullPointerException();
		}

		try {
			final MessageDigest md = MessageDigest.getInstance("SHA-1");
			md.update((plaintext).getBytes("UTF-8"));
			return convertToHex(md.digest());
		} catch (NoSuchAlgorithmException e) {
			throw new EncryptionException(e);
		}
		catch (UnsupportedEncodingException e) {
			throw new EncryptionException(e);
		}
	}

	private static String convertToHex(byte[] data) {
		StringBuffer buf = new StringBuffer();
		for (int i = 0; i < data.length; i++) {
			int halfbyte = (data[i] >>> 4) & 0x0F;
			int two_halfs = 0;
			do {
				if ((0 <= halfbyte) && (halfbyte <= 9))
					buf.append((char) ('0' + halfbyte));
				else
					buf.append((char) ('A' + (halfbyte - 10)));
				halfbyte = data[i] & 0x0F;
			} while (two_halfs++ < 1);
		}
		return buf.toString();
	}


}

package org.jwt;

import java.security.SecureRandom;
import java.util.Base64;

public class JwtSecreteGenerator {
	public static void main(String[] args) {
		byte[] keys = new byte[64];
		new SecureRandom().nextBytes(keys);
		System.out.println(Base64.getEncoder().encodeToString(keys));
	}
}

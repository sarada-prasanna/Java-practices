package com.org;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class EncryptionKey {
	public static void main(String[] args) throws Exception{
		KeyGenerator keyGen = KeyGenerator.getInstance("AES");
		SecretKey key = keyGen.generateKey();
		Cipher cipher = Cipher.getInstance("AES");
		
		cipher.init(Cipher.ENCRYPT_MODE, key);
		byte[] encrypted = cipher.doFinal("sarada prasanna behera".getBytes());
		System.out.println("Encrypted : "+new String(encrypted));
		
		cipher.init(Cipher.DECRYPT_MODE, key);
		byte[] decrypted = cipher.doFinal(encrypted);
		System.out.println("Decrypted : "+new String(decrypted));
		
	}
}

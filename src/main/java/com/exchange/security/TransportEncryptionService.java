package com.exchange.security;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import java.util.Base64;

import javax.annotation.PostConstruct;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.stereotype.Service;

@Service
public class TransportEncryptionService {

	private static final String AES_TRANSFORMATION = "AES/GCM/NoPadding";
	private static final String RSA_TRANSFORMATION = "RSA/ECB/OAEPPadding";
	private static final int GCM_TAG_LENGTH = 128;
	private static final int GCM_IV_LENGTH = 12;

	private final SecureRandom secureRandom = new SecureRandom();
	private KeyPair loginKeyPair;

	@PostConstruct
	public void init() {
		try {
			KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
			keyPairGenerator.initialize(2048);
			loginKeyPair = keyPairGenerator.generateKeyPair();
		} catch (GeneralSecurityException ex) {
			throw new IllegalStateException("Unable to initialize transport encryption keys", ex);
		}
	}

	public String getLoginPublicKey() {
		return Base64.getEncoder().encodeToString(loginKeyPair.getPublic().getEncoded());
	}

	private static final OAEPParameterSpec OAEP_SHA256 = new OAEPParameterSpec(
			"SHA-256", "MGF1", new MGF1ParameterSpec("SHA-256"), PSource.PSpecified.DEFAULT);

	public String decryptLoginPayload(String encryptedPayload) {
		try {
			Cipher cipher = Cipher.getInstance(RSA_TRANSFORMATION);
			cipher.init(Cipher.DECRYPT_MODE, loginKeyPair.getPrivate(), OAEP_SHA256);
			byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(encryptedPayload));
			return new String(decrypted, StandardCharsets.UTF_8);
		} catch (GeneralSecurityException ex) {
			throw new IllegalArgumentException("Unable to decrypt login payload", ex);
		}
	}

	public String encryptForToken(String token, String plainText) {
		try {
			byte[] iv = new byte[GCM_IV_LENGTH];
			secureRandom.nextBytes(iv);

			Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
			cipher.init(Cipher.ENCRYPT_MODE, deriveTokenKey(token), new GCMParameterSpec(GCM_TAG_LENGTH, iv));
			byte[] encrypted = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

			return Base64.getEncoder().encodeToString(iv) + "." + Base64.getEncoder().encodeToString(encrypted);
		} catch (GeneralSecurityException ex) {
			throw new IllegalArgumentException("Unable to encrypt payload", ex);
		}
	}

	public String decryptForToken(String token, String encryptedPayload) {
		try {
			String[] parts = encryptedPayload.split("\\.", 2);
			if (parts.length != 2) {
				throw new IllegalArgumentException("Invalid encrypted payload format");
			}

			byte[] iv = Base64.getDecoder().decode(parts[0]);
			byte[] cipherBytes = Base64.getDecoder().decode(parts[1]);

			Cipher cipher = Cipher.getInstance(AES_TRANSFORMATION);
			cipher.init(Cipher.DECRYPT_MODE, deriveTokenKey(token), new GCMParameterSpec(GCM_TAG_LENGTH, iv));
			byte[] decrypted = cipher.doFinal(cipherBytes);
			return new String(decrypted, StandardCharsets.UTF_8);
		} catch (GeneralSecurityException ex) {
			throw new IllegalArgumentException("Unable to decrypt payload", ex);
		}
	}

	private SecretKeySpec deriveTokenKey(String token) {
		if (token == null || token.isBlank()) {
			throw new IllegalArgumentException("Missing token for transport encryption");
		}
		try {
			byte[] digest = MessageDigest.getInstance("SHA-256").digest(token.getBytes(StandardCharsets.UTF_8));
			byte[] key = new byte[16];
			System.arraycopy(digest, 0, key, 0, key.length);
			return new SecretKeySpec(key, "AES");
		} catch (NoSuchAlgorithmException ex) {
			throw new IllegalStateException("SHA-256 not available", ex);
		}
	}
}

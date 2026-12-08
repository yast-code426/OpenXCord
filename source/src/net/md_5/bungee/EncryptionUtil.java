/*
 * Decompiled with CFR 0.152.
 */
package net.md_5.bungee;

import com.google.common.io.ByteStreams;
import com.google.common.primitives.Longs;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Base64;
import java.util.Random;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import net.md_5.bungee.jni.NativeCode;
import net.md_5.bungee.jni.cipher.BungeeCipher;
import net.md_5.bungee.jni.cipher.JavaCipher;
import net.md_5.bungee.jni.cipher.NativeCipher;
import net.md_5.bungee.protocol.PlayerPublicKey;
import net.md_5.bungee.protocol.packet.EncryptionRequest;
import net.md_5.bungee.protocol.packet.EncryptionResponse;

public class EncryptionUtil {
    private static final Random random = new Random();
    private static final Base64.Encoder MIME_ENCODER = Base64.getMimeEncoder(76, "\n".getBytes(StandardCharsets.UTF_8));
    public static final KeyPair keys;
    private static final SecretKey secret;
    public static final NativeCode<BungeeCipher> nativeFactory;
    private static final PublicKey MOJANG_KEY;

    public static EncryptionRequest encryptRequest() {
        String string = Long.toString(random.nextLong(), 16);
        byte[] byArray = keys.getPublic().getEncoded();
        byte[] byArray2 = new byte[4];
        random.nextBytes(byArray2);
        return new EncryptionRequest(string, byArray, byArray2, true);
    }

    public static boolean check(PlayerPublicKey playerPublicKey, UUID uUID) throws GeneralSecurityException {
        byte[] byArray;
        Signature signature = Signature.getInstance("SHA1withRSA");
        signature.initVerify(MOJANG_KEY);
        if (uUID != null) {
            byte[] byArray2 = EncryptionUtil.getPubkey(playerPublicKey.getKey()).getEncoded();
            byArray = new byte[24 + byArray2.length];
            ByteBuffer.wrap(byArray).order(ByteOrder.BIG_ENDIAN).putLong(uUID.getMostSignificantBits()).putLong(uUID.getLeastSignificantBits()).putLong(playerPublicKey.getExpiry()).put(byArray2);
        } else {
            byArray = (playerPublicKey.getExpiry() + "-----BEGIN RSA PUBLIC KEY-----\n" + MIME_ENCODER.encodeToString(EncryptionUtil.getPubkey(playerPublicKey.getKey()).getEncoded()) + "\n-----END RSA PUBLIC KEY-----\n").getBytes(StandardCharsets.US_ASCII);
        }
        signature.update(byArray);
        return signature.verify(playerPublicKey.getSignature());
    }

    public static boolean check(PlayerPublicKey playerPublicKey, EncryptionResponse encryptionResponse, EncryptionRequest encryptionRequest) throws GeneralSecurityException {
        if (playerPublicKey != null) {
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initVerify(EncryptionUtil.getPubkey(playerPublicKey.getKey()));
            signature.update(encryptionRequest.getVerifyToken());
            signature.update(Longs.toByteArray(encryptionResponse.getEncryptionData().getSalt()));
            return signature.verify(encryptionResponse.getEncryptionData().getSignature());
        }
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(2, keys.getPrivate());
        byte[] byArray = cipher.doFinal(encryptionResponse.getVerifyToken());
        return Arrays.equals(encryptionRequest.getVerifyToken(), byArray);
    }

    public static SecretKey getSecret(EncryptionResponse encryptionResponse, EncryptionRequest encryptionRequest) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(2, keys.getPrivate());
        return new SecretKeySpec(cipher.doFinal(encryptionResponse.getSharedSecret()), "AES");
    }

    public static BungeeCipher getCipher(boolean bl, SecretKey secretKey) throws GeneralSecurityException {
        BungeeCipher bungeeCipher = nativeFactory.newInstance();
        bungeeCipher.init(bl, secretKey);
        return bungeeCipher;
    }

    public static PublicKey getPubkey(EncryptionRequest encryptionRequest) throws GeneralSecurityException {
        return EncryptionUtil.getPubkey(encryptionRequest.getPublicKey());
    }

    private static PublicKey getPubkey(byte[] byArray) throws GeneralSecurityException {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(byArray));
    }

    public static byte[] encrypt(Key key, byte[] byArray) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(1, key);
        return cipher.doFinal(byArray);
    }

    public static SecretKey getSecret() {
        return secret;
    }

    static {
        secret = new SecretKeySpec(new byte[16], "AES");
        nativeFactory = new NativeCode<BungeeCipher>("native-cipher", JavaCipher::new, NativeCipher::new);
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(1024);
            keys = keyPairGenerator.generateKeyPair();
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            throw new ExceptionInInitializerError(noSuchAlgorithmException);
        }
        try {
            MOJANG_KEY = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(ByteStreams.toByteArray(EncryptionUtil.class.getResourceAsStream("/yggdrasil_session_pubkey.der"))));
        }
        catch (IOException | NoSuchAlgorithmException | InvalidKeySpecException exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }
}


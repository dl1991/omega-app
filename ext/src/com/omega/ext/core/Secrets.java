package com.omega.ext.core;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProperties;
import android.util.Base64;

import java.nio.charset.StandardCharsets;
import java.security.KeyStore;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/**
 * 密钥/令牌/密码只存本机：Android Keystore 里的 AES-256-GCM 密钥加密后写进私有 prefs。
 * 明文不落盘、不进日志。
 */
public final class Secrets {
    private static final String ALIAS = "omega_ext_secrets_v1";
    private static final String PREFS = "omega_ext_secrets";

    private Secrets() {}

    private static SecretKey key() throws Exception {
        KeyStore ks = KeyStore.getInstance("AndroidKeyStore");
        ks.load(null);
        if (ks.containsAlias(ALIAS)) {
            return ((KeyStore.SecretKeyEntry) ks.getEntry(ALIAS, null)).getSecretKey();
        }
        KeyGenerator kg = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore");
        kg.init(new KeyGenParameterSpec.Builder(ALIAS, KeyProperties.PURPOSE_ENCRYPT | KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256)
                .build());
        return kg.generateKey();
    }

    public static boolean put(Context c, String name, String plain) {
        try {
            if (plain == null || plain.isEmpty()) {
                c.getSharedPreferences(PREFS, 0).edit().remove(name).apply();
                return true;
            }
            Cipher ci = Cipher.getInstance("AES/GCM/NoPadding");
            ci.init(Cipher.ENCRYPT_MODE, key());
            byte[] iv = ci.getIV();
            byte[] ct = ci.doFinal(plain.getBytes(StandardCharsets.UTF_8));
            String v = Base64.encodeToString(iv, Base64.NO_WRAP) + ":" + Base64.encodeToString(ct, Base64.NO_WRAP);
            c.getSharedPreferences(PREFS, 0).edit().putString(name, v).apply();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static String get(Context c, String name) {
        try {
            String v = c.getSharedPreferences(PREFS, 0).getString(name, null);
            if (v == null) return null;
            String[] p = v.split(":", 2);
            Cipher ci = Cipher.getInstance("AES/GCM/NoPadding");
            ci.init(Cipher.DECRYPT_MODE, key(), new GCMParameterSpec(128, Base64.decode(p[0], Base64.NO_WRAP)));
            return new String(ci.doFinal(Base64.decode(p[1], Base64.NO_WRAP)), StandardCharsets.UTF_8);
        } catch (Exception e) {
            return null;
        }
    }

    public static boolean has(Context c, String name) {
        return c.getSharedPreferences(PREFS, 0).contains(name);
    }

    public static String mask(String s) {
        if (s == null || s.isEmpty()) return "未填";
        return "••••••" + (s.length() > 4 ? s.substring(s.length() - 2) : "");
    }
}

package com.baoming.framework.utils;

import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

public class DES {
    private static final String PASSWORD_CRYPT_KEY = "__jD#$aog_a#$%afab1232^9adf)|abc_";
    private static final String DES = "DES";

    public DES() {
    }

    private static byte[] encrypt(byte[] src, byte[] key) throws Exception {
        SecureRandom sr = new SecureRandom();
        DESKeySpec dks = new DESKeySpec(key);
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
        SecretKey securekey = keyFactory.generateSecret(dks);
        Cipher cipher = Cipher.getInstance("DES");
        cipher.init(1, securekey, sr);
        return cipher.doFinal(src);
    }

    private static byte[] decrypt(byte[] src, byte[] key) throws Exception {
        SecureRandom sr = new SecureRandom();
        DESKeySpec dks = new DESKeySpec(key);
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
        SecretKey securekey = keyFactory.generateSecret(dks);
        Cipher cipher = Cipher.getInstance("DES");
        cipher.init(2, securekey, sr);
        return cipher.doFinal(src);
    }

    public static final String decrypt(String data) {
        return decrypt(data, "__jD#$aog_a#$%afab1232^9adf)|abc_");
    }

    public static final String decrypt(String data, String cryptKey) {
        if(!StringUtils.isNullOrEmpty(data) && !StringUtils.isNullOrEmpty(cryptKey)) {
            try {
                return new String(decrypt(hex2byte(data.getBytes()), cryptKey.getBytes()));
            } catch (Exception var3) {
                return null;
            }
        } else {
            return null;
        }
    }

    public static final String encrypt(String data) {
        return encrypt(data, "__jD#$aog_a#$%afab1232^9adf)|abc_");
    }

    public static final String encrypt(String data, String cryptKey) {
        if(!StringUtils.isNullOrEmpty(data) && !StringUtils.isNullOrEmpty(cryptKey)) {
            try {
                return byte2hex(encrypt(data.getBytes(), cryptKey.getBytes()));
            } catch (Exception var3) {
                System.out.println(var3.getMessage());
                return null;
            }
        } else {
            return null;
        }
    }

    private static String byte2hex(byte[] b) {
        String hs = "";
        String stmp = "";

        for(int n = 0; n < b.length; ++n) {
            stmp = Integer.toHexString(b[n] & 255);
            if(stmp.length() == 1) {
                hs = hs + "0" + stmp;
            } else {
                hs = hs + stmp;
            }
        }

        return hs.toUpperCase();
    }

    private static byte[] hex2byte(byte[] b) {
        if(b.length % 2 != 0) {
            throw new IllegalArgumentException("长度不是偶数");
        } else {
            byte[] b2 = new byte[b.length / 2];

            for(int n = 0; n < b.length; n += 2) {
                String item = new String(b, n, 2);
                b2[n / 2] = (byte)Integer.parseInt(item, 16);
            }

            return b2;
        }
    }

    public static void main(String[] args) {
        System.out.println(encrypt("https:\\/\\/qr.alipay.com\\/bax03254qq9yf6xti5i70085"));

        System.out.println(decrypt("904F178B082DACF6", "a$d()123"));
    }
}

package com.mojang.authlib.yggdrasil;

// Декомпилировано с демаппингом из: com/mojang/authlib/yggdrasil/YggdrasilServicesKeyInfo.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class YggdrasilServicesKeyInfo implements com.mojang.authlib.yggdrasil.ServicesKeyInfo {

    // ========== ПОЛЯ ==========
    private static final int KEY_SIZE_BITS = 4096;
    private static final java.lang.String KEY_ALGORITHM = "RSA";
    private static final java.lang.String SIGNATURE_ALGORITHM = "SHA1withRSA";
    private final java.security.PublicKey publicKey;
    private static final int KEY_SIZE_BYTES = 550;
    private static final java.lang.String KEY_PATH = "/yggdrasil_session_pubkey.der";

    // ========== МЕТОДЫ ==========

    private YggdrasilServicesKeyInfo(java.security.PublicKey arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "RSA", "Expected RSA key, got "
        // Вызовы методов: java.lang.Object.<init>, java.security.PublicKey.getAlgorithm, java.lang.String.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilServicesKeyInfo.publicKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.mojang.authlib.yggdrasil.ServicesKeyInfo parse(byte[] arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "RSA", "Invalid yggdrasil public key!"
        // Вызовы методов: java.security.spec.X509EncodedKeySpec.<init>, java.security.KeyFactory.getInstance, java.security.KeyFactory.generatePublic, com.mojang.authlib.yggdrasil.YggdrasilServicesKeyInfo.<init>, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.authlib.yggdrasil.ServicesKeyInfo createFromResources() {
        // Байткод инструкций: 104
        // Строковые константы: "/yggdrasil_session_pubkey.der", "key not found: /yggdrasil_sess...", "Missing/invalid yggdrasil publ..."
        // Вызовы методов: java.lang.Class.getResource, java.lang.RuntimeException.<init>, java.net.URL.openStream, java.io.InputStream.read, java.io.InputStream.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.mojang.authlib.yggdrasil.ServicesKeySet get(java.net.URL arg0, com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService arg1) {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.authlib.yggdrasil.ServicesKeySet.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.Signature signature() {
        // Байткод инструкций: 19
        // Строковые константы: "SHA1withRSA", "Failed to create signature"
        // Вызовы методов: java.security.Signature.getInstance, java.security.Signature.initVerify, java.lang.AssertionError.<init>
        // Доступ к полям: com.mojang.authlib.yggdrasil.YggdrasilServicesKeyInfo.publicKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int keyBitCount() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean validateProperty(com.mojang.authlib.properties.Property arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

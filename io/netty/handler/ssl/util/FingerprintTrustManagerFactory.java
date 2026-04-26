package io.netty.handler.ssl.util;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/util/FingerprintTrustManagerFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class FingerprintTrustManagerFactory extends io.netty.handler.ssl.util.SimpleTrustManagerFactory {

    // ========== ПОЛЯ ==========
    private static final java.util.regex.Pattern FINGERPRINT_PATTERN;
    private static final java.util.regex.Pattern FINGERPRINT_STRIP_PATTERN;
    private static final int SHA1_BYTE_LEN = 20;
    private static final int SHA1_HEX_LEN = 40;
    private static final io.netty.util.concurrent.FastThreadLocal tlmd;
    private final javax.net.ssl.TrustManager field198;
    private final byte[][] fingerprints;

    // ========== МЕТОДЫ ==========

    public FingerprintTrustManagerFactory(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.util.FingerprintTrustManagerFactory.toFingerprintArray, io.netty.handler.ssl.util.FingerprintTrustManagerFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FingerprintTrustManagerFactory(java.lang.String[] arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Arrays.asList, io.netty.handler.ssl.util.FingerprintTrustManagerFactory.toFingerprintArray, io.netty.handler.ssl.util.FingerprintTrustManagerFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FingerprintTrustManagerFactory(byte[][] arg0) {
        // Байткод инструкций: 79
        // Строковые константы: "fingerprints", "malformed fingerprint: ", " (expected: SHA1)"
        // Вызовы методов: io.netty.handler.ssl.util.SimpleTrustManagerFactory.<init>, io.netty.handler.ssl.util.FingerprintTrustManagerFactory$2.<init>, java.lang.NullPointerException.<init>, java.util.ArrayList.<init>, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.ssl.util.FingerprintTrustManagerFactory.tm, io.netty.handler.ssl.util.FingerprintTrustManagerFactory.fingerprints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static byte[][] toFingerprintArray(java.lang.Iterable arg0) {
        // Байткод инструкций: 84
        // Строковые константы: "fingerprints", "malformed fingerprint: ", "" и еще 2
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.ArrayList.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: io.netty.handler.ssl.util.FingerprintTrustManagerFactory.FINGERPRINT_PATTERN, io.netty.handler.ssl.util.FingerprintTrustManagerFactory.FINGERPRINT_STRIP_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void engineInit(java.security.KeyStore arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void engineInit(javax.net.ssl.ManagerFactoryParameters arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected javax.net.ssl.TrustManager[] engineGetTrustManagers() {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.ssl.util.FingerprintTrustManagerFactory.tm
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[][] access$000(io.netty.handler.ssl.util.FingerprintTrustManagerFactory arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.util.FingerprintTrustManagerFactory.fingerprints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.concurrent.FastThreadLocal access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.util.FingerprintTrustManagerFactory.tlmd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

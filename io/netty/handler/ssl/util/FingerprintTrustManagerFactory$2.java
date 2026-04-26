package io.netty.handler.ssl.util;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/util/FingerprintTrustManagerFactory$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class FingerprintTrustManagerFactory$2 implements javax.net.ssl.X509TrustManager {

    // ========== ПОЛЯ ==========
    final io.netty.handler.ssl.util.FingerprintTrustManagerFactory this$0;

    // ========== МЕТОДЫ ==========

    FingerprintTrustManagerFactory$2(io.netty.handler.ssl.util.FingerprintTrustManagerFactory arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.util.FingerprintTrustManagerFactory$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkClientTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1) throws java.security.cert.CertificateException {
        // Байткод инструкций: 5
        // Строковые константы: "client"
        // Вызовы методов: io.netty.handler.ssl.util.FingerprintTrustManagerFactory$2.checkTrusted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkServerTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1) throws java.security.cert.CertificateException {
        // Байткод инструкций: 5
        // Строковые константы: "server"
        // Вызовы методов: io.netty.handler.ssl.util.FingerprintTrustManagerFactory$2.checkTrusted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkTrusted(java.lang.String arg0, java.security.cert.X509Certificate[] arg1) throws java.security.cert.CertificateException {
        // Байткод инструкций: 57
        // Строковые константы: " certificate with unknown fing..."
        // Вызовы методов: io.netty.handler.ssl.util.FingerprintTrustManagerFactory$2.fingerprint, io.netty.handler.ssl.util.FingerprintTrustManagerFactory.access$000, java.util.Arrays.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.ssl.util.FingerprintTrustManagerFactory$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte[] fingerprint(java.security.cert.X509Certificate arg0) throws java.security.cert.CertificateEncodingException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.util.FingerprintTrustManagerFactory.access$100, io.netty.util.concurrent.FastThreadLocal.get, java.security.MessageDigest.reset, java.security.cert.X509Certificate.getEncoded, java.security.MessageDigest.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.cert.X509Certificate[] getAcceptedIssuers() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_X509_CERTIFICATES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

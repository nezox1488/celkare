package io.netty.handler.ssl.util;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/util/X509TrustManagerWrapper.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class X509TrustManagerWrapper extends javax.net.ssl.X509ExtendedTrustManager {

    // ========== ПОЛЯ ==========
    private final javax.net.ssl.X509TrustManager delegate;

    // ========== МЕТОДЫ ==========

    X509TrustManagerWrapper(javax.net.ssl.X509TrustManager arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "delegate"
        // Вызовы методов: javax.net.ssl.X509ExtendedTrustManager.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.util.X509TrustManagerWrapper.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkClientTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1) throws java.security.cert.CertificateException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.X509TrustManager.checkClientTrusted
        // Доступ к полям: io.netty.handler.ssl.util.X509TrustManagerWrapper.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkClientTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1, java.net.Socket arg2) throws java.security.cert.CertificateException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.X509TrustManager.checkClientTrusted
        // Доступ к полям: io.netty.handler.ssl.util.X509TrustManagerWrapper.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkClientTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1, javax.net.ssl.SSLEngine arg2) throws java.security.cert.CertificateException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.X509TrustManager.checkClientTrusted
        // Доступ к полям: io.netty.handler.ssl.util.X509TrustManagerWrapper.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkServerTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1) throws java.security.cert.CertificateException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.X509TrustManager.checkServerTrusted
        // Доступ к полям: io.netty.handler.ssl.util.X509TrustManagerWrapper.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkServerTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1, java.net.Socket arg2) throws java.security.cert.CertificateException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.X509TrustManager.checkServerTrusted
        // Доступ к полям: io.netty.handler.ssl.util.X509TrustManagerWrapper.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkServerTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1, javax.net.ssl.SSLEngine arg2) throws java.security.cert.CertificateException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.X509TrustManager.checkServerTrusted
        // Доступ к полям: io.netty.handler.ssl.util.X509TrustManagerWrapper.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.security.cert.X509Certificate[] getAcceptedIssuers() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.X509TrustManager.getAcceptedIssuers
        // Доступ к полям: io.netty.handler.ssl.util.X509TrustManagerWrapper.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

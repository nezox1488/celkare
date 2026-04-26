package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ReferenceCountedOpenSslClientContext$ExtendedTrustManagerVerifyCallback.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ReferenceCountedOpenSslClientContext$ExtendedTrustManagerVerifyCallback extends io.netty.handler.ssl.ReferenceCountedOpenSslContext$AbstractCertificateVerifier {

    // ========== ПОЛЯ ==========
    private final javax.net.ssl.X509ExtendedTrustManager manager;

    // ========== МЕТОДЫ ==========

    ReferenceCountedOpenSslClientContext$ExtendedTrustManagerVerifyCallback(io.netty.handler.ssl.OpenSslEngineMap arg0, javax.net.ssl.X509ExtendedTrustManager arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext$AbstractCertificateVerifier.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslClientContext$ExtendedTrustManagerVerifyCallback.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void verify(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0, java.security.cert.X509Certificate[] arg1, java.lang.String arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: javax.net.ssl.X509ExtendedTrustManager.checkServerTrusted
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslClientContext$ExtendedTrustManagerVerifyCallback.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

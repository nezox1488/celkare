package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ReferenceCountedOpenSslServerContext$TrustManagerVerifyCallback.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ReferenceCountedOpenSslServerContext$TrustManagerVerifyCallback extends io.netty.handler.ssl.ReferenceCountedOpenSslContext$AbstractCertificateVerifier {

    // ========== ПОЛЯ ==========
    private final javax.net.ssl.X509TrustManager manager;

    // ========== МЕТОДЫ ==========

    ReferenceCountedOpenSslServerContext$TrustManagerVerifyCallback(io.netty.handler.ssl.OpenSslEngineMap arg0, javax.net.ssl.X509TrustManager arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext$AbstractCertificateVerifier.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext$TrustManagerVerifyCallback.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void verify(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0, java.security.cert.X509Certificate[] arg1, java.lang.String arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.X509TrustManager.checkClientTrusted
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext$TrustManagerVerifyCallback.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

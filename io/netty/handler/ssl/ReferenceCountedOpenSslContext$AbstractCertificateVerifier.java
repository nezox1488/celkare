package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ReferenceCountedOpenSslContext$AbstractCertificateVerifier.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class ReferenceCountedOpenSslContext$AbstractCertificateVerifier extends io.netty.internal.tcnative.CertificateVerifier {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.OpenSslEngineMap engineMap;

    // ========== МЕТОДЫ ==========

    ReferenceCountedOpenSslContext$AbstractCertificateVerifier(io.netty.handler.ssl.OpenSslEngineMap arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.internal.tcnative.CertificateVerifier.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext$AbstractCertificateVerifier.engineMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int verify(long arg0, byte[][] arg1, java.lang.String arg2) {
        // Байткод инструкций: 104
        // Строковые константы: "verification of certificate fa...", "General OpenSslEngine problem"
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext.certificates, io.netty.handler.ssl.OpenSslEngineMap.get, io.netty.handler.ssl.ReferenceCountedOpenSslContext$AbstractCertificateVerifier.verify, io.netty.handler.ssl.ReferenceCountedOpenSslContext.access$300, io.netty.util.internal.logging.InternalLogger.debug и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslContext$AbstractCertificateVerifier.engineMap, io.netty.internal.tcnative.CertificateVerifier.X509_V_OK, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeException, io.netty.internal.tcnative.CertificateVerifier.X509_V_ERR_CERT_HAS_EXPIRED, io.netty.internal.tcnative.CertificateVerifier.X509_V_ERR_CERT_NOT_YET_VALID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    abstract void verify(io.netty.handler.ssl.ReferenceCountedOpenSslEngine arg0, java.security.cert.X509Certificate[] arg1, java.lang.String arg2) throws java.lang.Exception;

}

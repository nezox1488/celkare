package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ReferenceCountedOpenSslClientContext$OpenSslCertificateRequestedCallback.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class ReferenceCountedOpenSslClientContext$OpenSslCertificateRequestedCallback implements io.netty.internal.tcnative.CertificateRequestedCallback {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.OpenSslEngineMap engineMap;
    private final io.netty.handler.ssl.OpenSslKeyMaterialManager keyManagerHolder;

    // ========== МЕТОДЫ ==========

    ReferenceCountedOpenSslClientContext$OpenSslCertificateRequestedCallback(io.netty.handler.ssl.OpenSslEngineMap arg0, io.netty.handler.ssl.OpenSslKeyMaterialManager arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslClientContext$OpenSslCertificateRequestedCallback.engineMap, io.netty.handler.ssl.ReferenceCountedOpenSslClientContext$OpenSslCertificateRequestedCallback.keyManagerHolder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.internal.tcnative.CertificateRequestedCallback$KeyMaterial requested(long arg0, byte[] arg1, byte[][] arg2) {
        // Байткод инструкций: 73
        // Строковые константы: "request of key failed", "General OpenSslEngine problem"
        // Вызовы методов: io.netty.handler.ssl.OpenSslEngineMap.get, io.netty.handler.ssl.ReferenceCountedOpenSslClientContext$OpenSslCertificateRequestedCallback.supportedClientKeyTypes, java.util.Set.size, java.util.Set.toArray, javax.security.auth.x500.X500Principal.<init> и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslClientContext$OpenSslCertificateRequestedCallback.engineMap, io.netty.handler.ssl.ReferenceCountedOpenSslClientContext$OpenSslCertificateRequestedCallback.keyManagerHolder, io.netty.handler.ssl.ReferenceCountedOpenSslEngine.handshakeException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Set supportedClientKeyTypes(byte[] arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.HashSet.<init>, io.netty.handler.ssl.ReferenceCountedOpenSslClientContext$OpenSslCertificateRequestedCallback.clientKeyType, java.util.Set.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String clientKeyType(byte arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "RSA", "DH_RSA", "EC" и еще 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

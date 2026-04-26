package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ReferenceCountedOpenSslClientContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ReferenceCountedOpenSslClientContext extends io.netty.handler.ssl.ReferenceCountedOpenSslContext {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final io.netty.handler.ssl.OpenSslSessionContext sessionContext;

    // ========== МЕТОДЫ ==========

    ReferenceCountedOpenSslClientContext(java.security.cert.X509Certificate[] arg0, javax.net.ssl.TrustManagerFactory arg1, java.security.cert.X509Certificate[] arg2, java.security.PrivateKey arg3, java.lang.String arg4, javax.net.ssl.KeyManagerFactory arg5, java.lang.Iterable arg6, io.netty.handler.ssl.CipherSuiteFilter arg7, io.netty.handler.ssl.ApplicationProtocolConfig arg8, java.lang.String[] arg9, long arg10, long arg11, boolean arg12) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 53
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext.<init>, io.netty.handler.ssl.ReferenceCountedOpenSslClientContext.newSessionContext, io.netty.handler.ssl.ReferenceCountedOpenSslClientContext.release и другие...
        // Доступ к полям: io.netty.handler.ssl.ClientAuth.NONE, io.netty.handler.ssl.ReferenceCountedOpenSslClientContext.ctx, io.netty.handler.ssl.ReferenceCountedOpenSslClientContext.engineMap, io.netty.handler.ssl.ReferenceCountedOpenSslClientContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.handler.ssl.OpenSslKeyMaterialManager keyMaterialManager() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.OpenSslSessionContext sessionContext() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslClientContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.ssl.OpenSslSessionContext newSessionContext(io.netty.handler.ssl.ReferenceCountedOpenSslContext arg0, long arg1, io.netty.handler.ssl.OpenSslEngineMap arg2, java.security.cert.X509Certificate[] arg3, javax.net.ssl.TrustManagerFactory arg4, java.security.cert.X509Certificate[] arg5, java.security.PrivateKey arg6, java.lang.String arg7, javax.net.ssl.KeyManagerFactory arg8) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 151
        // Строковые константы: "Either both keyCertChain and k...", "KeyManagerFactory not supporte...", "failed to set certificate and ..." и еще 1
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.handler.ssl.OpenSsl.useKeyManagerFactory, io.netty.handler.ssl.ReferenceCountedOpenSslClientContext.setKeyMaterial, io.netty.handler.ssl.ReferenceCountedOpenSslClientContext.buildKeyManagerFactory, javax.net.ssl.KeyManagerFactory.getKeyManagers и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLSessionContext sessionContext() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslClientContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.InternalLogger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslClientContext.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

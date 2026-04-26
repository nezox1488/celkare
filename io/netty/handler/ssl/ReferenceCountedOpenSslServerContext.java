package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/ReferenceCountedOpenSslServerContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ReferenceCountedOpenSslServerContext extends io.netty.handler.ssl.ReferenceCountedOpenSslContext {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final byte[] ID;
    private final io.netty.handler.ssl.OpenSslServerSessionContext sessionContext;
    private final io.netty.handler.ssl.OpenSslKeyMaterialManager keyMaterialManager;

    // ========== МЕТОДЫ ==========

    ReferenceCountedOpenSslServerContext(java.security.cert.X509Certificate[] arg0, javax.net.ssl.TrustManagerFactory arg1, java.security.cert.X509Certificate[] arg2, java.security.PrivateKey arg3, java.lang.String arg4, javax.net.ssl.KeyManagerFactory arg5, java.lang.Iterable arg6, io.netty.handler.ssl.CipherSuiteFilter arg7, io.netty.handler.ssl.ApplicationProtocolConfig arg8, long arg9, long arg10, io.netty.handler.ssl.ClientAuth arg11, java.lang.String[] arg12, boolean arg13, boolean arg14) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.toNegotiator, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ReferenceCountedOpenSslServerContext(java.security.cert.X509Certificate[] arg0, javax.net.ssl.TrustManagerFactory arg1, java.security.cert.X509Certificate[] arg2, java.security.PrivateKey arg3, java.lang.String arg4, javax.net.ssl.KeyManagerFactory arg5, java.lang.Iterable arg6, io.netty.handler.ssl.CipherSuiteFilter arg7, io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator arg8, long arg9, long arg10, io.netty.handler.ssl.ClientAuth arg11, java.lang.String[] arg12, boolean arg13, boolean arg14) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 60
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslContext.<init>, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.newSessionContext, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.release и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.ctx, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.engineMap, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext$ServerContext.sessionContext, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.sessionContext, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext$ServerContext.keyMaterialManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.ssl.OpenSslServerSessionContext sessionContext() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.handler.ssl.OpenSslKeyMaterialManager keyMaterialManager() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.keyMaterialManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.ssl.ReferenceCountedOpenSslServerContext$ServerContext newSessionContext(io.netty.handler.ssl.ReferenceCountedOpenSslContext arg0, long arg1, io.netty.handler.ssl.OpenSslEngineMap arg2, java.security.cert.X509Certificate[] arg3, javax.net.ssl.TrustManagerFactory arg4, java.security.cert.X509Certificate[] arg5, java.security.PrivateKey arg6, java.lang.String arg7, javax.net.ssl.KeyManagerFactory arg8) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 195
        // Строковые константы: "KeyManagerFactory not supporte...", "keyCertChain", "failed to set certificate and ..." и еще 2
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext$ServerContext.<init>, io.netty.internal.tcnative.SSLContext.setVerify, io.netty.handler.ssl.OpenSsl.useKeyManagerFactory, java.lang.IllegalArgumentException.<init>, io.netty.util.internal.ObjectUtil.checkNotNull и другие...
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext$ServerContext.keyMaterialManager, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext$ServerContext.sessionContext, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.OpenSslSessionContext sessionContext() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLSessionContext sessionContext() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.InternalLogger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

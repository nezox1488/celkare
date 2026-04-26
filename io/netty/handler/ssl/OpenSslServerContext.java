package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslServerContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class OpenSslServerContext extends io.netty.handler.ssl.OpenSslContext {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.OpenSslServerSessionContext sessionContext;
    private final io.netty.handler.ssl.OpenSslKeyMaterialManager keyMaterialManager;

    // ========== МЕТОДЫ ==========

    public OpenSslServerContext(java.io.File arg0, java.io.File arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslServerContext(java.io.File arg0, java.io.File arg1, java.lang.String arg2) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.<init>
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE, io.netty.handler.ssl.ApplicationProtocolConfig.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslServerContext(java.io.File arg0, java.io.File arg1, java.lang.String arg2, java.lang.Iterable arg3, io.netty.handler.ssl.ApplicationProtocolConfig arg4, long arg5, long arg6) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.<init>
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslServerContext(java.io.File arg0, java.io.File arg1, java.lang.String arg2, java.lang.Iterable arg3, java.lang.Iterable arg4, long arg5, long arg6) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.toApplicationProtocolConfig, io.netty.handler.ssl.OpenSslServerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslServerContext(java.io.File arg0, java.io.File arg1, java.lang.String arg2, javax.net.ssl.TrustManagerFactory arg3, java.lang.Iterable arg4, io.netty.handler.ssl.ApplicationProtocolConfig arg5, long arg6, long arg7) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.toNegotiator, io.netty.handler.ssl.OpenSslServerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslServerContext(java.io.File arg0, java.io.File arg1, java.lang.String arg2, javax.net.ssl.TrustManagerFactory arg3, java.lang.Iterable arg4, io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator arg5, long arg6, long arg7) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslServerContext(java.io.File arg0, java.io.File arg1, java.lang.String arg2, java.lang.Iterable arg3, io.netty.handler.ssl.CipherSuiteFilter arg4, io.netty.handler.ssl.ApplicationProtocolConfig arg5, long arg6, long arg7) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslServerContext(java.io.File arg0, javax.net.ssl.TrustManagerFactory arg1, java.io.File arg2, java.io.File arg3, java.lang.String arg4, javax.net.ssl.KeyManagerFactory arg5, java.lang.Iterable arg6, io.netty.handler.ssl.CipherSuiteFilter arg7, io.netty.handler.ssl.ApplicationProtocolConfig arg8, long arg9, long arg10) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.toNegotiator, io.netty.handler.ssl.OpenSslServerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslServerContext(java.io.File arg0, java.io.File arg1, java.lang.String arg2, javax.net.ssl.TrustManagerFactory arg3, java.lang.Iterable arg4, io.netty.handler.ssl.CipherSuiteFilter arg5, io.netty.handler.ssl.ApplicationProtocolConfig arg6, long arg7, long arg8) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.toNegotiator, io.netty.handler.ssl.OpenSslServerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslServerContext(java.io.File arg0, java.io.File arg1, java.lang.String arg2, javax.net.ssl.TrustManagerFactory arg3, java.lang.Iterable arg4, io.netty.handler.ssl.CipherSuiteFilter arg5, io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator arg6, long arg7, long arg8) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslServerContext(java.io.File arg0, javax.net.ssl.TrustManagerFactory arg1, java.io.File arg2, java.io.File arg3, java.lang.String arg4, javax.net.ssl.KeyManagerFactory arg5, java.lang.Iterable arg6, io.netty.handler.ssl.CipherSuiteFilter arg7, io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator arg8, long arg9, long arg10) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.toX509CertificatesInternal, io.netty.handler.ssl.OpenSslServerContext.toPrivateKeyInternal, io.netty.handler.ssl.OpenSslServerContext.<init>
        // Доступ к полям: io.netty.handler.ssl.ClientAuth.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    OpenSslServerContext(java.security.cert.X509Certificate[] arg0, javax.net.ssl.TrustManagerFactory arg1, java.security.cert.X509Certificate[] arg2, java.security.PrivateKey arg3, java.lang.String arg4, javax.net.ssl.KeyManagerFactory arg5, java.lang.Iterable arg6, io.netty.handler.ssl.CipherSuiteFilter arg7, io.netty.handler.ssl.ApplicationProtocolConfig arg8, long arg9, long arg10, io.netty.handler.ssl.ClientAuth arg11, java.lang.String[] arg12, boolean arg13, boolean arg14) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.toNegotiator, io.netty.handler.ssl.OpenSslServerContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private OpenSslServerContext(java.security.cert.X509Certificate[] arg0, javax.net.ssl.TrustManagerFactory arg1, java.security.cert.X509Certificate[] arg2, java.security.PrivateKey arg3, java.lang.String arg4, javax.net.ssl.KeyManagerFactory arg5, java.lang.Iterable arg6, io.netty.handler.ssl.CipherSuiteFilter arg7, io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator arg8, long arg9, long arg10, io.netty.handler.ssl.ClientAuth arg11, java.lang.String[] arg12, boolean arg13, boolean arg14) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.handler.ssl.OpenSslContext.<init>, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext.newSessionContext, io.netty.handler.ssl.OpenSslServerContext.release и другие...
        // Доступ к полям: io.netty.handler.ssl.OpenSslServerContext.ctx, io.netty.handler.ssl.OpenSslServerContext.engineMap, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext$ServerContext.sessionContext, io.netty.handler.ssl.OpenSslServerContext.sessionContext, io.netty.handler.ssl.ReferenceCountedOpenSslServerContext$ServerContext.keyMaterialManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.ssl.OpenSslServerSessionContext sessionContext() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.OpenSslServerContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.handler.ssl.OpenSslKeyMaterialManager keyMaterialManager() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.OpenSslServerContext.keyMaterialManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.OpenSslSessionContext sessionContext() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLSessionContext sessionContext() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.OpenSslServerContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

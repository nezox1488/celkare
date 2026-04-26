package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/OpenSslClientContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class OpenSslClientContext extends io.netty.handler.ssl.OpenSslContext {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.ssl.OpenSslSessionContext sessionContext;

    // ========== МЕТОДЫ ==========

    public OpenSslClientContext() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.ssl.OpenSslClientContext.<init>
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslClientContext(java.io.File arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.OpenSslClientContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslClientContext(javax.net.ssl.TrustManagerFactory arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.OpenSslClientContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslClientContext(java.io.File arg0, javax.net.ssl.TrustManagerFactory arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.ssl.OpenSslClientContext.<init>
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslClientContext(java.io.File arg0, javax.net.ssl.TrustManagerFactory arg1, java.lang.Iterable arg2, io.netty.handler.ssl.ApplicationProtocolConfig arg3, long arg4, long arg5) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.ssl.OpenSslClientContext.<init>
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslClientContext(java.io.File arg0, javax.net.ssl.TrustManagerFactory arg1, java.lang.Iterable arg2, io.netty.handler.ssl.CipherSuiteFilter arg3, io.netty.handler.ssl.ApplicationProtocolConfig arg4, long arg5, long arg6) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.ssl.OpenSslClientContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public OpenSslClientContext(java.io.File arg0, javax.net.ssl.TrustManagerFactory arg1, java.io.File arg2, java.io.File arg3, java.lang.String arg4, javax.net.ssl.KeyManagerFactory arg5, java.lang.Iterable arg6, io.netty.handler.ssl.CipherSuiteFilter arg7, io.netty.handler.ssl.ApplicationProtocolConfig arg8, long arg9, long arg10) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.ssl.OpenSslClientContext.toX509CertificatesInternal, io.netty.handler.ssl.OpenSslClientContext.toPrivateKeyInternal, io.netty.handler.ssl.OpenSslClientContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    OpenSslClientContext(java.security.cert.X509Certificate[] arg0, javax.net.ssl.TrustManagerFactory arg1, java.security.cert.X509Certificate[] arg2, java.security.PrivateKey arg3, java.lang.String arg4, javax.net.ssl.KeyManagerFactory arg5, java.lang.Iterable arg6, io.netty.handler.ssl.CipherSuiteFilter arg7, io.netty.handler.ssl.ApplicationProtocolConfig arg8, java.lang.String[] arg9, long arg10, long arg11, boolean arg12) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 52
        // Вызовы методов: io.netty.handler.ssl.OpenSslContext.<init>, io.netty.handler.ssl.ReferenceCountedOpenSslClientContext.newSessionContext, io.netty.handler.ssl.OpenSslClientContext.release и другие...
        // Доступ к полям: io.netty.handler.ssl.ClientAuth.NONE, io.netty.handler.ssl.OpenSslClientContext.ctx, io.netty.handler.ssl.OpenSslClientContext.engineMap, io.netty.handler.ssl.OpenSslClientContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.ssl.OpenSslSessionContext sessionContext() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.OpenSslClientContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.handler.ssl.OpenSslKeyMaterialManager keyMaterialManager() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLSessionContext sessionContext() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.OpenSslClientContext.sessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

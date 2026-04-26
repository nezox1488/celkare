package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/JdkSslContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class JdkSslContext extends io.netty.handler.ssl.SslContext {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    static final java.lang.String PROTOCOL = "TLS";
    private static final java.lang.String[] DEFAULT_PROTOCOLS;
    private static final java.util.List DEFAULT_CIPHERS;
    private static final java.util.Set SUPPORTED_CIPHERS;
    private final java.lang.String[] protocols;
    private final java.lang.String[] cipherSuites;
    private final java.util.List unmodifiableCipherSuites;
    private final io.netty.handler.ssl.JdkApplicationProtocolNegotiator apn;
    private final io.netty.handler.ssl.ClientAuth clientAuth;
    private final javax.net.ssl.SSLContext sslContext;
    private final boolean isClient;

    // ========== МЕТОДЫ ==========

    public JdkSslContext(javax.net.ssl.SSLContext arg0, boolean arg1, io.netty.handler.ssl.ClientAuth arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.JdkSslContext.<init>
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE, io.netty.handler.ssl.JdkDefaultApplicationProtocolNegotiator.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JdkSslContext(javax.net.ssl.SSLContext arg0, boolean arg1, java.lang.Iterable arg2, io.netty.handler.ssl.CipherSuiteFilter arg3, io.netty.handler.ssl.ApplicationProtocolConfig arg4, io.netty.handler.ssl.ClientAuth arg5) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.ssl.JdkSslContext.toNegotiator, io.netty.handler.ssl.JdkSslContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    JdkSslContext(javax.net.ssl.SSLContext arg0, boolean arg1, java.lang.Iterable arg2, io.netty.handler.ssl.CipherSuiteFilter arg3, io.netty.handler.ssl.JdkApplicationProtocolNegotiator arg4, io.netty.handler.ssl.ClientAuth arg5, java.lang.String[] arg6, boolean arg7) {
        // Байткод инструкций: 50
        // Строковые константы: "apn", "clientAuth", "cipherFilter" и еще 1
        // Вызовы методов: io.netty.handler.ssl.SslContext.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.ssl.CipherSuiteFilter.filterCipherSuites, java.util.Arrays.asList, java.util.Collections.unmodifiableList
        // Доступ к полям: io.netty.handler.ssl.JdkSslContext.apn, io.netty.handler.ssl.JdkSslContext.clientAuth, io.netty.handler.ssl.JdkSslContext.DEFAULT_CIPHERS, io.netty.handler.ssl.JdkSslContext.SUPPORTED_CIPHERS, io.netty.handler.ssl.JdkSslContext.cipherSuites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javax.net.ssl.SSLContext context() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.JdkSslContext.sslContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isClient() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.JdkSslContext.isClient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final javax.net.ssl.SSLSessionContext sessionContext() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.ssl.JdkSslContext.isServer, io.netty.handler.ssl.JdkSslContext.context, javax.net.ssl.SSLContext.getServerSessionContext, javax.net.ssl.SSLContext.getClientSessionContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.util.List cipherSuites() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.JdkSslContext.unmodifiableCipherSuites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final long sessionCacheSize() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.JdkSslContext.sessionContext, javax.net.ssl.SSLSessionContext.getSessionCacheSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final long sessionTimeout() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.JdkSslContext.sessionContext, javax.net.ssl.SSLSessionContext.getSessionTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final javax.net.ssl.SSLEngine newEngine(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.JdkSslContext.context, javax.net.ssl.SSLContext.createSSLEngine, io.netty.handler.ssl.JdkSslContext.configureAndWrapEngine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javax.net.ssl.SSLEngine newEngine(io.netty.buffer.ByteBufAllocator arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.ssl.JdkSslContext.context, javax.net.ssl.SSLContext.createSSLEngine, io.netty.handler.ssl.JdkSslContext.configureAndWrapEngine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.net.ssl.SSLEngine configureAndWrapEngine(javax.net.ssl.SSLEngine arg0, io.netty.buffer.ByteBufAllocator arg1) {
        // Байткод инструкций: 74
        // Строковые константы: "Unknown auth "
        // Вызовы методов: javax.net.ssl.SSLEngine.setEnabledCipherSuites, javax.net.ssl.SSLEngine.setEnabledProtocols, io.netty.handler.ssl.JdkSslContext.isClient, javax.net.ssl.SSLEngine.setUseClientMode, io.netty.handler.ssl.JdkSslContext.isServer и другие...
        // Доступ к полям: io.netty.handler.ssl.JdkSslContext.cipherSuites, io.netty.handler.ssl.JdkSslContext.protocols, io.netty.handler.ssl.JdkSslContext$1.$SwitchMap$io$netty$handler$ssl$ClientAuth, io.netty.handler.ssl.JdkSslContext.clientAuth, io.netty.handler.ssl.JdkSslContext.apn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.handler.ssl.JdkApplicationProtocolNegotiator applicationProtocolNegotiator() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.JdkSslContext.apn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.ssl.JdkApplicationProtocolNegotiator toNegotiator(io.netty.handler.ssl.ApplicationProtocolConfig arg0, boolean arg1) {
        // Байткод инструкций: 185
        // Строковые константы: "JDK provider does not support ", " failure behavior", "JDK provider does not support " и еще 7
        // Вызовы методов: io.netty.handler.ssl.ApplicationProtocolConfig.protocol, io.netty.handler.ssl.ApplicationProtocolConfig$Protocol.ordinal, io.netty.handler.ssl.ApplicationProtocolConfig.selectorFailureBehavior, io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior.ordinal, io.netty.handler.ssl.ApplicationProtocolConfig.supportedProtocols и другие...
        // Доступ к полям: io.netty.handler.ssl.JdkDefaultApplicationProtocolNegotiator.INSTANCE, io.netty.handler.ssl.JdkSslContext$1.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol, io.netty.handler.ssl.JdkSslContext$1.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectorFailureBehavior, io.netty.handler.ssl.JdkSslContext$1.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$SelectedListenerFailureBehavior
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static javax.net.ssl.KeyManagerFactory buildKeyManagerFactory(java.io.File arg0, java.io.File arg1, java.lang.String arg2, javax.net.ssl.KeyManagerFactory arg3) throws java.security.UnrecoverableKeyException, java.security.KeyStoreException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.spec.InvalidKeySpecException, java.security.InvalidAlgorithmParameterException, java.security.cert.CertificateException, java.security.KeyException, java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "ssl.KeyManagerFactory.algorith...", "SunX509"
        // Вызовы методов: java.security.Security.getProperty, io.netty.handler.ssl.JdkSslContext.buildKeyManagerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static javax.net.ssl.KeyManagerFactory buildKeyManagerFactory(java.io.File arg0, java.lang.String arg1, java.io.File arg2, java.lang.String arg3, javax.net.ssl.KeyManagerFactory arg4) throws java.security.KeyStoreException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.spec.InvalidKeySpecException, java.security.InvalidAlgorithmParameterException, java.io.IOException, java.security.cert.CertificateException, java.security.KeyException, java.security.UnrecoverableKeyException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.JdkSslContext.toX509Certificates, io.netty.handler.ssl.JdkSslContext.toPrivateKey, io.netty.handler.ssl.JdkSslContext.buildKeyManagerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.ApplicationProtocolNegotiator applicationProtocolNegotiator() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.JdkSslContext.applicationProtocolNegotiator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

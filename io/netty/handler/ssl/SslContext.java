package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/SslContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class SslContext {

    // ========== ПОЛЯ ==========
    static final java.security.cert.CertificateFactory X509_CERT_FACTORY;
    private final boolean startTls;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.ssl.SslProvider defaultServerProvider() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.ssl.SslContext.defaultProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslProvider defaultClientProvider() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.handler.ssl.SslContext.defaultProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.ssl.SslProvider defaultProvider() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.OpenSsl.isAvailable
        // Доступ к полям: io.netty.handler.ssl.SslProvider.OPENSSL, io.netty.handler.ssl.SslProvider.JDK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newServerContext(java.io.File arg0, java.io.File arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslContext.newServerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newServerContext(java.io.File arg0, java.io.File arg1, java.lang.String arg2) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.SslContext.newServerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newServerContext(java.io.File arg0, java.io.File arg1, java.lang.String arg2, java.lang.Iterable arg3, java.lang.Iterable arg4, long arg5, long arg6) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.SslContext.newServerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newServerContext(java.io.File arg0, java.io.File arg1, java.lang.String arg2, java.lang.Iterable arg3, io.netty.handler.ssl.CipherSuiteFilter arg4, io.netty.handler.ssl.ApplicationProtocolConfig arg5, long arg6, long arg7) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.SslContext.newServerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newServerContext(io.netty.handler.ssl.SslProvider arg0, java.io.File arg1, java.io.File arg2) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.SslContext.newServerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newServerContext(io.netty.handler.ssl.SslProvider arg0, java.io.File arg1, java.io.File arg2, java.lang.String arg3) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.SslContext.newServerContext
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newServerContext(io.netty.handler.ssl.SslProvider arg0, java.io.File arg1, java.io.File arg2, java.lang.String arg3, java.lang.Iterable arg4, java.lang.Iterable arg5, long arg6, long arg7) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.ssl.SslContext.toApplicationProtocolConfig, io.netty.handler.ssl.SslContext.newServerContext
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newServerContext(io.netty.handler.ssl.SslProvider arg0, java.io.File arg1, java.io.File arg2, java.lang.String arg3, javax.net.ssl.TrustManagerFactory arg4, java.lang.Iterable arg5, java.lang.Iterable arg6, long arg7, long arg8) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.ssl.SslContext.toApplicationProtocolConfig, io.netty.handler.ssl.SslContext.newServerContext
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newServerContext(io.netty.handler.ssl.SslProvider arg0, java.io.File arg1, java.io.File arg2, java.lang.String arg3, java.lang.Iterable arg4, io.netty.handler.ssl.CipherSuiteFilter arg5, io.netty.handler.ssl.ApplicationProtocolConfig arg6, long arg7, long arg8) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.ssl.SslContext.newServerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newServerContext(io.netty.handler.ssl.SslProvider arg0, java.io.File arg1, javax.net.ssl.TrustManagerFactory arg2, java.io.File arg3, java.io.File arg4, java.lang.String arg5, javax.net.ssl.KeyManagerFactory arg6, java.lang.Iterable arg7, io.netty.handler.ssl.CipherSuiteFilter arg8, io.netty.handler.ssl.ApplicationProtocolConfig arg9, long arg10, long arg11) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 40
        // Строковые константы: "failed to initialize the serve..."
        // Вызовы методов: io.netty.handler.ssl.SslContext.toX509Certificates, io.netty.handler.ssl.SslContext.toPrivateKey, io.netty.handler.ssl.SslContext.newServerContextInternal, javax.net.ssl.SSLException.<init>
        // Доступ к полям: io.netty.handler.ssl.ClientAuth.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.ssl.SslContext newServerContextInternal(io.netty.handler.ssl.SslProvider arg0, java.security.Provider arg1, java.security.cert.X509Certificate[] arg2, javax.net.ssl.TrustManagerFactory arg3, java.security.cert.X509Certificate[] arg4, java.security.PrivateKey arg5, java.lang.String arg6, javax.net.ssl.KeyManagerFactory arg7, java.lang.Iterable arg8, io.netty.handler.ssl.CipherSuiteFilter arg9, io.netty.handler.ssl.ApplicationProtocolConfig arg10, long arg11, long arg12, io.netty.handler.ssl.ClientAuth arg13, java.lang.String[] arg14, boolean arg15, boolean arg16) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 98
        // Строковые константы: "OCSP is not supported with thi..."
        // Вызовы методов: io.netty.handler.ssl.SslContext.defaultServerProvider, io.netty.handler.ssl.SslProvider.ordinal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.ssl.SslContext$1.$SwitchMap$io$netty$handler$ssl$SslProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void verifyNullSslContextProvider(io.netty.handler.ssl.SslProvider arg0, java.security.Provider arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "Java Security Provider unsuppo..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.handler.ssl.SslContext newClientContext() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslContext.newClientContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newClientContext(java.io.File arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslContext.newClientContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newClientContext(javax.net.ssl.TrustManagerFactory arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslContext.newClientContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newClientContext(java.io.File arg0, javax.net.ssl.TrustManagerFactory arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslContext.newClientContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newClientContext(java.io.File arg0, javax.net.ssl.TrustManagerFactory arg1, java.lang.Iterable arg2, java.lang.Iterable arg3, long arg4, long arg5) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.ssl.SslContext.newClientContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newClientContext(java.io.File arg0, javax.net.ssl.TrustManagerFactory arg1, java.lang.Iterable arg2, io.netty.handler.ssl.CipherSuiteFilter arg3, io.netty.handler.ssl.ApplicationProtocolConfig arg4, long arg5, long arg6) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.SslContext.newClientContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newClientContext(io.netty.handler.ssl.SslProvider arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslContext.newClientContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newClientContext(io.netty.handler.ssl.SslProvider arg0, java.io.File arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslContext.newClientContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newClientContext(io.netty.handler.ssl.SslProvider arg0, javax.net.ssl.TrustManagerFactory arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslContext.newClientContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newClientContext(io.netty.handler.ssl.SslProvider arg0, java.io.File arg1, javax.net.ssl.TrustManagerFactory arg2) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.SslContext.newClientContext
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newClientContext(io.netty.handler.ssl.SslProvider arg0, java.io.File arg1, javax.net.ssl.TrustManagerFactory arg2, java.lang.Iterable arg3, java.lang.Iterable arg4, long arg5, long arg6) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.ssl.SslContext.toApplicationProtocolConfig, io.netty.handler.ssl.SslContext.newClientContext
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newClientContext(io.netty.handler.ssl.SslProvider arg0, java.io.File arg1, javax.net.ssl.TrustManagerFactory arg2, java.lang.Iterable arg3, io.netty.handler.ssl.CipherSuiteFilter arg4, io.netty.handler.ssl.ApplicationProtocolConfig arg5, long arg6, long arg7) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.ssl.SslContext.newClientContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContext newClientContext(io.netty.handler.ssl.SslProvider arg0, java.io.File arg1, javax.net.ssl.TrustManagerFactory arg2, java.io.File arg3, java.io.File arg4, java.lang.String arg5, javax.net.ssl.KeyManagerFactory arg6, java.lang.Iterable arg7, io.netty.handler.ssl.CipherSuiteFilter arg8, io.netty.handler.ssl.ApplicationProtocolConfig arg9, long arg10, long arg11) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 38
        // Строковые константы: "failed to initialize the clien..."
        // Вызовы методов: io.netty.handler.ssl.SslContext.toX509Certificates, io.netty.handler.ssl.SslContext.toPrivateKey, io.netty.handler.ssl.SslContext.newClientContextInternal, javax.net.ssl.SSLException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.ssl.SslContext newClientContextInternal(io.netty.handler.ssl.SslProvider arg0, java.security.Provider arg1, java.security.cert.X509Certificate[] arg2, javax.net.ssl.TrustManagerFactory arg3, java.security.cert.X509Certificate[] arg4, java.security.PrivateKey arg5, java.lang.String arg6, javax.net.ssl.KeyManagerFactory arg7, java.lang.Iterable arg8, io.netty.handler.ssl.CipherSuiteFilter arg9, io.netty.handler.ssl.ApplicationProtocolConfig arg10, java.lang.String[] arg11, long arg12, long arg13, boolean arg14) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 92
        // Строковые константы: "OCSP is not supported with thi..."
        // Вызовы методов: io.netty.handler.ssl.SslContext.defaultClientProvider, io.netty.handler.ssl.SslProvider.ordinal, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.ssl.SslContext$1.$SwitchMap$io$netty$handler$ssl$SslProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.ssl.ApplicationProtocolConfig toApplicationProtocolConfig(java.lang.Iterable arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.ssl.ApplicationProtocolConfig.<init>
        // Доступ к полям: io.netty.handler.ssl.ApplicationProtocolConfig.DISABLED, io.netty.handler.ssl.ApplicationProtocolConfig$Protocol.NPN_AND_ALPN, io.netty.handler.ssl.ApplicationProtocolConfig$SelectorFailureBehavior.CHOOSE_MY_LAST_PROTOCOL, io.netty.handler.ssl.ApplicationProtocolConfig$SelectedListenerFailureBehavior.ACCEPT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected SslContext() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SslContext(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.SslContext.startTls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isServer() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.ssl.SslContext.isClient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean isClient();

    public abstract java.util.List cipherSuites();

    public abstract long sessionCacheSize();

    public abstract long sessionTimeout();

    public final java.util.List nextProtocols() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslContext.applicationProtocolNegotiator, io.netty.handler.ssl.ApplicationProtocolNegotiator.protocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract io.netty.handler.ssl.ApplicationProtocolNegotiator applicationProtocolNegotiator();

    public abstract javax.net.ssl.SSLEngine newEngine(io.netty.buffer.ByteBufAllocator arg0);

    public abstract javax.net.ssl.SSLEngine newEngine(io.netty.buffer.ByteBufAllocator arg0, java.lang.String arg1, int arg2);

    public abstract javax.net.ssl.SSLSessionContext sessionContext();

    public final io.netty.handler.ssl.SslHandler newHandler(io.netty.buffer.ByteBufAllocator arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.SslContext.newHandler
        // Доступ к полям: io.netty.handler.ssl.SslContext.startTls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.ssl.SslHandler newHandler(io.netty.buffer.ByteBufAllocator arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.SslContext.newEngine, io.netty.handler.ssl.SslHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.handler.ssl.SslHandler newHandler(io.netty.buffer.ByteBufAllocator arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.SslContext.newHandler
        // Доступ к полям: io.netty.handler.ssl.SslContext.startTls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.ssl.SslHandler newHandler(io.netty.buffer.ByteBufAllocator arg0, java.lang.String arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.SslContext.newEngine, io.netty.handler.ssl.SslHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static java.security.spec.PKCS8EncodedKeySpec generateKeySpec(char[] arg0, byte[] arg1) throws java.io.IOException, java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.spec.InvalidKeySpecException, java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
        // Байткод инструкций: 40
        // Вызовы методов: java.security.spec.PKCS8EncodedKeySpec.<init>, javax.crypto.EncryptedPrivateKeyInfo.<init>, javax.crypto.EncryptedPrivateKeyInfo.getAlgName, javax.crypto.SecretKeyFactory.getInstance, javax.crypto.spec.PBEKeySpec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.security.KeyStore buildKeyStore(java.security.cert.X509Certificate[] arg0, java.security.PrivateKey arg1, char[] arg2) throws java.security.KeyStoreException, java.security.NoSuchAlgorithmException, java.security.cert.CertificateException, java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "key"
        // Вызовы методов: java.security.KeyStore.getDefaultType, java.security.KeyStore.getInstance, java.security.KeyStore.load, java.security.KeyStore.setKeyEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.security.PrivateKey toPrivateKey(java.io.File arg0, java.lang.String arg1) throws java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.spec.InvalidKeySpecException, java.security.InvalidAlgorithmParameterException, java.security.KeyException, java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.PemReader.readPrivateKey, io.netty.handler.ssl.SslContext.getPrivateKeyFromByteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.security.PrivateKey toPrivateKey(java.io.InputStream arg0, java.lang.String arg1) throws java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.spec.InvalidKeySpecException, java.security.InvalidAlgorithmParameterException, java.security.KeyException, java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.PemReader.readPrivateKey, io.netty.handler.ssl.SslContext.getPrivateKeyFromByteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.security.PrivateKey getPrivateKeyFromByteBuffer(io.netty.buffer.ByteBuf arg0, java.lang.String arg1) throws java.security.NoSuchAlgorithmException, javax.crypto.NoSuchPaddingException, java.security.spec.InvalidKeySpecException, java.security.InvalidAlgorithmParameterException, java.security.KeyException, java.io.IOException {
        // Байткод инструкций: 53
        // Строковые константы: "RSA", "DSA", "EC" и еще 1
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readBytes, io.netty.buffer.ByteBuf.release, java.lang.String.toCharArray, io.netty.handler.ssl.SslContext.generateKeySpec и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static javax.net.ssl.TrustManagerFactory buildTrustManagerFactory(java.io.File arg0, javax.net.ssl.TrustManagerFactory arg1) throws java.security.NoSuchAlgorithmException, java.security.cert.CertificateException, java.security.KeyStoreException, java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.SslContext.toX509Certificates, io.netty.handler.ssl.SslContext.buildTrustManagerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.security.cert.X509Certificate[] toX509Certificates(java.io.File arg0) throws java.security.cert.CertificateException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.ssl.PemReader.readCertificates, io.netty.handler.ssl.SslContext.getCertificatesFromBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.security.cert.X509Certificate[] toX509Certificates(java.io.InputStream arg0) throws java.security.cert.CertificateException {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.ssl.PemReader.readCertificates, io.netty.handler.ssl.SslContext.getCertificatesFromBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.security.cert.X509Certificate[] getCertificatesFromBuffers(io.netty.buffer.ByteBuf[] arg0) throws java.security.cert.CertificateException {
        // Байткод инструкций: 94
        // Строковые константы: "X.509"
        // Вызовы методов: java.security.cert.CertificateFactory.getInstance, io.netty.buffer.ByteBufInputStream.<init>, java.security.cert.CertificateFactory.generateCertificate, java.io.InputStream.close, java.lang.RuntimeException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javax.net.ssl.TrustManagerFactory buildTrustManagerFactory(java.security.cert.X509Certificate[] arg0, javax.net.ssl.TrustManagerFactory arg1) throws java.security.NoSuchAlgorithmException, java.security.cert.CertificateException, java.security.KeyStoreException, java.io.IOException {
        // Байткод инструкций: 46
        // Вызовы методов: java.security.KeyStore.getDefaultType, java.security.KeyStore.getInstance, java.security.KeyStore.load, java.lang.Integer.toString, java.security.KeyStore.setCertificateEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.security.PrivateKey toPrivateKeyInternal(java.io.File arg0, java.lang.String arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.ssl.SslContext.toPrivateKey, javax.net.ssl.SSLException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.security.cert.X509Certificate[] toX509CertificatesInternal(java.io.File arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.ssl.SslContext.toX509Certificates, javax.net.ssl.SSLException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javax.net.ssl.KeyManagerFactory buildKeyManagerFactory(java.security.cert.X509Certificate[] arg0, java.security.PrivateKey arg1, java.lang.String arg2, javax.net.ssl.KeyManagerFactory arg3) throws java.security.UnrecoverableKeyException, java.security.KeyStoreException, java.security.NoSuchAlgorithmException, java.security.cert.CertificateException, java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm, io.netty.handler.ssl.SslContext.buildKeyManagerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javax.net.ssl.KeyManagerFactory buildKeyManagerFactory(java.security.cert.X509Certificate[] arg0, java.lang.String arg1, java.security.PrivateKey arg2, java.lang.String arg3, javax.net.ssl.KeyManagerFactory arg4) throws java.security.KeyStoreException, java.security.NoSuchAlgorithmException, java.io.IOException, java.security.cert.CertificateException, java.security.UnrecoverableKeyException {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.String.toCharArray, io.netty.handler.ssl.SslContext.buildKeyStore, javax.net.ssl.KeyManagerFactory.getInstance, javax.net.ssl.KeyManagerFactory.init
        // Доступ к полям: io.netty.util.internal.EmptyArrays.EMPTY_CHARS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

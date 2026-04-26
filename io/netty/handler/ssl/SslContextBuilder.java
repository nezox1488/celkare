package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/SslContextBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class SslContextBuilder {

    // ========== ПОЛЯ ==========
    private final boolean forServer;
    private io.netty.handler.ssl.SslProvider provider;
    private java.security.Provider sslContextProvider;
    private java.security.cert.X509Certificate[] trustCertCollection;
    private javax.net.ssl.TrustManagerFactory trustManagerFactory;
    private java.security.cert.X509Certificate[] keyCertChain;
    private java.security.PrivateKey key;
    private java.lang.String keyPassword;
    private javax.net.ssl.KeyManagerFactory keyManagerFactory;
    private java.lang.Iterable ciphers;
    private io.netty.handler.ssl.CipherSuiteFilter cipherFilter;
    private io.netty.handler.ssl.ApplicationProtocolConfig apn;
    private long sessionCacheSize;
    private long sessionTimeout;
    private io.netty.handler.ssl.ClientAuth clientAuth;
    private java.lang.String[] protocols;
    private boolean startTls;
    private boolean enableOcsp;

    // ========== МЕТОДЫ ==========

    public static io.netty.handler.ssl.SslContextBuilder forClient() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslContextBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContextBuilder forServer(java.io.File arg0, java.io.File arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.SslContextBuilder.<init>, io.netty.handler.ssl.SslContextBuilder.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContextBuilder forServer(java.io.InputStream arg0, java.io.InputStream arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.SslContextBuilder.<init>, io.netty.handler.ssl.SslContextBuilder.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContextBuilder forServer(java.security.PrivateKey arg0, java.security.cert.X509Certificate[] arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.SslContextBuilder.<init>, io.netty.handler.ssl.SslContextBuilder.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContextBuilder forServer(java.io.File arg0, java.io.File arg1, java.lang.String arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.ssl.SslContextBuilder.<init>, io.netty.handler.ssl.SslContextBuilder.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContextBuilder forServer(java.io.InputStream arg0, java.io.InputStream arg1, java.lang.String arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.ssl.SslContextBuilder.<init>, io.netty.handler.ssl.SslContextBuilder.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContextBuilder forServer(java.security.PrivateKey arg0, java.lang.String arg1, java.security.cert.X509Certificate[] arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.ssl.SslContextBuilder.<init>, io.netty.handler.ssl.SslContextBuilder.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.ssl.SslContextBuilder forServer(javax.net.ssl.KeyManagerFactory arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.ssl.SslContextBuilder.<init>, io.netty.handler.ssl.SslContextBuilder.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private SslContextBuilder(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE, io.netty.handler.ssl.SslContextBuilder.cipherFilter, io.netty.handler.ssl.ClientAuth.NONE, io.netty.handler.ssl.SslContextBuilder.clientAuth, io.netty.handler.ssl.SslContextBuilder.forServer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.ssl.SslContextBuilder sslProvider(io.netty.handler.ssl.SslProvider arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.provider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder sslContextProvider(java.security.Provider arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.sslContextProvider
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder trustManager(java.io.File arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "File does not contain valid ce..."
        // Вызовы методов: io.netty.handler.ssl.SslContext.toX509Certificates, io.netty.handler.ssl.SslContextBuilder.trustManager, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder trustManager(java.io.InputStream arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Input stream does not contain ..."
        // Вызовы методов: io.netty.handler.ssl.SslContext.toX509Certificates, io.netty.handler.ssl.SslContextBuilder.trustManager, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder trustManager(java.security.cert.X509Certificate[] arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: [Ljava.security.cert.X509Certificate;.clone
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.trustCertCollection, io.netty.handler.ssl.SslContextBuilder.trustManagerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder trustManager(javax.net.ssl.TrustManagerFactory arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.trustCertCollection, io.netty.handler.ssl.SslContextBuilder.trustManagerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder keyManager(java.io.File arg0, java.io.File arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.SslContextBuilder.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder keyManager(java.io.InputStream arg0, java.io.InputStream arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.SslContextBuilder.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder keyManager(java.security.PrivateKey arg0, java.security.cert.X509Certificate[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.SslContextBuilder.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder keyManager(java.io.File arg0, java.io.File arg1, java.lang.String arg2) {
        // Байткод инструкций: 50
        // Строковые константы: "File does not contain valid ce...", "File does not contain valid pr..."
        // Вызовы методов: io.netty.handler.ssl.SslContext.toX509Certificates, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder keyManager(java.io.InputStream arg0, java.io.InputStream arg1, java.lang.String arg2) {
        // Байткод инструкций: 36
        // Строковые константы: "Input stream not contain valid...", "Input stream does not contain ..."
        // Вызовы методов: io.netty.handler.ssl.SslContext.toX509Certificates, java.lang.IllegalArgumentException.<init>, io.netty.handler.ssl.SslContext.toPrivateKey, io.netty.handler.ssl.SslContextBuilder.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder keyManager(java.security.PrivateKey arg0, java.lang.String arg1, java.security.cert.X509Certificate[] arg2) {
        // Байткод инструкций: 75
        // Строковые константы: "keyCertChain required for serv...", "keyCertChain must be non-empty", "key required for servers" и еще 1
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.IllegalArgumentException.<init>, [Ljava.security.cert.X509Certificate;.clone и другие...
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.forServer, io.netty.handler.ssl.SslContextBuilder.keyCertChain, io.netty.handler.ssl.SslContextBuilder.key, io.netty.handler.ssl.SslContextBuilder.keyPassword, io.netty.handler.ssl.SslContextBuilder.keyManagerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder keyManager(javax.net.ssl.KeyManagerFactory arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "keyManagerFactory required for..."
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.forServer, io.netty.handler.ssl.SslContextBuilder.keyCertChain, io.netty.handler.ssl.SslContextBuilder.key, io.netty.handler.ssl.SslContextBuilder.keyPassword, io.netty.handler.ssl.SslContextBuilder.keyManagerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder ciphers(java.lang.Iterable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslContextBuilder.ciphers
        // Доступ к полям: io.netty.handler.ssl.IdentityCipherSuiteFilter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder ciphers(java.lang.Iterable arg0, io.netty.handler.ssl.CipherSuiteFilter arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "cipherFilter"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.ciphers, io.netty.handler.ssl.SslContextBuilder.cipherFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder applicationProtocolConfig(io.netty.handler.ssl.ApplicationProtocolConfig arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.apn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder sessionCacheSize(long arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.sessionCacheSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder sessionTimeout(long arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.sessionTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder clientAuth(io.netty.handler.ssl.ClientAuth arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "clientAuth"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.clientAuth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder protocols(java.lang.String[] arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: [Ljava.lang.String;.clone
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.protocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder startTls(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.startTls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContextBuilder enableOcsp(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.enableOcsp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContext build() throws javax.net.ssl.SSLException {
        // Байткод инструкций: 72
        // Вызовы методов: io.netty.handler.ssl.SslContext.newServerContextInternal, io.netty.handler.ssl.SslContext.newClientContextInternal и другие...
        // Доступ к полям: io.netty.handler.ssl.SslContextBuilder.forServer, io.netty.handler.ssl.SslContextBuilder.provider, io.netty.handler.ssl.SslContextBuilder.sslContextProvider, io.netty.handler.ssl.SslContextBuilder.trustCertCollection, io.netty.handler.ssl.SslContextBuilder.trustManagerFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

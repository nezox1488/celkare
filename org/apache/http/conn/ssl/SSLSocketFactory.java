package org.apache.http.conn.ssl;

// Декомпилировано с демаппингом из: org/apache/http/conn/ssl/SSLSocketFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SSLSocketFactory implements org.apache.http.conn.socket.LayeredConnectionSocketFactory, org.apache.http.conn.scheme.SchemeLayeredSocketFactory, org.apache.http.conn.scheme.LayeredSchemeSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory {

    // ========== ПОЛЯ ==========
    public static final java.lang.String TLS = "TLS";
    public static final java.lang.String SSL = "SSL";
    public static final java.lang.String SSLV2 = "SSLv2";
    public static final org.apache.http.conn.ssl.X509HostnameVerifier ALLOW_ALL_HOSTNAME_VERIFIER;
    public static final org.apache.http.conn.ssl.X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER;
    public static final org.apache.http.conn.ssl.X509HostnameVerifier STRICT_HOSTNAME_VERIFIER;
    private final javax.net.ssl.SSLSocketFactory socketfactory;
    private final org.apache.http.conn.scheme.HostNameResolver nameResolver;
    private volatile org.apache.http.conn.ssl.X509HostnameVerifier hostnameVerifier;
    private final java.lang.String[] supportedProtocols;
    private final java.lang.String[] supportedCipherSuites;

    // ========== МЕТОДЫ ==========

    public static org.apache.http.conn.ssl.SSLSocketFactory getSocketFactory() throws org.apache.http.conn.ssl.SSLInitializationException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.conn.ssl.SSLContexts.createDefault, org.apache.http.conn.ssl.SSLSocketFactory.<init>
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String[] split(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Строковые константы: " *, *"
        // Вызовы методов: org.apache.http.util.TextUtils.isBlank, java.lang.String.split
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.conn.ssl.SSLSocketFactory getSystemSocketFactory() throws org.apache.http.conn.ssl.SSLInitializationException {
        // Байткод инструкций: 13
        // Строковые константы: "https.protocols", "https.cipherSuites"
        // Вызовы методов: javax.net.ssl.SSLSocketFactory.getDefault, java.lang.System.getProperty, org.apache.http.conn.ssl.SSLSocketFactory.split, org.apache.http.conn.ssl.SSLSocketFactory.<init>
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public SSLSocketFactory(java.lang.String arg0, java.security.KeyStore arg1, java.lang.String arg2, java.security.KeyStore arg3, java.security.SecureRandom arg4, org.apache.http.conn.scheme.HostNameResolver arg5) throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException, java.security.KeyStoreException, java.security.UnrecoverableKeyException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.conn.ssl.SSLContexts.custom, org.apache.http.conn.ssl.SSLContextBuilder.useProtocol, org.apache.http.conn.ssl.SSLContextBuilder.setSecureRandom, java.lang.String.toCharArray, org.apache.http.conn.ssl.SSLContextBuilder.loadKeyMaterial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(java.lang.String arg0, java.security.KeyStore arg1, java.lang.String arg2, java.security.KeyStore arg3, java.security.SecureRandom arg4, org.apache.http.conn.ssl.TrustStrategy arg5, org.apache.http.conn.ssl.X509HostnameVerifier arg6) throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException, java.security.KeyStoreException, java.security.UnrecoverableKeyException {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.http.conn.ssl.SSLContexts.custom, org.apache.http.conn.ssl.SSLContextBuilder.useProtocol, org.apache.http.conn.ssl.SSLContextBuilder.setSecureRandom, java.lang.String.toCharArray, org.apache.http.conn.ssl.SSLContextBuilder.loadKeyMaterial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(java.lang.String arg0, java.security.KeyStore arg1, java.lang.String arg2, java.security.KeyStore arg3, java.security.SecureRandom arg4, org.apache.http.conn.ssl.X509HostnameVerifier arg5) throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException, java.security.KeyStoreException, java.security.UnrecoverableKeyException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.conn.ssl.SSLContexts.custom, org.apache.http.conn.ssl.SSLContextBuilder.useProtocol, org.apache.http.conn.ssl.SSLContextBuilder.setSecureRandom, java.lang.String.toCharArray, org.apache.http.conn.ssl.SSLContextBuilder.loadKeyMaterial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(java.security.KeyStore arg0, java.lang.String arg1, java.security.KeyStore arg2) throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException, java.security.KeyStoreException, java.security.UnrecoverableKeyException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.conn.ssl.SSLContexts.custom, java.lang.String.toCharArray, org.apache.http.conn.ssl.SSLContextBuilder.loadKeyMaterial, org.apache.http.conn.ssl.SSLContextBuilder.loadTrustMaterial, org.apache.http.conn.ssl.SSLContextBuilder.build
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(java.security.KeyStore arg0, java.lang.String arg1) throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException, java.security.KeyStoreException, java.security.UnrecoverableKeyException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.conn.ssl.SSLContexts.custom, java.lang.String.toCharArray, org.apache.http.conn.ssl.SSLContextBuilder.loadKeyMaterial, org.apache.http.conn.ssl.SSLContextBuilder.build, org.apache.http.conn.ssl.SSLSocketFactory.<init>
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(java.security.KeyStore arg0) throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException, java.security.KeyStoreException, java.security.UnrecoverableKeyException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.conn.ssl.SSLContexts.custom, org.apache.http.conn.ssl.SSLContextBuilder.loadTrustMaterial, org.apache.http.conn.ssl.SSLContextBuilder.build, org.apache.http.conn.ssl.SSLSocketFactory.<init>
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(org.apache.http.conn.ssl.TrustStrategy arg0, org.apache.http.conn.ssl.X509HostnameVerifier arg1) throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException, java.security.KeyStoreException, java.security.UnrecoverableKeyException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.conn.ssl.SSLContexts.custom, org.apache.http.conn.ssl.SSLContextBuilder.loadTrustMaterial, org.apache.http.conn.ssl.SSLContextBuilder.build, org.apache.http.conn.ssl.SSLSocketFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(org.apache.http.conn.ssl.TrustStrategy arg0) throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException, java.security.KeyStoreException, java.security.UnrecoverableKeyException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.conn.ssl.SSLContexts.custom, org.apache.http.conn.ssl.SSLContextBuilder.loadTrustMaterial, org.apache.http.conn.ssl.SSLContextBuilder.build, org.apache.http.conn.ssl.SSLSocketFactory.<init>
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(javax.net.ssl.SSLContext arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.ssl.SSLSocketFactory.<init>
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(javax.net.ssl.SSLContext arg0, org.apache.http.conn.scheme.HostNameResolver arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, javax.net.ssl.SSLContext.getSocketFactory
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.socketfactory, org.apache.http.conn.ssl.SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER, org.apache.http.conn.ssl.SSLSocketFactory.hostnameVerifier, org.apache.http.conn.ssl.SSLSocketFactory.nameResolver, org.apache.http.conn.ssl.SSLSocketFactory.supportedProtocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(javax.net.ssl.SSLContext arg0, org.apache.http.conn.ssl.X509HostnameVerifier arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "SSL context"
        // Вызовы методов: org.apache.http.util.Args.notNull, javax.net.ssl.SSLContext.getSocketFactory, org.apache.http.conn.ssl.SSLSocketFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(javax.net.ssl.SSLContext arg0, java.lang.String[] arg1, java.lang.String[] arg2, org.apache.http.conn.ssl.X509HostnameVerifier arg3) {
        // Байткод инструкций: 11
        // Строковые константы: "SSL context"
        // Вызовы методов: org.apache.http.util.Args.notNull, javax.net.ssl.SSLContext.getSocketFactory, org.apache.http.conn.ssl.SSLSocketFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(javax.net.ssl.SSLSocketFactory arg0, org.apache.http.conn.ssl.X509HostnameVerifier arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.conn.ssl.SSLSocketFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLSocketFactory(javax.net.ssl.SSLSocketFactory arg0, java.lang.String[] arg1, java.lang.String[] arg2, org.apache.http.conn.ssl.X509HostnameVerifier arg3) {
        // Байткод инструкций: 27
        // Строковые константы: "SSL socket factory"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.socketfactory, org.apache.http.conn.ssl.SSLSocketFactory.supportedProtocols, org.apache.http.conn.ssl.SSLSocketFactory.supportedCipherSuites, org.apache.http.conn.ssl.SSLSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER, org.apache.http.conn.ssl.SSLSocketFactory.hostnameVerifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.Socket createSocket(org.apache.http.params.HttpParams arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.ssl.SSLSocketFactory.createSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket createSocket() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.ssl.SSLSocketFactory.createSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket connectSocket(java.net.Socket arg0, java.net.InetSocketAddress arg1, java.net.InetSocketAddress arg2, org.apache.http.params.HttpParams arg3) throws java.io.IOException, java.net.UnknownHostException, org.apache.http.conn.ConnectTimeoutException {
        // Байткод инструкций: 39
        // Строковые константы: "Remote address", "HTTP parameters", "https"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.conn.HttpInetSocketAddress.getHttpHost, java.net.InetSocketAddress.getHostName, java.net.InetSocketAddress.getPort, org.apache.http.HttpHost.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSecure(java.net.Socket arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 20
        // Строковые константы: "Socket", "Socket not created by this fac...", "Socket is closed"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Asserts.check, java.net.Socket.isClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.net.Socket createLayeredSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, org.apache.http.params.HttpParams arg3) throws java.io.IOException, java.net.UnknownHostException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.conn.ssl.SSLSocketFactory.createLayeredSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket createLayeredSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, boolean arg3) throws java.io.IOException, java.net.UnknownHostException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.conn.ssl.SSLSocketFactory.createLayeredSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setHostnameVerifier(org.apache.http.conn.ssl.X509HostnameVerifier arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "Hostname verifier"
        // Вызовы методов: org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.hostnameVerifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.ssl.X509HostnameVerifier getHostnameVerifier() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.hostnameVerifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket connectSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, java.net.InetAddress arg3, int arg4, org.apache.http.params.HttpParams arg5) throws java.io.IOException, java.net.UnknownHostException, org.apache.http.conn.ConnectTimeoutException {
        // Байткод инструкций: 52
        // Вызовы методов: org.apache.http.conn.scheme.HostNameResolver.resolve, java.net.InetAddress.getByName, java.net.InetSocketAddress.<init>, org.apache.http.HttpHost.<init>, org.apache.http.conn.HttpInetSocketAddress.<init> и другие...
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.nameResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket createSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, boolean arg3) throws java.io.IOException, java.net.UnknownHostException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.conn.ssl.SSLSocketFactory.createLayeredSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void prepareSocket(javax.net.ssl.SSLSocket arg0) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void internalPrepareSocket(javax.net.ssl.SSLSocket arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: javax.net.ssl.SSLSocket.setEnabledProtocols, javax.net.ssl.SSLSocket.setEnabledCipherSuites, org.apache.http.conn.ssl.SSLSocketFactory.prepareSocket
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.supportedProtocols, org.apache.http.conn.ssl.SSLSocketFactory.supportedCipherSuites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.Socket createSocket(org.apache.http.protocol.HttpContext arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: javax.net.ssl.SSLSocketFactory.createSocket, org.apache.http.conn.ssl.SSLSocketFactory.internalPrepareSocket
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.socketfactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket connectSocket(int arg0, java.net.Socket arg1, org.apache.http.HttpHost arg2, java.net.InetSocketAddress arg3, java.net.InetSocketAddress arg4, org.apache.http.protocol.HttpContext arg5) throws java.io.IOException {
        // Байткод инструкций: 68
        // Строковые константы: "HTTP host", "Remote address"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.conn.ssl.SSLSocketFactory.createSocket, java.net.Socket.bind, java.net.Socket.connect, java.net.Socket.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket createLayeredSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, org.apache.http.protocol.HttpContext arg3) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: javax.net.ssl.SSLSocketFactory.createSocket, org.apache.http.conn.ssl.SSLSocketFactory.internalPrepareSocket, javax.net.ssl.SSLSocket.startHandshake, org.apache.http.conn.ssl.SSLSocketFactory.verifyHostname
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.socketfactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void verifyHostname(javax.net.ssl.SSLSocket arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.conn.ssl.X509HostnameVerifier.verify, javax.net.ssl.SSLSocket.close
        // Доступ к полям: org.apache.http.conn.ssl.SSLSocketFactory.hostnameVerifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

package org.apache.http.conn.ssl;

// Декомпилировано с демаппингом из: org/apache/http/conn/ssl/SSLConnectionSocketFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SSLConnectionSocketFactory implements org.apache.http.conn.socket.LayeredConnectionSocketFactory {

    // ========== ПОЛЯ ==========
    public static final java.lang.String TLS = "TLS";
    public static final java.lang.String SSL = "SSL";
    public static final java.lang.String SSLV2 = "SSLv2";
    public static final org.apache.http.conn.ssl.X509HostnameVerifier ALLOW_ALL_HOSTNAME_VERIFIER;
    public static final org.apache.http.conn.ssl.X509HostnameVerifier BROWSER_COMPATIBLE_HOSTNAME_VERIFIER;
    public static final org.apache.http.conn.ssl.X509HostnameVerifier STRICT_HOSTNAME_VERIFIER;
    private final javax.net.ssl.SSLSocketFactory socketfactory;
    private final org.apache.http.conn.ssl.X509HostnameVerifier hostnameVerifier;
    private final java.lang.String[] supportedProtocols;
    private final java.lang.String[] supportedCipherSuites;

    // ========== МЕТОДЫ ==========

    public static org.apache.http.conn.ssl.SSLConnectionSocketFactory getSocketFactory() throws org.apache.http.conn.ssl.SSLInitializationException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.conn.ssl.SSLContexts.createDefault, org.apache.http.conn.ssl.SSLConnectionSocketFactory.<init>
        // Доступ к полям: org.apache.http.conn.ssl.SSLConnectionSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER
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

    public static org.apache.http.conn.ssl.SSLConnectionSocketFactory getSystemSocketFactory() throws org.apache.http.conn.ssl.SSLInitializationException {
        // Байткод инструкций: 13
        // Строковые константы: "https.protocols", "https.cipherSuites"
        // Вызовы методов: javax.net.ssl.SSLSocketFactory.getDefault, java.lang.System.getProperty, org.apache.http.conn.ssl.SSLConnectionSocketFactory.split, org.apache.http.conn.ssl.SSLConnectionSocketFactory.<init>
        // Доступ к полям: org.apache.http.conn.ssl.SSLConnectionSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public SSLConnectionSocketFactory(javax.net.ssl.SSLContext arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.ssl.SSLConnectionSocketFactory.<init>
        // Доступ к полям: org.apache.http.conn.ssl.SSLConnectionSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLConnectionSocketFactory(javax.net.ssl.SSLContext arg0, org.apache.http.conn.ssl.X509HostnameVerifier arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "SSL context"
        // Вызовы методов: org.apache.http.util.Args.notNull, javax.net.ssl.SSLContext.getSocketFactory, org.apache.http.conn.ssl.SSLConnectionSocketFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLConnectionSocketFactory(javax.net.ssl.SSLContext arg0, java.lang.String[] arg1, java.lang.String[] arg2, org.apache.http.conn.ssl.X509HostnameVerifier arg3) {
        // Байткод инструкций: 11
        // Строковые константы: "SSL context"
        // Вызовы методов: org.apache.http.util.Args.notNull, javax.net.ssl.SSLContext.getSocketFactory, org.apache.http.conn.ssl.SSLConnectionSocketFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLConnectionSocketFactory(javax.net.ssl.SSLSocketFactory arg0, org.apache.http.conn.ssl.X509HostnameVerifier arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.conn.ssl.SSLConnectionSocketFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SSLConnectionSocketFactory(javax.net.ssl.SSLSocketFactory arg0, java.lang.String[] arg1, java.lang.String[] arg2, org.apache.http.conn.ssl.X509HostnameVerifier arg3) {
        // Байткод инструкций: 24
        // Строковые константы: "SSL socket factory"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.conn.ssl.SSLConnectionSocketFactory.socketfactory, org.apache.http.conn.ssl.SSLConnectionSocketFactory.supportedProtocols, org.apache.http.conn.ssl.SSLConnectionSocketFactory.supportedCipherSuites, org.apache.http.conn.ssl.SSLConnectionSocketFactory.BROWSER_COMPATIBLE_HOSTNAME_VERIFIER, org.apache.http.conn.ssl.SSLConnectionSocketFactory.hostnameVerifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void prepareSocket(javax.net.ssl.SSLSocket arg0) throws java.io.IOException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.Socket createSocket(org.apache.http.protocol.HttpContext arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: javax.net.SocketFactory.getDefault, javax.net.SocketFactory.createSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket connectSocket(int arg0, java.net.Socket arg1, org.apache.http.HttpHost arg2, java.net.InetSocketAddress arg3, java.net.InetSocketAddress arg4, org.apache.http.protocol.HttpContext arg5) throws java.io.IOException {
        // Байткод инструкций: 68
        // Строковые константы: "HTTP host", "Remote address"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.conn.ssl.SSLConnectionSocketFactory.createSocket, java.net.Socket.bind, java.net.Socket.connect, java.net.Socket.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket createLayeredSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, org.apache.http.protocol.HttpContext arg3) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: javax.net.ssl.SSLSocketFactory.createSocket, javax.net.ssl.SSLSocket.setEnabledProtocols, javax.net.ssl.SSLSocket.setEnabledCipherSuites, org.apache.http.conn.ssl.SSLConnectionSocketFactory.prepareSocket, javax.net.ssl.SSLSocket.startHandshake
        // Доступ к полям: org.apache.http.conn.ssl.SSLConnectionSocketFactory.socketfactory, org.apache.http.conn.ssl.SSLConnectionSocketFactory.supportedProtocols, org.apache.http.conn.ssl.SSLConnectionSocketFactory.supportedCipherSuites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.conn.ssl.X509HostnameVerifier getHostnameVerifier() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.ssl.SSLConnectionSocketFactory.hostnameVerifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void verifyHostname(javax.net.ssl.SSLSocket arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.conn.ssl.X509HostnameVerifier.verify, javax.net.ssl.SSLSocket.close
        // Доступ к полям: org.apache.http.conn.ssl.SSLConnectionSocketFactory.hostnameVerifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

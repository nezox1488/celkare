package org.apache.http.conn.ssl;

// Декомпилировано с демаппингом из: org/apache/http/conn/ssl/X509HostnameVerifier.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface X509HostnameVerifier implements javax.net.ssl.HostnameVerifier {

    // ========== МЕТОДЫ ==========

    public abstract void verify(java.lang.String arg0, javax.net.ssl.SSLSocket arg1) throws java.io.IOException;

    public abstract void verify(java.lang.String arg0, java.security.cert.X509Certificate arg1) throws javax.net.ssl.SSLException;

    public abstract void verify(java.lang.String arg0, java.lang.String[] arg1, java.lang.String[] arg2) throws javax.net.ssl.SSLException;

}

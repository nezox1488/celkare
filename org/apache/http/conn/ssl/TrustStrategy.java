package org.apache.http.conn.ssl;

// Декомпилировано с демаппингом из: org/apache/http/conn/ssl/TrustStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface TrustStrategy {

    // ========== МЕТОДЫ ==========

    public abstract boolean isTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1) throws java.security.cert.CertificateException;

}

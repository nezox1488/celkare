package org.apache.http.conn.ssl;

// Декомпилировано с демаппингом из: org/apache/http/conn/ssl/SSLContextBuilder$TrustManagerDelegate.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class SSLContextBuilder$TrustManagerDelegate implements javax.net.ssl.X509TrustManager {

    // ========== ПОЛЯ ==========
    private final javax.net.ssl.X509TrustManager trustManager;
    private final org.apache.http.conn.ssl.TrustStrategy trustStrategy;

    // ========== МЕТОДЫ ==========

    SSLContextBuilder$TrustManagerDelegate(javax.net.ssl.X509TrustManager arg0, org.apache.http.conn.ssl.TrustStrategy arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder$TrustManagerDelegate.trustManager, org.apache.http.conn.ssl.SSLContextBuilder$TrustManagerDelegate.trustStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkClientTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1) throws java.security.cert.CertificateException {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.X509TrustManager.checkClientTrusted
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder$TrustManagerDelegate.trustManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkServerTrusted(java.security.cert.X509Certificate[] arg0, java.lang.String arg1) throws java.security.cert.CertificateException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.conn.ssl.TrustStrategy.isTrusted, javax.net.ssl.X509TrustManager.checkServerTrusted
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder$TrustManagerDelegate.trustStrategy, org.apache.http.conn.ssl.SSLContextBuilder$TrustManagerDelegate.trustManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.security.cert.X509Certificate[] getAcceptedIssuers() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.net.ssl.X509TrustManager.getAcceptedIssuers
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder$TrustManagerDelegate.trustManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

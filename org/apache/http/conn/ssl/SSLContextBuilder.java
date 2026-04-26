package org.apache.http.conn.ssl;

// Декомпилировано с демаппингом из: org/apache/http/conn/ssl/SSLContextBuilder.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SSLContextBuilder {

    // ========== ПОЛЯ ==========
    static final java.lang.String TLS = "TLS";
    static final java.lang.String SSL = "SSL";
    private java.lang.String protocol;
    private java.util.Set keymanagers;
    private java.util.Set trustmanagers;
    private java.security.SecureRandom secureRandom;

    // ========== МЕТОДЫ ==========

    public SSLContextBuilder() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder.keymanagers, org.apache.http.conn.ssl.SSLContextBuilder.trustmanagers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.ssl.SSLContextBuilder useTLS() {
        // Байткод инструкций: 5
        // Строковые константы: "TLS"
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ssl.SSLContextBuilder useSSL() {
        // Байткод инструкций: 5
        // Строковые константы: "SSL"
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ssl.SSLContextBuilder useProtocol(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ssl.SSLContextBuilder setSecureRandom(java.security.SecureRandom arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder.secureRandom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ssl.SSLContextBuilder loadTrustMaterial(java.security.KeyStore arg0, org.apache.http.conn.ssl.TrustStrategy arg1) throws java.security.NoSuchAlgorithmException, java.security.KeyStoreException {
        // Байткод инструкций: 65
        // Вызовы методов: javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm, javax.net.ssl.TrustManagerFactory.getInstance, javax.net.ssl.TrustManagerFactory.init, javax.net.ssl.TrustManagerFactory.getTrustManagers, org.apache.http.conn.ssl.SSLContextBuilder$TrustManagerDelegate.<init> и другие...
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder.trustmanagers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ssl.SSLContextBuilder loadTrustMaterial(java.security.KeyStore arg0) throws java.security.NoSuchAlgorithmException, java.security.KeyStoreException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.ssl.SSLContextBuilder.loadTrustMaterial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ssl.SSLContextBuilder loadKeyMaterial(java.security.KeyStore arg0, char[] arg1) throws java.security.NoSuchAlgorithmException, java.security.KeyStoreException, java.security.UnrecoverableKeyException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.conn.ssl.SSLContextBuilder.loadKeyMaterial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ssl.SSLContextBuilder loadKeyMaterial(java.security.KeyStore arg0, char[] arg1, org.apache.http.conn.ssl.PrivateKeyStrategy arg2) throws java.security.NoSuchAlgorithmException, java.security.KeyStoreException, java.security.UnrecoverableKeyException {
        // Байткод инструкций: 66
        // Вызовы методов: javax.net.ssl.KeyManagerFactory.getDefaultAlgorithm, javax.net.ssl.KeyManagerFactory.getInstance, javax.net.ssl.KeyManagerFactory.init, javax.net.ssl.KeyManagerFactory.getKeyManagers, org.apache.http.conn.ssl.SSLContextBuilder$KeyManagerDelegate.<init> и другие...
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder.keymanagers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLContext build() throws java.security.NoSuchAlgorithmException, java.security.KeyManagementException {
        // Байткод инструкций: 49
        // Строковые константы: "TLS"
        // Вызовы методов: javax.net.ssl.SSLContext.getInstance, java.util.Set.isEmpty, java.util.Set.size, java.util.Set.toArray, javax.net.ssl.SSLContext.init
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder.protocol, org.apache.http.conn.ssl.SSLContextBuilder.keymanagers, org.apache.http.conn.ssl.SSLContextBuilder.trustmanagers, org.apache.http.conn.ssl.SSLContextBuilder.secureRandom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

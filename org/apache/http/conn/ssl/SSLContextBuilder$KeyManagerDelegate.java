package org.apache.http.conn.ssl;

// Декомпилировано с демаппингом из: org/apache/http/conn/ssl/SSLContextBuilder$KeyManagerDelegate.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class SSLContextBuilder$KeyManagerDelegate implements javax.net.ssl.X509KeyManager {

    // ========== ПОЛЯ ==========
    private final javax.net.ssl.X509KeyManager keyManager;
    private final org.apache.http.conn.ssl.PrivateKeyStrategy aliasStrategy;

    // ========== МЕТОДЫ ==========

    SSLContextBuilder$KeyManagerDelegate(javax.net.ssl.X509KeyManager arg0, org.apache.http.conn.ssl.PrivateKeyStrategy arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder$KeyManagerDelegate.keyManager, org.apache.http.conn.ssl.SSLContextBuilder$KeyManagerDelegate.aliasStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getClientAliases(java.lang.String arg0, java.security.Principal[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.X509KeyManager.getClientAliases
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder$KeyManagerDelegate.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String chooseClientAlias(java.lang.String[] arg0, java.security.Principal[] arg1, java.net.Socket arg2) {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.HashMap.<init>, javax.net.ssl.X509KeyManager.getClientAliases, javax.net.ssl.X509KeyManager.getCertificateChain, org.apache.http.conn.ssl.PrivateKeyDetails.<init>, java.util.Map.put и другие...
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder$KeyManagerDelegate.keyManager, org.apache.http.conn.ssl.SSLContextBuilder$KeyManagerDelegate.aliasStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getServerAliases(java.lang.String arg0, java.security.Principal[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javax.net.ssl.X509KeyManager.getServerAliases
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder$KeyManagerDelegate.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String chooseServerAlias(java.lang.String arg0, java.security.Principal[] arg1, java.net.Socket arg2) {
        // Байткод инструкций: 48
        // Вызовы методов: java.util.HashMap.<init>, javax.net.ssl.X509KeyManager.getServerAliases, javax.net.ssl.X509KeyManager.getCertificateChain, org.apache.http.conn.ssl.PrivateKeyDetails.<init>, java.util.Map.put
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder$KeyManagerDelegate.keyManager, org.apache.http.conn.ssl.SSLContextBuilder$KeyManagerDelegate.aliasStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.cert.X509Certificate[] getCertificateChain(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javax.net.ssl.X509KeyManager.getCertificateChain
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder$KeyManagerDelegate.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.security.PrivateKey getPrivateKey(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javax.net.ssl.X509KeyManager.getPrivateKey
        // Доступ к полям: org.apache.http.conn.ssl.SSLContextBuilder$KeyManagerDelegate.keyManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

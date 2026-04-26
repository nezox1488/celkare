package org.apache.http.conn.ssl;

// Декомпилировано с демаппингом из: org/apache/http/conn/ssl/SSLContexts.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SSLContexts {

    // ========== МЕТОДЫ ==========

    public SSLContexts() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javax.net.ssl.SSLContext createDefault() throws org.apache.http.conn.ssl.SSLInitializationException {
        // Байткод инструкций: 30
        // Строковые константы: "TLS"
        // Вызовы методов: javax.net.ssl.SSLContext.getInstance, javax.net.ssl.SSLContext.init, java.security.NoSuchAlgorithmException.getMessage, org.apache.http.conn.ssl.SSLInitializationException.<init>, java.security.KeyManagementException.getMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javax.net.ssl.SSLContext createSystemDefault() throws org.apache.http.conn.ssl.SSLInitializationException {
        // Байткод инструкций: 9
        // Строковые константы: "Default"
        // Вызовы методов: javax.net.ssl.SSLContext.getInstance, org.apache.http.conn.ssl.SSLContexts.createDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.conn.ssl.SSLContextBuilder custom() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.conn.ssl.SSLContextBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

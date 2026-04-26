package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/ConnectTimeoutException.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ConnectTimeoutException extends java.io.InterruptedIOException {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -4816682903149535989;
    private final org.apache.http.HttpHost host;

    // ========== МЕТОДЫ ==========

    public ConnectTimeoutException() {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.InterruptedIOException.<init>
        // Доступ к полям: org.apache.http.conn.ConnectTimeoutException.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ConnectTimeoutException(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.InterruptedIOException.<init>
        // Доступ к полям: org.apache.http.conn.ConnectTimeoutException.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ConnectTimeoutException(java.io.IOException arg0, org.apache.http.HttpHost arg1, java.net.InetAddress[] arg2) {
        // Байткод инструкций: 63
        // Строковые константы: "Connect to ", "remote host", " " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.HttpHost.toHostString, java.util.Arrays.asList, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.conn.ConnectTimeoutException.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpHost getHost() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.ConnectTimeoutException.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

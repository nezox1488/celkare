package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/HttpInetSocketAddress.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpInetSocketAddress extends java.net.InetSocketAddress {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6650701828361907957;
    private final org.apache.http.HttpHost httphost;

    // ========== МЕТОДЫ ==========

    public HttpInetSocketAddress(org.apache.http.HttpHost arg0, java.net.InetAddress arg1, int arg2) {
        // Байткод инструкций: 12
        // Строковые константы: "HTTP host"
        // Вызовы методов: java.net.InetSocketAddress.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.conn.HttpInetSocketAddress.httphost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpHost getHttpHost() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.HttpInetSocketAddress.httphost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 14
        // Строковые константы: ":"
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.http.HttpHost.getHostName, java.lang.StringBuilder.append, org.apache.http.conn.HttpInetSocketAddress.getPort, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.conn.HttpInetSocketAddress.httphost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

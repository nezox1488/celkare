package org.apache.http.conn.scheme;

// Декомпилировано с демаппингом из: org/apache/http/conn/scheme/SchemeLayeredSocketFactoryAdaptor2.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class SchemeLayeredSocketFactoryAdaptor2 implements org.apache.http.conn.scheme.SchemeLayeredSocketFactory {

    // ========== ПОЛЯ ==========
    private final org.apache.http.conn.scheme.LayeredSchemeSocketFactory factory;

    // ========== МЕТОДЫ ==========

    SchemeLayeredSocketFactoryAdaptor2(org.apache.http.conn.scheme.LayeredSchemeSocketFactory arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.conn.scheme.SchemeLayeredSocketFactoryAdaptor2.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.Socket createSocket(org.apache.http.params.HttpParams arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.scheme.LayeredSchemeSocketFactory.createSocket
        // Доступ к полям: org.apache.http.conn.scheme.SchemeLayeredSocketFactoryAdaptor2.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket connectSocket(java.net.Socket arg0, java.net.InetSocketAddress arg1, java.net.InetSocketAddress arg2, org.apache.http.params.HttpParams arg3) throws java.io.IOException, java.net.UnknownHostException, org.apache.http.conn.ConnectTimeoutException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.conn.scheme.LayeredSchemeSocketFactory.connectSocket
        // Доступ к полям: org.apache.http.conn.scheme.SchemeLayeredSocketFactoryAdaptor2.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSecure(java.net.Socket arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.scheme.LayeredSchemeSocketFactory.isSecure
        // Доступ к полям: org.apache.http.conn.scheme.SchemeLayeredSocketFactoryAdaptor2.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.net.Socket createLayeredSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, org.apache.http.params.HttpParams arg3) throws java.io.IOException, java.net.UnknownHostException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.conn.scheme.LayeredSchemeSocketFactory.createLayeredSocket
        // Доступ к полям: org.apache.http.conn.scheme.SchemeLayeredSocketFactoryAdaptor2.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

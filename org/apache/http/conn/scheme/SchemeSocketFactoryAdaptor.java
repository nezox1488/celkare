package org.apache.http.conn.scheme;

// Декомпилировано с демаппингом из: org/apache/http/conn/scheme/SchemeSocketFactoryAdaptor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class SchemeSocketFactoryAdaptor implements org.apache.http.conn.scheme.SchemeSocketFactory {

    // ========== ПОЛЯ ==========
    private final org.apache.http.conn.scheme.SocketFactory factory;

    // ========== МЕТОДЫ ==========

    SchemeSocketFactoryAdaptor(org.apache.http.conn.scheme.SocketFactory arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.conn.scheme.SchemeSocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.Socket connectSocket(java.net.Socket arg0, java.net.InetSocketAddress arg1, java.net.InetSocketAddress arg2, org.apache.http.params.HttpParams arg3) throws java.io.IOException, java.net.UnknownHostException, org.apache.http.conn.ConnectTimeoutException {
        // Байткод инструкций: 29
        // Вызовы методов: java.net.InetSocketAddress.getHostName, java.net.InetSocketAddress.getPort, java.net.InetSocketAddress.getAddress, org.apache.http.conn.scheme.SocketFactory.connectSocket
        // Доступ к полям: org.apache.http.conn.scheme.SchemeSocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket createSocket(org.apache.http.params.HttpParams arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.conn.scheme.SocketFactory.createSocket
        // Доступ к полям: org.apache.http.conn.scheme.SchemeSocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSecure(java.net.Socket arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.scheme.SocketFactory.isSecure
        // Доступ к полям: org.apache.http.conn.scheme.SchemeSocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.conn.scheme.SocketFactory getFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.scheme.SchemeSocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: org.apache.http.conn.scheme.SchemeSocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: org.apache.http.conn.scheme.SchemeSocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

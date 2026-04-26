package org.apache.http.conn.scheme;

// Декомпилировано с демаппингом из: org/apache/http/conn/scheme/SocketFactoryAdaptor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class SocketFactoryAdaptor implements org.apache.http.conn.scheme.SocketFactory {

    // ========== ПОЛЯ ==========
    private final org.apache.http.conn.scheme.SchemeSocketFactory factory;

    // ========== МЕТОДЫ ==========

    SocketFactoryAdaptor(org.apache.http.conn.scheme.SchemeSocketFactory arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.conn.scheme.SocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.Socket createSocket() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.params.BasicHttpParams.<init>, org.apache.http.conn.scheme.SchemeSocketFactory.createSocket
        // Доступ к полям: org.apache.http.conn.scheme.SocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket connectSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, java.net.InetAddress arg3, int arg4, org.apache.http.params.HttpParams arg5) throws java.io.IOException, java.net.UnknownHostException, org.apache.http.conn.ConnectTimeoutException {
        // Байткод инструкций: 37
        // Вызовы методов: java.net.InetSocketAddress.<init>, java.net.InetAddress.getByName, org.apache.http.conn.scheme.SchemeSocketFactory.connectSocket
        // Доступ к полям: org.apache.http.conn.scheme.SocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSecure(java.net.Socket arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.scheme.SchemeSocketFactory.isSecure
        // Доступ к полям: org.apache.http.conn.scheme.SocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.conn.scheme.SchemeSocketFactory getFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.scheme.SocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: org.apache.http.conn.scheme.SocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: org.apache.http.conn.scheme.SocketFactoryAdaptor.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

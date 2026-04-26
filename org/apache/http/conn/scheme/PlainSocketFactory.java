package org.apache.http.conn.scheme;

// Декомпилировано с демаппингом из: org/apache/http/conn/scheme/PlainSocketFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class PlainSocketFactory implements org.apache.http.conn.scheme.SocketFactory, org.apache.http.conn.scheme.SchemeSocketFactory {

    // ========== ПОЛЯ ==========
    private final org.apache.http.conn.scheme.HostNameResolver nameResolver;

    // ========== МЕТОДЫ ==========

    public static org.apache.http.conn.scheme.PlainSocketFactory getSocketFactory() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.conn.scheme.PlainSocketFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public PlainSocketFactory(org.apache.http.conn.scheme.HostNameResolver arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.conn.scheme.PlainSocketFactory.nameResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PlainSocketFactory() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.conn.scheme.PlainSocketFactory.nameResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.Socket createSocket(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.Socket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket createSocket() {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.Socket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket connectSocket(java.net.Socket arg0, java.net.InetSocketAddress arg1, java.net.InetSocketAddress arg2, org.apache.http.params.HttpParams arg3) throws java.io.IOException, org.apache.http.conn.ConnectTimeoutException {
        // Байткод инструкций: 61
        // Строковые константы: "Remote address", "HTTP parameters", "Connect to " и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.conn.scheme.PlainSocketFactory.createSocket, org.apache.http.params.HttpConnectionParams.getSoReuseaddr, java.net.Socket.setReuseAddress, java.net.Socket.bind и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isSecure(java.net.Socket arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.net.Socket connectSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, java.net.InetAddress arg3, int arg4, org.apache.http.params.HttpParams arg5) throws java.io.IOException, java.net.UnknownHostException, org.apache.http.conn.ConnectTimeoutException {
        // Байткод инструкций: 47
        // Вызовы методов: java.net.InetSocketAddress.<init>, org.apache.http.conn.scheme.HostNameResolver.resolve, java.net.InetAddress.getByName, org.apache.http.conn.scheme.PlainSocketFactory.connectSocket
        // Доступ к полям: org.apache.http.conn.scheme.PlainSocketFactory.nameResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

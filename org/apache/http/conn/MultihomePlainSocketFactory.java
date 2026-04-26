package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/MultihomePlainSocketFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class MultihomePlainSocketFactory implements org.apache.http.conn.scheme.SocketFactory {

    // ========== ПОЛЯ ==========
    private static final org.apache.http.conn.MultihomePlainSocketFactory DEFAULT_FACTORY;

    // ========== МЕТОДЫ ==========

    public static org.apache.http.conn.MultihomePlainSocketFactory getSocketFactory() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.http.conn.MultihomePlainSocketFactory.DEFAULT_FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MultihomePlainSocketFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.Socket createSocket() {
        // Байткод инструкций: 4
        // Вызовы методов: java.net.Socket.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.Socket connectSocket(java.net.Socket arg0, java.lang.String arg1, int arg2, java.net.InetAddress arg3, int arg4, org.apache.http.params.HttpParams arg5) throws java.io.IOException {
        // Байткод инструкций: 113
        // Строковые константы: "Target host", "HTTP parameters", "Connect to " и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.conn.MultihomePlainSocketFactory.createSocket, java.net.InetSocketAddress.<init>, java.net.Socket.bind, org.apache.http.params.HttpConnectionParams.getConnectionTimeout и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isSecure(java.net.Socket arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 16
        // Строковые константы: "Socket", "Socket is closed"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.net.Socket.isClosed, org.apache.http.util.Asserts.check
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

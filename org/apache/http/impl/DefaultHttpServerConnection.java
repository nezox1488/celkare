package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/DefaultHttpServerConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultHttpServerConnection extends org.apache.http.impl.SocketHttpServerConnection {

    // ========== МЕТОДЫ ==========

    public DefaultHttpServerConnection() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.SocketHttpServerConnection.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(java.net.Socket arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException {
        // Байткод инструкций: 64
        // Строковые константы: "Socket", "HTTP parameters", "http.tcp.nodelay" и еще 3
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.DefaultHttpServerConnection.assertNotOpen, org.apache.http.params.HttpParams.getBooleanParameter, java.net.Socket.setTcpNoDelay, org.apache.http.params.HttpParams.getIntParameter и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

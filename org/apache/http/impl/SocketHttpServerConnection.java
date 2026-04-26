package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/SocketHttpServerConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SocketHttpServerConnection extends org.apache.http.impl.AbstractHttpServerConnection implements org.apache.http.HttpInetConnection {

    // ========== ПОЛЯ ==========
    private volatile boolean open;
    private volatile java.net.Socket socket;

    // ========== МЕТОДЫ ==========

    public SocketHttpServerConnection() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.AbstractHttpServerConnection.<init>
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void assertNotOpen() {
        // Байткод инструкций: 11
        // Строковые константы: "Connection is already open"
        // Вызовы методов: org.apache.http.util.Asserts.check
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void assertOpen() {
        // Байткод инструкций: 5
        // Строковые константы: "Connection is not open"
        // Вызовы методов: org.apache.http.util.Asserts.check
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.io.SessionInputBuffer createSessionInputBuffer(java.net.Socket arg0, int arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.SocketInputBuffer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.io.SessionOutputBuffer createSessionOutputBuffer(java.net.Socket arg0, int arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.SocketOutputBuffer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void bind(java.net.Socket arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException {
        // Байткод инструкций: 33
        // Строковые константы: "Socket", "HTTP parameters", "http.socket.buffer-size"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.params.HttpParams.getIntParameter, org.apache.http.impl.SocketHttpServerConnection.createSessionInputBuffer, org.apache.http.impl.SocketHttpServerConnection.createSessionOutputBuffer, org.apache.http.impl.SocketHttpServerConnection.init
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.socket, org.apache.http.impl.SocketHttpServerConnection.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.net.Socket getSocket() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.net.InetAddress getLocalAddress() {
        // Байткод инструкций: 10
        // Вызовы методов: java.net.Socket.getLocalAddress
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getLocalPort() {
        // Байткод инструкций: 10
        // Вызовы методов: java.net.Socket.getLocalPort
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.net.InetAddress getRemoteAddress() {
        // Байткод инструкций: 10
        // Вызовы методов: java.net.Socket.getInetAddress
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRemotePort() {
        // Байткод инструкций: 10
        // Вызовы методов: java.net.Socket.getPort
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setSocketTimeout(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.SocketHttpServerConnection.assertOpen, java.net.Socket.setSoTimeout
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSocketTimeout() {
        // Байткод инструкций: 16
        // Вызовы методов: java.net.Socket.getSoTimeout
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void shutdown() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.net.Socket.close
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.open, org.apache.http.impl.SocketHttpServerConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 48
        // Вызовы методов: org.apache.http.impl.SocketHttpServerConnection.doFlush, java.net.Socket.shutdownOutput, java.net.Socket.shutdownInput, java.net.Socket.close
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.open, org.apache.http.impl.SocketHttpServerConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void formatAddress(java.lang.StringBuilder arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: java.net.InetSocketAddress.getAddress, java.net.InetAddress.getHostAddress, java.lang.StringBuilder.append, java.net.InetSocketAddress.getPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 37
        // Строковые константы: "<->"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.net.Socket.getRemoteSocketAddress, java.net.Socket.getLocalSocketAddress, org.apache.http.impl.SocketHttpServerConnection.formatAddress, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.http.impl.SocketHttpServerConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

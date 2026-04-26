package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/SocketInputBuffer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SocketInputBuffer extends org.apache.http.impl.io.AbstractSessionInputBuffer implements org.apache.http.io.EofSensor {

    // ========== ПОЛЯ ==========
    private final java.net.Socket socket;
    private boolean eof;

    // ========== МЕТОДЫ ==========

    public SocketInputBuffer(java.net.Socket arg0, int arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException {
        // Байткод инструкций: 33
        // Строковые константы: "Socket"
        // Вызовы методов: org.apache.http.impl.io.AbstractSessionInputBuffer.<init>, org.apache.http.util.Args.notNull, java.net.Socket.getReceiveBufferSize, java.net.Socket.getInputStream, org.apache.http.impl.io.SocketInputBuffer.init
        // Доступ к полям: org.apache.http.impl.io.SocketInputBuffer.socket, org.apache.http.impl.io.SocketInputBuffer.eof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int fillBuffer() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.impl.io.AbstractSessionInputBuffer.fillBuffer
        // Доступ к полям: org.apache.http.impl.io.SocketInputBuffer.eof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isDataAvailable(int arg0) throws java.io.IOException {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.http.impl.io.SocketInputBuffer.hasBufferedData, java.net.Socket.getSoTimeout, java.net.Socket.setSoTimeout, org.apache.http.impl.io.SocketInputBuffer.fillBuffer
        // Доступ к полям: org.apache.http.impl.io.SocketInputBuffer.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEof() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.io.SocketInputBuffer.eof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

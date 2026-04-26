package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/LoggingSessionInputBuffer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class LoggingSessionInputBuffer implements org.apache.http.io.SessionInputBuffer, org.apache.http.io.EofSensor {

    // ========== ПОЛЯ ==========
    private final org.apache.http.io.SessionInputBuffer field42;
    private final org.apache.http.io.EofSensor eofSensor;
    private final org.apache.http.impl.conn.Wire wire;
    private final java.lang.String charset;

    // ========== МЕТОДЫ ==========

    public LoggingSessionInputBuffer(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.impl.conn.Wire arg1, java.lang.String arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>, java.nio.charset.Charset.name
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionInputBuffer.in, org.apache.http.impl.conn.LoggingSessionInputBuffer.eofSensor, org.apache.http.impl.conn.LoggingSessionInputBuffer.wire, org.apache.http.Consts.ASCII, org.apache.http.impl.conn.LoggingSessionInputBuffer.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LoggingSessionInputBuffer(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.impl.conn.Wire arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.LoggingSessionInputBuffer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDataAvailable(int arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.io.SessionInputBuffer.isDataAvailable
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionInputBuffer.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.io.SessionInputBuffer.read, org.apache.http.impl.conn.Wire.enabled, org.apache.http.impl.conn.Wire.input
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionInputBuffer.in, org.apache.http.impl.conn.LoggingSessionInputBuffer.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.io.SessionInputBuffer.read, org.apache.http.impl.conn.Wire.enabled, org.apache.http.impl.conn.Wire.input
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionInputBuffer.in, org.apache.http.impl.conn.LoggingSessionInputBuffer.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.http.io.SessionInputBuffer.read, org.apache.http.impl.conn.Wire.enabled, org.apache.http.impl.conn.Wire.input
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionInputBuffer.in, org.apache.http.impl.conn.LoggingSessionInputBuffer.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String readLine() throws java.io.IOException {
        // Байткод инструкций: 29
        // Строковые константы: "\n"
        // Вызовы методов: org.apache.http.io.SessionInputBuffer.readLine, org.apache.http.impl.conn.Wire.enabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionInputBuffer.in, org.apache.http.impl.conn.LoggingSessionInputBuffer.wire, org.apache.http.impl.conn.LoggingSessionInputBuffer.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int readLine(org.apache.http.util.CharArrayBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 43
        // Строковые константы: "\n"
        // Вызовы методов: org.apache.http.io.SessionInputBuffer.readLine, org.apache.http.impl.conn.Wire.enabled, org.apache.http.util.CharArrayBuffer.length, org.apache.http.util.CharArrayBuffer.buffer, java.lang.String.<init>
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionInputBuffer.in, org.apache.http.impl.conn.LoggingSessionInputBuffer.wire, org.apache.http.impl.conn.LoggingSessionInputBuffer.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.io.HttpTransportMetrics getMetrics() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.io.SessionInputBuffer.getMetrics
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionInputBuffer.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEof() {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.io.EofSensor.isEof
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionInputBuffer.eofSensor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/LoggingSessionOutputBuffer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class LoggingSessionOutputBuffer implements org.apache.http.io.SessionOutputBuffer {

    // ========== ПОЛЯ ==========
    private final org.apache.http.io.SessionOutputBuffer out;
    private final org.apache.http.impl.conn.Wire wire;
    private final java.lang.String charset;

    // ========== МЕТОДЫ ==========

    public LoggingSessionOutputBuffer(org.apache.http.io.SessionOutputBuffer arg0, org.apache.http.impl.conn.Wire arg1, java.lang.String arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, java.nio.charset.Charset.name
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionOutputBuffer.out, org.apache.http.impl.conn.LoggingSessionOutputBuffer.wire, org.apache.http.Consts.ASCII, org.apache.http.impl.conn.LoggingSessionOutputBuffer.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LoggingSessionOutputBuffer(org.apache.http.io.SessionOutputBuffer arg0, org.apache.http.impl.conn.Wire arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.LoggingSessionOutputBuffer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.write, org.apache.http.impl.conn.Wire.enabled, org.apache.http.impl.conn.Wire.output
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionOutputBuffer.out, org.apache.http.impl.conn.LoggingSessionOutputBuffer.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.write, org.apache.http.impl.conn.Wire.enabled, org.apache.http.impl.conn.Wire.output
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionOutputBuffer.out, org.apache.http.impl.conn.LoggingSessionOutputBuffer.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.write, org.apache.http.impl.conn.Wire.enabled, org.apache.http.impl.conn.Wire.output
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionOutputBuffer.out, org.apache.http.impl.conn.LoggingSessionOutputBuffer.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.flush
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionOutputBuffer.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeLine(org.apache.http.util.CharArrayBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "\n"
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.writeLine, org.apache.http.impl.conn.Wire.enabled, org.apache.http.util.CharArrayBuffer.buffer, org.apache.http.util.CharArrayBuffer.length, java.lang.String.<init>
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionOutputBuffer.out, org.apache.http.impl.conn.LoggingSessionOutputBuffer.wire, org.apache.http.impl.conn.LoggingSessionOutputBuffer.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeLine(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 26
        // Строковые константы: "\n"
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.writeLine, org.apache.http.impl.conn.Wire.enabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionOutputBuffer.out, org.apache.http.impl.conn.LoggingSessionOutputBuffer.wire, org.apache.http.impl.conn.LoggingSessionOutputBuffer.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.io.HttpTransportMetrics getMetrics() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.getMetrics
        // Доступ к полям: org.apache.http.impl.conn.LoggingSessionOutputBuffer.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/LoggingOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class LoggingOutputStream extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    private final java.io.OutputStream out;
    private final org.apache.http.impl.conn.Wire wire;

    // ========== МЕТОДЫ ==========

    public LoggingOutputStream(java.io.OutputStream arg0, org.apache.http.impl.conn.Wire arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.OutputStream.<init>
        // Доступ к полям: org.apache.http.impl.conn.LoggingOutputStream.out, org.apache.http.impl.conn.LoggingOutputStream.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Строковые константы: "[write] I/O error: "
        // Вызовы методов: org.apache.http.impl.conn.Wire.output, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.LoggingOutputStream.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 29
        // Строковые константы: "[write] I/O error: "
        // Вызовы методов: org.apache.http.impl.conn.Wire.output, java.io.OutputStream.write, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage
        // Доступ к полям: org.apache.http.impl.conn.LoggingOutputStream.wire, org.apache.http.impl.conn.LoggingOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 33
        // Строковые константы: "[write] I/O error: "
        // Вызовы методов: org.apache.http.impl.conn.Wire.output, java.io.OutputStream.write, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage
        // Доступ к полям: org.apache.http.impl.conn.LoggingOutputStream.wire, org.apache.http.impl.conn.LoggingOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 24
        // Строковые константы: "[flush] I/O error: "
        // Вызовы методов: java.io.OutputStream.flush, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.LoggingOutputStream.out, org.apache.http.impl.conn.LoggingOutputStream.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 24
        // Строковые константы: "[close] I/O error: "
        // Вызовы методов: java.io.OutputStream.close, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.LoggingOutputStream.out, org.apache.http.impl.conn.LoggingOutputStream.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

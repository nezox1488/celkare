package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/LoggingInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class LoggingInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private final java.io.InputStream field42;
    private final org.apache.http.impl.conn.Wire wire;

    // ========== МЕТОДЫ ==========

    public LoggingInputStream(java.io.InputStream arg0, org.apache.http.impl.conn.Wire arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.InputStream.<init>
        // Доступ к полям: org.apache.http.impl.conn.LoggingInputStream.in, org.apache.http.impl.conn.LoggingInputStream.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 38
        // Строковые константы: "end of stream", "[read] I/O error: "
        // Вызовы методов: java.io.InputStream.read, org.apache.http.impl.conn.Wire.input, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage
        // Доступ к полям: org.apache.http.impl.conn.LoggingInputStream.in, org.apache.http.impl.conn.LoggingInputStream.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 43
        // Строковые константы: "end of stream", "[read] I/O error: "
        // Вызовы методов: java.io.InputStream.read, org.apache.http.impl.conn.Wire.input, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage
        // Доступ к полям: org.apache.http.impl.conn.LoggingInputStream.in, org.apache.http.impl.conn.LoggingInputStream.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 45
        // Строковые константы: "end of stream", "[read] I/O error: "
        // Вызовы методов: java.io.InputStream.read, org.apache.http.impl.conn.Wire.input, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage
        // Доступ к полям: org.apache.http.impl.conn.LoggingInputStream.in, org.apache.http.impl.conn.LoggingInputStream.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 22
        // Строковые константы: "[skip] I/O error: "
        // Вызовы методов: java.io.InputStream.skip, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.LoggingInputStream.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 22
        // Строковые константы: "[available] I/O error : "
        // Вызовы методов: java.io.InputStream.available, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.LoggingInputStream.in, org.apache.http.impl.conn.LoggingInputStream.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void mark(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.InputStream.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: java.io.InputStream.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean markSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 24
        // Строковые константы: "[close] I/O error: "
        // Вызовы методов: java.io.InputStream.close, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.io.IOException.getMessage, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.LoggingInputStream.in, org.apache.http.impl.conn.LoggingInputStream.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

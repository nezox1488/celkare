package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/ContentLengthOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ContentLengthOutputStream extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    private final org.apache.http.io.SessionOutputBuffer out;
    private final long contentLength;
    private long total;
    private boolean closed;

    // ========== МЕТОДЫ ==========

    public ContentLengthOutputStream(org.apache.http.io.SessionOutputBuffer arg0, long arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "Session output buffer", "Content length"
        // Вызовы методов: java.io.OutputStream.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.Args.notNegative
        // Доступ к полям: org.apache.http.impl.io.ContentLengthOutputStream.total, org.apache.http.impl.io.ContentLengthOutputStream.closed, org.apache.http.impl.io.ContentLengthOutputStream.out, org.apache.http.impl.io.ContentLengthOutputStream.contentLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.flush
        // Доступ к полям: org.apache.http.impl.io.ContentLengthOutputStream.closed, org.apache.http.impl.io.ContentLengthOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.flush
        // Доступ к полям: org.apache.http.impl.io.ContentLengthOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 47
        // Строковые константы: "Attempted write to closed stre..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.http.io.SessionOutputBuffer.write
        // Доступ к полям: org.apache.http.impl.io.ContentLengthOutputStream.closed, org.apache.http.impl.io.ContentLengthOutputStream.total, org.apache.http.impl.io.ContentLengthOutputStream.contentLength, org.apache.http.impl.io.ContentLengthOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.ContentLengthOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Строковые константы: "Attempted write to closed stre..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.http.io.SessionOutputBuffer.write
        // Доступ к полям: org.apache.http.impl.io.ContentLengthOutputStream.closed, org.apache.http.impl.io.ContentLengthOutputStream.total, org.apache.http.impl.io.ContentLengthOutputStream.contentLength, org.apache.http.impl.io.ContentLengthOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

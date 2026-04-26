package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/IdentityOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class IdentityOutputStream extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    private final org.apache.http.io.SessionOutputBuffer out;
    private boolean closed;

    // ========== МЕТОДЫ ==========

    public IdentityOutputStream(org.apache.http.io.SessionOutputBuffer arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Session output buffer"
        // Вызовы методов: java.io.OutputStream.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.io.IdentityOutputStream.closed, org.apache.http.impl.io.IdentityOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.flush
        // Доступ к полям: org.apache.http.impl.io.IdentityOutputStream.closed, org.apache.http.impl.io.IdentityOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.flush
        // Доступ к полям: org.apache.http.impl.io.IdentityOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 16
        // Строковые константы: "Attempted write to closed stre..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.http.io.SessionOutputBuffer.write
        // Доступ к полям: org.apache.http.impl.io.IdentityOutputStream.closed, org.apache.http.impl.io.IdentityOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.IdentityOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Строковые константы: "Attempted write to closed stre..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.http.io.SessionOutputBuffer.write
        // Доступ к полям: org.apache.http.impl.io.IdentityOutputStream.closed, org.apache.http.impl.io.IdentityOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

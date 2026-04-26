package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/IdentityInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class IdentityInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private final org.apache.http.io.SessionInputBuffer field42;
    private boolean closed;

    // ========== МЕТОДЫ ==========

    public IdentityInputStream(org.apache.http.io.SessionInputBuffer arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Session input buffer"
        // Вызовы методов: java.io.InputStream.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.io.IdentityInputStream.closed, org.apache.http.impl.io.IdentityInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.io.BufferInfo.length
        // Доступ к полям: org.apache.http.impl.io.IdentityInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.io.IdentityInputStream.closed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.io.SessionInputBuffer.read
        // Доступ к полям: org.apache.http.impl.io.IdentityInputStream.closed, org.apache.http.impl.io.IdentityInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.io.SessionInputBuffer.read
        // Доступ к полям: org.apache.http.impl.io.IdentityInputStream.closed, org.apache.http.impl.io.IdentityInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

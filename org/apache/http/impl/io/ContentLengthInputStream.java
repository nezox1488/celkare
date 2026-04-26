package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/ContentLengthInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ContentLengthInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private static final int BUFFER_SIZE = 2048;
    private final long contentLength;
    private long pos;
    private boolean closed;
    private org.apache.http.io.SessionInputBuffer field42;

    // ========== МЕТОДЫ ==========

    public ContentLengthInputStream(org.apache.http.io.SessionInputBuffer arg0, long arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Session input buffer", "Content length"
        // Вызовы методов: java.io.InputStream.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.Args.notNegative
        // Доступ к полям: org.apache.http.impl.io.ContentLengthInputStream.pos, org.apache.http.impl.io.ContentLengthInputStream.closed, org.apache.http.impl.io.ContentLengthInputStream.in, org.apache.http.impl.io.ContentLengthInputStream.contentLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.http.impl.io.ContentLengthInputStream.read
        // Доступ к полям: org.apache.http.impl.io.ContentLengthInputStream.closed, org.apache.http.impl.io.ContentLengthInputStream.pos, org.apache.http.impl.io.ContentLengthInputStream.contentLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.http.io.BufferInfo.length, java.lang.Math.min
        // Доступ к полям: org.apache.http.impl.io.ContentLengthInputStream.in, org.apache.http.impl.io.ContentLengthInputStream.contentLength, org.apache.http.impl.io.ContentLengthInputStream.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 59
        // Строковые константы: "Attempted read from closed str...", "Premature end of Content-Lengt...", "; received: "
        // Вызовы методов: java.io.IOException.<init>, org.apache.http.io.SessionInputBuffer.read, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.io.ContentLengthInputStream.closed, org.apache.http.impl.io.ContentLengthInputStream.pos, org.apache.http.impl.io.ContentLengthInputStream.contentLength, org.apache.http.impl.io.ContentLengthInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 84
        // Строковые константы: "Attempted read from closed str...", "Premature end of Content-Lengt...", "; received: "
        // Вызовы методов: java.io.IOException.<init>, org.apache.http.io.SessionInputBuffer.read, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.io.ContentLengthInputStream.closed, org.apache.http.impl.io.ContentLengthInputStream.pos, org.apache.http.impl.io.ContentLengthInputStream.contentLength, org.apache.http.impl.io.ContentLengthInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.ContentLengthInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long skip(long arg0) throws java.io.IOException {
        // Байткод инструкций: 53
        // Числовые константы: 2048
        // Вызовы методов: java.lang.Math.min, org.apache.http.impl.io.ContentLengthInputStream.read и другие...
        // Доступ к полям: org.apache.http.impl.io.ContentLengthInputStream.contentLength, org.apache.http.impl.io.ContentLengthInputStream.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}

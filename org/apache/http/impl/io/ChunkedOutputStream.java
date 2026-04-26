package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/ChunkedOutputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ChunkedOutputStream extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    private final org.apache.http.io.SessionOutputBuffer out;
    private final byte[] cache;
    private int cachePosition;
    private boolean wroteLastChunk;
    private boolean closed;

    // ========== МЕТОДЫ ==========

    public ChunkedOutputStream(org.apache.http.io.SessionOutputBuffer arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.io.ChunkedOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedOutputStream(org.apache.http.io.SessionOutputBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.io.ChunkedOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChunkedOutputStream(int arg0, org.apache.http.io.SessionOutputBuffer arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.OutputStream.<init>
        // Доступ к полям: org.apache.http.impl.io.ChunkedOutputStream.cachePosition, org.apache.http.impl.io.ChunkedOutputStream.wroteLastChunk, org.apache.http.impl.io.ChunkedOutputStream.closed, org.apache.http.impl.io.ChunkedOutputStream.cache, org.apache.http.impl.io.ChunkedOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void flushCache() throws java.io.IOException {
        // Байткод инструкций: 26
        // Строковые константы: ""
        // Вызовы методов: java.lang.Integer.toHexString, org.apache.http.io.SessionOutputBuffer.writeLine, org.apache.http.io.SessionOutputBuffer.write
        // Доступ к полям: org.apache.http.impl.io.ChunkedOutputStream.cachePosition, org.apache.http.impl.io.ChunkedOutputStream.out, org.apache.http.impl.io.ChunkedOutputStream.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void flushCacheWithAppend(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 30
        // Строковые константы: ""
        // Вызовы методов: java.lang.Integer.toHexString, org.apache.http.io.SessionOutputBuffer.writeLine, org.apache.http.io.SessionOutputBuffer.write
        // Доступ к полям: org.apache.http.impl.io.ChunkedOutputStream.out, org.apache.http.impl.io.ChunkedOutputStream.cachePosition, org.apache.http.impl.io.ChunkedOutputStream.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeClosingChunk() throws java.io.IOException {
        // Байткод инструкций: 9
        // Строковые константы: "0", ""
        // Вызовы методов: org.apache.http.io.SessionOutputBuffer.writeLine
        // Доступ к полям: org.apache.http.impl.io.ChunkedOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void finish() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.io.ChunkedOutputStream.flushCache, org.apache.http.impl.io.ChunkedOutputStream.writeClosingChunk
        // Доступ к полям: org.apache.http.impl.io.ChunkedOutputStream.wroteLastChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 32
        // Строковые константы: "Attempted write to closed stre..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.http.impl.io.ChunkedOutputStream.flushCache
        // Доступ к полям: org.apache.http.impl.io.ChunkedOutputStream.closed, org.apache.http.impl.io.ChunkedOutputStream.cache, org.apache.http.impl.io.ChunkedOutputStream.cachePosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.ChunkedOutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 40
        // Строковые константы: "Attempted write to closed stre..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.http.impl.io.ChunkedOutputStream.flushCacheWithAppend, java.lang.System.arraycopy
        // Доступ к полям: org.apache.http.impl.io.ChunkedOutputStream.closed, org.apache.http.impl.io.ChunkedOutputStream.cache, org.apache.http.impl.io.ChunkedOutputStream.cachePosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.io.ChunkedOutputStream.flushCache, org.apache.http.io.SessionOutputBuffer.flush
        // Доступ к полям: org.apache.http.impl.io.ChunkedOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.io.ChunkedOutputStream.finish, org.apache.http.io.SessionOutputBuffer.flush
        // Доступ к полям: org.apache.http.impl.io.ChunkedOutputStream.closed, org.apache.http.impl.io.ChunkedOutputStream.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

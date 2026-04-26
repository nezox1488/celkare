package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/ChunkedInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ChunkedInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private static final int CHUNK_LEN = 1;
    private static final int CHUNK_DATA = 2;
    private static final int CHUNK_CRLF = 3;
    private static final int BUFFER_SIZE = 2048;
    private final org.apache.http.io.SessionInputBuffer field42;
    private final org.apache.http.util.CharArrayBuffer buffer;
    private int state;
    private int chunkSize;
    private int pos;
    private boolean eof;
    private boolean closed;
    private org.apache.http.Header[] footers;

    // ========== МЕТОДЫ ==========

    public ChunkedInputStream(org.apache.http.io.SessionInputBuffer arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "Session input buffer"
        // Вызовы методов: java.io.InputStream.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.CharArrayBuffer.<init>
        // Доступ к полям: org.apache.http.impl.io.ChunkedInputStream.eof, org.apache.http.impl.io.ChunkedInputStream.closed, org.apache.http.impl.io.ChunkedInputStream.footers, org.apache.http.impl.io.ChunkedInputStream.in, org.apache.http.impl.io.ChunkedInputStream.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.http.io.BufferInfo.length, java.lang.Math.min
        // Доступ к полям: org.apache.http.impl.io.ChunkedInputStream.in, org.apache.http.impl.io.ChunkedInputStream.chunkSize, org.apache.http.impl.io.ChunkedInputStream.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 51
        // Строковые константы: "Attempted read from closed str..."
        // Вызовы методов: java.io.IOException.<init>, org.apache.http.impl.io.ChunkedInputStream.nextChunk, org.apache.http.io.SessionInputBuffer.read и другие...
        // Доступ к полям: org.apache.http.impl.io.ChunkedInputStream.closed, org.apache.http.impl.io.ChunkedInputStream.eof, org.apache.http.impl.io.ChunkedInputStream.state, org.apache.http.impl.io.ChunkedInputStream.in, org.apache.http.impl.io.ChunkedInputStream.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 84
        // Строковые константы: "Attempted read from closed str...", "Truncated chunk ( expected siz...", "; actual size: " и еще 1
        // Вызовы методов: java.io.IOException.<init>, org.apache.http.impl.io.ChunkedInputStream.nextChunk, java.lang.Math.min, org.apache.http.io.SessionInputBuffer.read, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.http.impl.io.ChunkedInputStream.closed, org.apache.http.impl.io.ChunkedInputStream.eof, org.apache.http.impl.io.ChunkedInputStream.state, org.apache.http.impl.io.ChunkedInputStream.in, org.apache.http.impl.io.ChunkedInputStream.chunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.ChunkedInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void nextChunk() throws java.io.IOException {
        // Байткод инструкций: 29
        // Строковые константы: "Negative chunk size"
        // Вызовы методов: org.apache.http.impl.io.ChunkedInputStream.getChunkSize, org.apache.http.MalformedChunkCodingException.<init>, org.apache.http.impl.io.ChunkedInputStream.parseTrailerHeaders
        // Доступ к полям: org.apache.http.impl.io.ChunkedInputStream.chunkSize, org.apache.http.impl.io.ChunkedInputStream.state, org.apache.http.impl.io.ChunkedInputStream.pos, org.apache.http.impl.io.ChunkedInputStream.eof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getChunkSize() throws java.io.IOException {
        // Байткод инструкций: 84
        // Строковые константы: "Unexpected content at the end ...", "Bad chunk header", "Inconsistent codec state"
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.clear, org.apache.http.io.SessionInputBuffer.readLine, org.apache.http.util.CharArrayBuffer.isEmpty, org.apache.http.MalformedChunkCodingException.<init>, org.apache.http.util.CharArrayBuffer.indexOf и другие...
        // Доступ к полям: org.apache.http.impl.io.ChunkedInputStream.state, org.apache.http.impl.io.ChunkedInputStream.buffer, org.apache.http.impl.io.ChunkedInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void parseTrailerHeaders() throws java.io.IOException {
        // Байткод инструкций: 34
        // Строковые константы: "Invalid footer: "
        // Вызовы методов: org.apache.http.impl.io.AbstractMessageParser.parseHeaders, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.HttpException.getMessage, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.io.ChunkedInputStream.in, org.apache.http.impl.io.ChunkedInputStream.footers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.http.impl.io.ChunkedInputStream.read
        // Доступ к полям: org.apache.http.impl.io.ChunkedInputStream.closed, org.apache.http.impl.io.ChunkedInputStream.eof
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.Header[] getFooters() {
        // Байткод инструкций: 5
        // Вызовы методов: [Lorg.apache.http.Header;.clone
        // Доступ к полям: org.apache.http.impl.io.ChunkedInputStream.footers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/AbstractSessionInputBuffer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractSessionInputBuffer implements org.apache.http.io.SessionInputBuffer, org.apache.http.io.BufferInfo {

    // ========== ПОЛЯ ==========
    private java.io.InputStream instream;
    private byte[] buffer;
    private org.apache.http.util.ByteArrayBuffer linebuffer;
    private java.nio.charset.Charset charset;
    private boolean ascii;
    private int maxLineLen;
    private int minChunkLimit;
    private org.apache.http.impl.io.HttpTransportMetricsImpl metrics;
    private java.nio.charset.CodingErrorAction onMalformedCharAction;
    private java.nio.charset.CodingErrorAction onUnmappableCharAction;
    private int bufferpos;
    private int bufferlen;
    private java.nio.charset.CharsetDecoder decoder;
    private java.nio.CharBuffer cbuf;

    // ========== МЕТОДЫ ==========

    public AbstractSessionInputBuffer() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void init(java.io.InputStream arg0, int arg1, org.apache.http.params.HttpParams arg2) {
        // Байткод инструкций: 100
        // Строковые константы: "Input stream", "Buffer size", "HTTP parameters" и еще 5
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Args.notNegative, org.apache.http.util.ByteArrayBuffer.<init>, org.apache.http.params.HttpParams.getParameter, java.nio.charset.Charset.forName и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.instream, org.apache.http.impl.io.AbstractSessionInputBuffer.buffer, org.apache.http.impl.io.AbstractSessionInputBuffer.bufferpos, org.apache.http.impl.io.AbstractSessionInputBuffer.bufferlen, org.apache.http.impl.io.AbstractSessionInputBuffer.linebuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.impl.io.HttpTransportMetricsImpl createTransportMetrics() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.io.HttpTransportMetricsImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int capacity() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int length() {
        // Байткод инструкций: 6
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.bufferlen, org.apache.http.impl.io.AbstractSessionInputBuffer.bufferpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int available() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.io.AbstractSessionInputBuffer.capacity, org.apache.http.impl.io.AbstractSessionInputBuffer.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int fillBuffer() throws java.io.IOException {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.System.arraycopy, java.io.InputStream.read, org.apache.http.impl.io.HttpTransportMetricsImpl.incrementBytesTransferred и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.bufferpos, org.apache.http.impl.io.AbstractSessionInputBuffer.bufferlen, org.apache.http.impl.io.AbstractSessionInputBuffer.buffer, org.apache.http.impl.io.AbstractSessionInputBuffer.instream, org.apache.http.impl.io.AbstractSessionInputBuffer.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean hasBufferedData() {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.bufferpos, org.apache.http.impl.io.AbstractSessionInputBuffer.bufferlen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.http.impl.io.AbstractSessionInputBuffer.hasBufferedData, org.apache.http.impl.io.AbstractSessionInputBuffer.fillBuffer
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.buffer, org.apache.http.impl.io.AbstractSessionInputBuffer.bufferpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 93
        // Вызовы методов: org.apache.http.impl.io.AbstractSessionInputBuffer.hasBufferedData, java.lang.Math.min, java.lang.System.arraycopy, java.io.InputStream.read, org.apache.http.impl.io.HttpTransportMetricsImpl.incrementBytesTransferred и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.bufferlen, org.apache.http.impl.io.AbstractSessionInputBuffer.bufferpos, org.apache.http.impl.io.AbstractSessionInputBuffer.buffer, org.apache.http.impl.io.AbstractSessionInputBuffer.minChunkLimit, org.apache.http.impl.io.AbstractSessionInputBuffer.instream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.io.AbstractSessionInputBuffer.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int locateLF() {
        // Байткод инструкций: 22
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.bufferpos, org.apache.http.impl.io.AbstractSessionInputBuffer.bufferlen, org.apache.http.impl.io.AbstractSessionInputBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readLine(org.apache.http.util.CharArrayBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 113
        // Строковые константы: "Char array buffer", "Maximum line length limit exce..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.io.AbstractSessionInputBuffer.locateLF, org.apache.http.util.ByteArrayBuffer.isEmpty, org.apache.http.impl.io.AbstractSessionInputBuffer.lineFromReadBuffer, org.apache.http.util.ByteArrayBuffer.append и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.linebuffer, org.apache.http.impl.io.AbstractSessionInputBuffer.bufferpos, org.apache.http.impl.io.AbstractSessionInputBuffer.buffer, org.apache.http.impl.io.AbstractSessionInputBuffer.bufferlen, org.apache.http.impl.io.AbstractSessionInputBuffer.maxLineLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int lineFromLineBuffer(org.apache.http.util.CharArrayBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 57
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.length, org.apache.http.util.ByteArrayBuffer.byteAt, org.apache.http.util.CharArrayBuffer.append, org.apache.http.util.ByteArrayBuffer.buffer, java.nio.ByteBuffer.wrap и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.linebuffer, org.apache.http.impl.io.AbstractSessionInputBuffer.ascii
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int lineFromReadBuffer(org.apache.http.util.CharArrayBuffer arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 52
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.append, java.nio.ByteBuffer.wrap, org.apache.http.impl.io.AbstractSessionInputBuffer.appendDecoded и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.bufferpos, org.apache.http.impl.io.AbstractSessionInputBuffer.buffer, org.apache.http.impl.io.AbstractSessionInputBuffer.ascii
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int appendDecoded(org.apache.http.util.CharArrayBuffer arg0, java.nio.ByteBuffer arg1) throws java.io.IOException {
        // Байткод инструкций: 83
        // Вызовы методов: java.nio.ByteBuffer.hasRemaining, java.nio.charset.Charset.newDecoder, java.nio.charset.CharsetDecoder.onMalformedInput, java.nio.charset.CharsetDecoder.onUnmappableCharacter, java.nio.CharBuffer.allocate и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.decoder, org.apache.http.impl.io.AbstractSessionInputBuffer.charset, org.apache.http.impl.io.AbstractSessionInputBuffer.onMalformedCharAction, org.apache.http.impl.io.AbstractSessionInputBuffer.onUnmappableCharAction, org.apache.http.impl.io.AbstractSessionInputBuffer.cbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleDecodingResult(java.nio.charset.CoderResult arg0, org.apache.http.util.CharArrayBuffer arg1, java.nio.ByteBuffer arg2) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.nio.charset.CoderResult.isError, java.nio.charset.CoderResult.throwException, java.nio.CharBuffer.flip, java.nio.CharBuffer.remaining, java.nio.CharBuffer.hasRemaining
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.cbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String readLine() throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.impl.io.AbstractSessionInputBuffer.readLine, org.apache.http.util.CharArrayBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.io.HttpTransportMetrics getMetrics() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionInputBuffer.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

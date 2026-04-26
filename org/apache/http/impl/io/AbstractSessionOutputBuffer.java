package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/AbstractSessionOutputBuffer.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractSessionOutputBuffer implements org.apache.http.io.SessionOutputBuffer, org.apache.http.io.BufferInfo {

    // ========== ПОЛЯ ==========
    private static final byte[] CRLF;
    private java.io.OutputStream outstream;
    private org.apache.http.util.ByteArrayBuffer buffer;
    private java.nio.charset.Charset charset;
    private boolean ascii;
    private int minChunkLimit;
    private org.apache.http.impl.io.HttpTransportMetricsImpl metrics;
    private java.nio.charset.CodingErrorAction onMalformedCharAction;
    private java.nio.charset.CodingErrorAction onUnmappableCharAction;
    private java.nio.charset.CharsetEncoder encoder;
    private java.nio.ByteBuffer bbuf;

    // ========== МЕТОДЫ ==========

    protected AbstractSessionOutputBuffer(java.io.OutputStream arg0, int arg1, java.nio.charset.Charset arg2, int arg3, java.nio.charset.CodingErrorAction arg4, java.nio.charset.CodingErrorAction arg5) {
        // Байткод инструкций: 69
        // Строковые константы: "Input stream", "Buffer size"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.Args.notNegative, org.apache.http.util.ByteArrayBuffer.<init>, java.nio.charset.Charset.equals и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.outstream, org.apache.http.impl.io.AbstractSessionOutputBuffer.buffer, org.apache.http.Consts.ASCII, org.apache.http.impl.io.AbstractSessionOutputBuffer.charset, org.apache.http.impl.io.AbstractSessionOutputBuffer.ascii
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AbstractSessionOutputBuffer() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void init(java.io.OutputStream arg0, int arg1, org.apache.http.params.HttpParams arg2) {
        // Байткод инструкций: 84
        // Строковые константы: "Input stream", "Buffer size", "HTTP parameters" и еще 4
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Args.notNegative, org.apache.http.util.ByteArrayBuffer.<init>, org.apache.http.params.HttpParams.getParameter, java.nio.charset.Charset.forName и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.outstream, org.apache.http.impl.io.AbstractSessionOutputBuffer.buffer, org.apache.http.Consts.ASCII, org.apache.http.impl.io.AbstractSessionOutputBuffer.charset, org.apache.http.impl.io.AbstractSessionOutputBuffer.ascii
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
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.capacity
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int length() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.length
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int available() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.io.AbstractSessionOutputBuffer.capacity, org.apache.http.impl.io.AbstractSessionOutputBuffer.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void flushBuffer() throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.length, org.apache.http.util.ByteArrayBuffer.buffer, java.io.OutputStream.write, org.apache.http.util.ByteArrayBuffer.clear, org.apache.http.impl.io.HttpTransportMetricsImpl.incrementBytesTransferred
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.buffer, org.apache.http.impl.io.AbstractSessionOutputBuffer.outstream, org.apache.http.impl.io.AbstractSessionOutputBuffer.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.io.AbstractSessionOutputBuffer.flushBuffer, java.io.OutputStream.flush
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.outstream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 51
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.capacity, org.apache.http.impl.io.AbstractSessionOutputBuffer.flushBuffer, java.io.OutputStream.write, org.apache.http.impl.io.HttpTransportMetricsImpl.incrementBytesTransferred, org.apache.http.util.ByteArrayBuffer.length и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.minChunkLimit, org.apache.http.impl.io.AbstractSessionOutputBuffer.buffer, org.apache.http.impl.io.AbstractSessionOutputBuffer.outstream, org.apache.http.impl.io.AbstractSessionOutputBuffer.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.io.AbstractSessionOutputBuffer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.isFull, org.apache.http.impl.io.AbstractSessionOutputBuffer.flushBuffer, org.apache.http.util.ByteArrayBuffer.append
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeLine(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, org.apache.http.impl.io.AbstractSessionOutputBuffer.write, java.nio.CharBuffer.wrap, org.apache.http.impl.io.AbstractSessionOutputBuffer.writeEncoded
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.ascii, org.apache.http.impl.io.AbstractSessionOutputBuffer.CRLF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeLine(org.apache.http.util.CharArrayBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 70
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.length, org.apache.http.util.ByteArrayBuffer.capacity, org.apache.http.util.ByteArrayBuffer.length, java.lang.Math.min, org.apache.http.util.ByteArrayBuffer.append и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.ascii, org.apache.http.impl.io.AbstractSessionOutputBuffer.buffer, org.apache.http.impl.io.AbstractSessionOutputBuffer.CRLF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeEncoded(java.nio.CharBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 69
        // Вызовы методов: java.nio.CharBuffer.hasRemaining, java.nio.charset.Charset.newEncoder, java.nio.charset.CharsetEncoder.onMalformedInput, java.nio.charset.CharsetEncoder.onUnmappableCharacter, java.nio.ByteBuffer.allocate и другие...
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.encoder, org.apache.http.impl.io.AbstractSessionOutputBuffer.charset, org.apache.http.impl.io.AbstractSessionOutputBuffer.onMalformedCharAction, org.apache.http.impl.io.AbstractSessionOutputBuffer.onUnmappableCharAction, org.apache.http.impl.io.AbstractSessionOutputBuffer.bbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleEncodingResult(java.nio.charset.CoderResult arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.nio.charset.CoderResult.isError, java.nio.charset.CoderResult.throwException, java.nio.ByteBuffer.flip, java.nio.ByteBuffer.hasRemaining, java.nio.ByteBuffer.get
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.bbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.io.HttpTransportMetrics getMetrics() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.io.AbstractSessionOutputBuffer.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/SessionOutputBufferImpl.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SessionOutputBufferImpl implements org.apache.http.io.SessionOutputBuffer, org.apache.http.io.BufferInfo {

    // ========== ПОЛЯ ==========
    private static final byte[] CRLF;
    private final org.apache.http.impl.io.HttpTransportMetricsImpl metrics;
    private final org.apache.http.util.ByteArrayBuffer buffer;
    private final int fragementSizeHint;
    private final java.nio.charset.CharsetEncoder encoder;
    private java.io.OutputStream outstream;
    private java.nio.ByteBuffer bbuf;

    // ========== МЕТОДЫ ==========

    public SessionOutputBufferImpl(org.apache.http.impl.io.HttpTransportMetricsImpl arg0, int arg1, int arg2, java.nio.charset.CharsetEncoder arg3) {
        // Байткод инструкций: 32
        // Строковые константы: "Buffer size", "HTTP transport metrcis"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.positive, org.apache.http.util.Args.notNull, org.apache.http.util.ByteArrayBuffer.<init>
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.metrics, org.apache.http.impl.io.SessionOutputBufferImpl.buffer, org.apache.http.impl.io.SessionOutputBufferImpl.fragementSizeHint, org.apache.http.impl.io.SessionOutputBufferImpl.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SessionOutputBufferImpl(org.apache.http.impl.io.HttpTransportMetricsImpl arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.io.SessionOutputBufferImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(java.io.OutputStream arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.outstream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isBound() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.outstream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int capacity() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.capacity
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int length() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.length
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int available() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.io.SessionOutputBufferImpl.capacity, org.apache.http.impl.io.SessionOutputBufferImpl.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void streamWrite(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 11
        // Строковые константы: "Output stream"
        // Вызовы методов: org.apache.http.util.Asserts.notNull, java.io.OutputStream.write
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.outstream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void flushStream() throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.OutputStream.flush
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.outstream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void flushBuffer() throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.length, org.apache.http.util.ByteArrayBuffer.buffer, org.apache.http.impl.io.SessionOutputBufferImpl.streamWrite, org.apache.http.util.ByteArrayBuffer.clear, org.apache.http.impl.io.HttpTransportMetricsImpl.incrementBytesTransferred
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.buffer, org.apache.http.impl.io.SessionOutputBufferImpl.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.io.SessionOutputBufferImpl.flushBuffer, org.apache.http.impl.io.SessionOutputBufferImpl.flushStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 50
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.capacity, org.apache.http.impl.io.SessionOutputBufferImpl.flushBuffer, org.apache.http.impl.io.SessionOutputBufferImpl.streamWrite, org.apache.http.impl.io.HttpTransportMetricsImpl.incrementBytesTransferred, org.apache.http.util.ByteArrayBuffer.length
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.fragementSizeHint, org.apache.http.impl.io.SessionOutputBufferImpl.buffer, org.apache.http.impl.io.SessionOutputBufferImpl.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.io.SessionOutputBufferImpl.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.isFull, org.apache.http.impl.io.SessionOutputBufferImpl.flushBuffer, org.apache.http.util.ByteArrayBuffer.append, java.io.OutputStream.write
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.fragementSizeHint, org.apache.http.impl.io.SessionOutputBufferImpl.buffer, org.apache.http.impl.io.SessionOutputBufferImpl.outstream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeLine(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, org.apache.http.impl.io.SessionOutputBufferImpl.write, java.nio.CharBuffer.wrap, org.apache.http.impl.io.SessionOutputBufferImpl.writeEncoded
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.encoder, org.apache.http.impl.io.SessionOutputBufferImpl.CRLF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeLine(org.apache.http.util.CharArrayBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 70
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.length, org.apache.http.util.ByteArrayBuffer.capacity, org.apache.http.util.ByteArrayBuffer.length, java.lang.Math.min, org.apache.http.util.ByteArrayBuffer.append и другие...
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.encoder, org.apache.http.impl.io.SessionOutputBufferImpl.buffer, org.apache.http.impl.io.SessionOutputBufferImpl.CRLF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeEncoded(java.nio.CharBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 48
        // Вызовы методов: java.nio.CharBuffer.hasRemaining, java.nio.ByteBuffer.allocate, java.nio.charset.CharsetEncoder.reset, java.nio.charset.CharsetEncoder.encode, org.apache.http.impl.io.SessionOutputBufferImpl.handleEncodingResult
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.bbuf, org.apache.http.impl.io.SessionOutputBufferImpl.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleEncodingResult(java.nio.charset.CoderResult arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.nio.charset.CoderResult.isError, java.nio.charset.CoderResult.throwException, java.nio.ByteBuffer.flip, java.nio.ByteBuffer.hasRemaining, java.nio.ByteBuffer.get
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.bbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.io.HttpTransportMetrics getMetrics() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.io.SessionOutputBufferImpl.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

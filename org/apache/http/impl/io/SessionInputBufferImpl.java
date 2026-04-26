package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/SessionInputBufferImpl.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SessionInputBufferImpl implements org.apache.http.io.SessionInputBuffer, org.apache.http.io.BufferInfo {

    // ========== ПОЛЯ ==========
    private final org.apache.http.impl.io.HttpTransportMetricsImpl metrics;
    private final byte[] buffer;
    private final org.apache.http.util.ByteArrayBuffer linebuffer;
    private final int minChunkLimit;
    private final org.apache.http.config.MessageConstraints constraints;
    private final java.nio.charset.CharsetDecoder decoder;
    private java.io.InputStream instream;
    private int bufferpos;
    private int bufferlen;
    private java.nio.CharBuffer cbuf;

    // ========== МЕТОДЫ ==========

    public SessionInputBufferImpl(org.apache.http.impl.io.HttpTransportMetricsImpl arg0, int arg1, int arg2, org.apache.http.config.MessageConstraints arg3, java.nio.charset.CharsetDecoder arg4) {
        // Байткод инструкций: 51
        // Строковые константы: "HTTP transport metrcis", "Buffer size"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.Args.positive, org.apache.http.util.ByteArrayBuffer.<init> и другие...
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.metrics, org.apache.http.impl.io.SessionInputBufferImpl.buffer, org.apache.http.impl.io.SessionInputBufferImpl.bufferpos, org.apache.http.impl.io.SessionInputBufferImpl.bufferlen, org.apache.http.impl.io.SessionInputBufferImpl.minChunkLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SessionInputBufferImpl(org.apache.http.impl.io.HttpTransportMetricsImpl arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.io.SessionInputBufferImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(java.io.InputStream arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.instream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isBound() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.instream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int capacity() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int length() {
        // Байткод инструкций: 6
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.bufferlen, org.apache.http.impl.io.SessionInputBufferImpl.bufferpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int available() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.io.SessionInputBufferImpl.capacity, org.apache.http.impl.io.SessionInputBufferImpl.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int streamRead(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 11
        // Строковые константы: "Input stream"
        // Вызовы методов: org.apache.http.util.Asserts.notNull, java.io.InputStream.read
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.instream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int fillBuffer() throws java.io.IOException {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.System.arraycopy, org.apache.http.impl.io.SessionInputBufferImpl.streamRead, org.apache.http.impl.io.HttpTransportMetricsImpl.incrementBytesTransferred и другие...
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.bufferpos, org.apache.http.impl.io.SessionInputBufferImpl.bufferlen, org.apache.http.impl.io.SessionInputBufferImpl.buffer, org.apache.http.impl.io.SessionInputBufferImpl.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean hasBufferedData() {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.bufferpos, org.apache.http.impl.io.SessionInputBufferImpl.bufferlen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.bufferpos, org.apache.http.impl.io.SessionInputBufferImpl.bufferlen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.http.impl.io.SessionInputBufferImpl.hasBufferedData, org.apache.http.impl.io.SessionInputBufferImpl.fillBuffer
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.buffer, org.apache.http.impl.io.SessionInputBufferImpl.bufferpos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 92
        // Вызовы методов: org.apache.http.impl.io.SessionInputBufferImpl.hasBufferedData, java.lang.Math.min, java.lang.System.arraycopy, org.apache.http.impl.io.SessionInputBufferImpl.streamRead, org.apache.http.impl.io.HttpTransportMetricsImpl.incrementBytesTransferred и другие...
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.bufferlen, org.apache.http.impl.io.SessionInputBufferImpl.bufferpos, org.apache.http.impl.io.SessionInputBufferImpl.buffer, org.apache.http.impl.io.SessionInputBufferImpl.minChunkLimit, org.apache.http.impl.io.SessionInputBufferImpl.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.io.SessionInputBufferImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int locateLF() {
        // Байткод инструкций: 22
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.bufferpos, org.apache.http.impl.io.SessionInputBufferImpl.bufferlen, org.apache.http.impl.io.SessionInputBufferImpl.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int readLine(org.apache.http.util.CharArrayBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 115
        // Строковые константы: "Char array buffer", "Maximum line length limit exce..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.io.SessionInputBufferImpl.locateLF, org.apache.http.util.ByteArrayBuffer.isEmpty, org.apache.http.impl.io.SessionInputBufferImpl.lineFromReadBuffer, org.apache.http.util.ByteArrayBuffer.append и другие...
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.linebuffer, org.apache.http.impl.io.SessionInputBufferImpl.bufferpos, org.apache.http.impl.io.SessionInputBufferImpl.buffer, org.apache.http.impl.io.SessionInputBufferImpl.bufferlen, org.apache.http.impl.io.SessionInputBufferImpl.constraints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int lineFromLineBuffer(org.apache.http.util.CharArrayBuffer arg0) throws java.io.IOException {
        // Байткод инструкций: 57
        // Вызовы методов: org.apache.http.util.ByteArrayBuffer.length, org.apache.http.util.ByteArrayBuffer.byteAt, org.apache.http.util.CharArrayBuffer.append, org.apache.http.util.ByteArrayBuffer.buffer, java.nio.ByteBuffer.wrap и другие...
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.linebuffer, org.apache.http.impl.io.SessionInputBufferImpl.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int lineFromReadBuffer(org.apache.http.util.CharArrayBuffer arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 52
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.append, java.nio.ByteBuffer.wrap, org.apache.http.impl.io.SessionInputBufferImpl.appendDecoded и другие...
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.bufferpos, org.apache.http.impl.io.SessionInputBufferImpl.buffer, org.apache.http.impl.io.SessionInputBufferImpl.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int appendDecoded(org.apache.http.util.CharArrayBuffer arg0, java.nio.ByteBuffer arg1) throws java.io.IOException {
        // Байткод инструкций: 62
        // Вызовы методов: java.nio.ByteBuffer.hasRemaining, java.nio.CharBuffer.allocate, java.nio.charset.CharsetDecoder.reset, java.nio.charset.CharsetDecoder.decode, org.apache.http.impl.io.SessionInputBufferImpl.handleDecodingResult и другие...
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.cbuf, org.apache.http.impl.io.SessionInputBufferImpl.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int handleDecodingResult(java.nio.charset.CoderResult arg0, org.apache.http.util.CharArrayBuffer arg1, java.nio.ByteBuffer arg2) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: java.nio.charset.CoderResult.isError, java.nio.charset.CoderResult.throwException, java.nio.CharBuffer.flip, java.nio.CharBuffer.remaining, java.nio.CharBuffer.hasRemaining
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.cbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String readLine() throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.impl.io.SessionInputBufferImpl.readLine, org.apache.http.util.CharArrayBuffer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDataAvailable(int arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.io.SessionInputBufferImpl.hasBufferedData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.io.HttpTransportMetrics getMetrics() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.io.SessionInputBufferImpl.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

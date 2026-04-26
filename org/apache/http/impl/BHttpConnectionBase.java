package org.apache.http.impl;

// Декомпилировано с демаппингом из: org/apache/http/impl/BHttpConnectionBase.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BHttpConnectionBase implements org.apache.http.HttpConnection, org.apache.http.HttpInetConnection {

    // ========== ПОЛЯ ==========
    private final org.apache.http.impl.io.SessionInputBufferImpl inbuffer;
    private final org.apache.http.impl.io.SessionOutputBufferImpl outbuffer;
    private final org.apache.http.impl.HttpConnectionMetricsImpl connMetrics;
    private final org.apache.http.entity.ContentLengthStrategy incomingContentStrategy;
    private final org.apache.http.entity.ContentLengthStrategy outgoingContentStrategy;
    private volatile boolean open;
    private volatile java.net.Socket socket;

    // ========== МЕТОДЫ ==========

    protected BHttpConnectionBase(int arg0, int arg1, java.nio.charset.CharsetDecoder arg2, java.nio.charset.CharsetEncoder arg3, org.apache.http.config.MessageConstraints arg4, org.apache.http.entity.ContentLengthStrategy arg5, org.apache.http.entity.ContentLengthStrategy arg6) {
        // Байткод инструкций: 65
        // Строковые константы: "Buffer size"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.positive, org.apache.http.impl.io.HttpTransportMetricsImpl.<init>, org.apache.http.impl.io.SessionInputBufferImpl.<init>, org.apache.http.impl.io.SessionOutputBufferImpl.<init> и другие...
        // Доступ к полям: org.apache.http.config.MessageConstraints.DEFAULT, org.apache.http.impl.BHttpConnectionBase.inbuffer, org.apache.http.impl.BHttpConnectionBase.outbuffer, org.apache.http.impl.BHttpConnectionBase.connMetrics, org.apache.http.impl.entity.LaxContentLengthStrategy.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void ensureOpen() throws java.io.IOException {
        // Байткод инструкций: 29
        // Строковые константы: "Connection is not open"
        // Вызовы методов: org.apache.http.util.Asserts.check, org.apache.http.impl.io.SessionInputBufferImpl.isBound, org.apache.http.impl.BHttpConnectionBase.getSocketInputStream, org.apache.http.impl.io.SessionInputBufferImpl.bind, org.apache.http.impl.io.SessionOutputBufferImpl.isBound
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.open, org.apache.http.impl.BHttpConnectionBase.inbuffer, org.apache.http.impl.BHttpConnectionBase.socket, org.apache.http.impl.BHttpConnectionBase.outbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.io.InputStream getSocketInputStream(java.net.Socket arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: java.net.Socket.getInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.io.OutputStream getSocketOutputStream(java.net.Socket arg0) throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: java.net.Socket.getOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void bind(java.net.Socket arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Строковые константы: "Socket"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.io.SessionInputBufferImpl.bind, org.apache.http.impl.io.SessionOutputBufferImpl.bind
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.socket, org.apache.http.impl.BHttpConnectionBase.open, org.apache.http.impl.BHttpConnectionBase.inbuffer, org.apache.http.impl.BHttpConnectionBase.outbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.io.SessionInputBuffer getSessionInputBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.inbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.io.SessionOutputBuffer getSessionOutputBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.outbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doFlush() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.io.SessionOutputBufferImpl.flush
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.outbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.Socket getSocket() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.io.OutputStream createOutputStream(long arg0, org.apache.http.io.SessionOutputBuffer arg1) {
        // Байткод инструкций: 27
        // Числовые константы: -2, -1
        // Вызовы методов: org.apache.http.impl.io.ChunkedOutputStream.<init>, org.apache.http.impl.io.IdentityOutputStream.<init>, org.apache.http.impl.io.ContentLengthOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.io.OutputStream prepareOutput(org.apache.http.HttpMessage arg0) throws org.apache.http.HttpException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.entity.ContentLengthStrategy.determineLength, org.apache.http.impl.BHttpConnectionBase.createOutputStream
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.outgoingContentStrategy, org.apache.http.impl.BHttpConnectionBase.outbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.io.InputStream createInputStream(long arg0, org.apache.http.io.SessionInputBuffer arg1) {
        // Байткод инструкций: 26
        // Числовые константы: -2, -1
        // Вызовы методов: org.apache.http.impl.io.ChunkedInputStream.<init>, org.apache.http.impl.io.IdentityInputStream.<init>, org.apache.http.impl.io.ContentLengthInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.HttpEntity prepareInput(org.apache.http.HttpMessage arg0) throws org.apache.http.HttpException {
        // Байткод инструкций: 77
        // Строковые константы: "Content-Type", "Content-Encoding"
        // Числовые константы: -2, -1, -1, -1
        // Вызовы методов: org.apache.http.entity.BasicHttpEntity.<init>, org.apache.http.entity.ContentLengthStrategy.determineLength, org.apache.http.impl.BHttpConnectionBase.createInputStream, org.apache.http.entity.BasicHttpEntity.setChunked, org.apache.http.entity.BasicHttpEntity.setContentLength и другие...
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.incomingContentStrategy, org.apache.http.impl.BHttpConnectionBase.inbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.InetAddress getLocalAddress() {
        // Байткод инструкций: 10
        // Вызовы методов: java.net.Socket.getLocalAddress
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getLocalPort() {
        // Байткод инструкций: 10
        // Вызовы методов: java.net.Socket.getLocalPort
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.net.InetAddress getRemoteAddress() {
        // Байткод инструкций: 10
        // Вызовы методов: java.net.Socket.getInetAddress
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRemotePort() {
        // Байткод инструкций: 10
        // Вызовы методов: java.net.Socket.getPort
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setSocketTimeout(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.net.Socket.setSoTimeout
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSocketTimeout() {
        // Байткод инструкций: 16
        // Вызовы методов: java.net.Socket.getSoTimeout
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void shutdown() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.net.Socket.close
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.open, org.apache.http.impl.BHttpConnectionBase.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 49
        // Вызовы методов: org.apache.http.impl.io.SessionInputBufferImpl.clear, org.apache.http.impl.io.SessionOutputBufferImpl.flush, java.net.Socket.shutdownOutput, java.net.Socket.shutdownInput, java.net.Socket.close
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.open, org.apache.http.impl.BHttpConnectionBase.socket, org.apache.http.impl.BHttpConnectionBase.inbuffer, org.apache.http.impl.BHttpConnectionBase.outbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int fillInputBuffer(int arg0) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: java.net.Socket.getSoTimeout, java.net.Socket.setSoTimeout, org.apache.http.impl.io.SessionInputBufferImpl.fillBuffer
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.socket, org.apache.http.impl.BHttpConnectionBase.inbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected boolean awaitInput(int arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.impl.io.SessionInputBufferImpl.hasBufferedData, org.apache.http.impl.BHttpConnectionBase.fillInputBuffer
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.inbuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStale() {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.http.impl.BHttpConnectionBase.isOpen, org.apache.http.impl.BHttpConnectionBase.fillInputBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void incrementRequestCount() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.HttpConnectionMetricsImpl.incrementRequestCount
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.connMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void incrementResponseCount() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.HttpConnectionMetricsImpl.incrementResponseCount
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.connMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpConnectionMetrics getMetrics() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.connMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 36
        // Строковые константы: "<->", "[Not bound]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.net.Socket.getRemoteSocketAddress, java.net.Socket.getLocalSocketAddress, org.apache.http.util.NetUtils.formatAddress, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.http.impl.BHttpConnectionBase.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

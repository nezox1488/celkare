package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/DefaultClientConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultClientConnection extends org.apache.http.impl.SocketHttpClientConnection implements org.apache.http.conn.OperatedClientConnection, org.apache.http.conn.ManagedHttpClientConnection, org.apache.http.protocol.HttpContext {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.commons.logging.Log headerLog;
    private final org.apache.commons.logging.Log wireLog;
    private volatile java.net.Socket socket;
    private org.apache.http.HttpHost targetHost;
    private boolean connSecure;
    private volatile boolean shutdown;
    private final java.util.Map attributes;

    // ========== МЕТОДЫ ==========

    public DefaultClientConnection() {
        // Байткод инструкций: 21
        // Строковые константы: "org.apache.http.headers", "org.apache.http.wire"
        // Вызовы методов: org.apache.http.impl.SocketHttpClientConnection.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, java.util.HashMap.<init>
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.log, org.apache.http.impl.conn.DefaultClientConnection.headerLog, org.apache.http.impl.conn.DefaultClientConnection.wireLog, org.apache.http.impl.conn.DefaultClientConnection.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getId() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final org.apache.http.HttpHost getTargetHost() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.targetHost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isSecure() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.connSecure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.net.Socket getSocket() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLSession getSSLSession() {
        // Байткод инструкций: 12
        // Вызовы методов: javax.net.ssl.SSLSocket.getSession
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void opening(java.net.Socket arg0, org.apache.http.HttpHost arg1) throws java.io.IOException {
        // Байткод инструкций: 20
        // Строковые константы: "Connection already shutdown"
        // Вызовы методов: org.apache.http.impl.conn.DefaultClientConnection.assertNotOpen, java.net.Socket.close, java.io.InterruptedIOException.<init>
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.socket, org.apache.http.impl.conn.DefaultClientConnection.targetHost, org.apache.http.impl.conn.DefaultClientConnection.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void openCompleted(boolean arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException {
        // Байткод инструкций: 15
        // Строковые константы: "Parameters"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.DefaultClientConnection.assertNotOpen, org.apache.http.impl.conn.DefaultClientConnection.bind
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.connSecure, org.apache.http.impl.conn.DefaultClientConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() throws java.io.IOException {
        // Байткод инструкций: 42
        // Строковые константы: "Connection ", " shut down", "I/O error shutting down connec..."
        // Вызовы методов: org.apache.http.impl.SocketHttpClientConnection.shutdown, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.shutdown, org.apache.http.impl.conn.DefaultClientConnection.log, org.apache.http.impl.conn.DefaultClientConnection.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 31
        // Строковые константы: "Connection ", " closed", "I/O error closing connection"
        // Вызовы методов: org.apache.http.impl.SocketHttpClientConnection.close, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.io.SessionInputBuffer createSessionInputBuffer(java.net.Socket arg0, int arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.http.impl.SocketHttpClientConnection.createSessionInputBuffer, org.apache.commons.logging.Log.isDebugEnabled, org.apache.http.impl.conn.Wire.<init>, org.apache.http.params.HttpProtocolParams.getHttpElementCharset, org.apache.http.impl.conn.LoggingSessionInputBuffer.<init>
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.wireLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.io.SessionOutputBuffer createSessionOutputBuffer(java.net.Socket arg0, int arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.http.impl.SocketHttpClientConnection.createSessionOutputBuffer, org.apache.commons.logging.Log.isDebugEnabled, org.apache.http.impl.conn.Wire.<init>, org.apache.http.params.HttpProtocolParams.getHttpElementCharset, org.apache.http.impl.conn.LoggingSessionOutputBuffer.<init>
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.wireLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.io.HttpMessageParser createResponseParser(org.apache.http.io.SessionInputBuffer arg0, org.apache.http.HttpResponseFactory arg1, org.apache.http.params.HttpParams arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.conn.DefaultHttpResponseParser.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void bind(java.net.Socket arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.params.BasicHttpParams.<init>, org.apache.http.impl.conn.DefaultClientConnection.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(java.net.Socket arg0, org.apache.http.HttpHost arg1, boolean arg2, org.apache.http.params.HttpParams arg3) throws java.io.IOException {
        // Байткод инструкций: 27
        // Строковые константы: "Target host", "Parameters"
        // Вызовы методов: org.apache.http.impl.conn.DefaultClientConnection.assertOpen, org.apache.http.util.Args.notNull, org.apache.http.impl.conn.DefaultClientConnection.bind
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.socket, org.apache.http.impl.conn.DefaultClientConnection.targetHost, org.apache.http.impl.conn.DefaultClientConnection.connSecure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpResponse receiveResponseHeader() throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 72
        // Строковые константы: "Receiving response: ", "<< ", "<< "
        // Вызовы методов: org.apache.http.impl.SocketHttpClientConnection.receiveResponseHeader, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.HttpResponse.getStatusLine и другие...
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.log, org.apache.http.impl.conn.DefaultClientConnection.headerLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendRequestHeader(org.apache.http.HttpRequest arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 71
        // Строковые константы: "Sending request: ", ">> ", ">> "
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.HttpRequest.getRequestLine, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.log, org.apache.http.impl.conn.DefaultClientConnection.headerLog
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAttribute(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeAttribute(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAttribute(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: org.apache.http.impl.conn.DefaultClientConnection.attributes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

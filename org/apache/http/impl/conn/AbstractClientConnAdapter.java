package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/AbstractClientConnAdapter.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractClientConnAdapter implements org.apache.http.conn.ManagedClientConnection, org.apache.http.protocol.HttpContext {

    // ========== ПОЛЯ ==========
    private final org.apache.http.conn.ClientConnectionManager connManager;
    private volatile org.apache.http.conn.OperatedClientConnection wrappedConnection;
    private volatile boolean markedReusable;
    private volatile boolean released;
    private volatile long duration;

    // ========== МЕТОДЫ ==========

    protected AbstractClientConnAdapter(org.apache.http.conn.ClientConnectionManager arg0, org.apache.http.conn.OperatedClientConnection arg1) {
        // Байткод инструкций: 18
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.conn.AbstractClientConnAdapter.connManager, org.apache.http.impl.conn.AbstractClientConnAdapter.wrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.markedReusable, org.apache.http.impl.conn.AbstractClientConnAdapter.released, org.apache.http.impl.conn.AbstractClientConnAdapter.duration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void detach() {
        // Байткод инструкций: 7
        // Числовые константы: 9223372036854775807
        // Доступ к полям: org.apache.http.impl.conn.AbstractClientConnAdapter.wrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.duration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.conn.OperatedClientConnection getWrappedConnection() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.AbstractClientConnAdapter.wrappedConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.conn.ClientConnectionManager getManager() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.AbstractClientConnAdapter.connManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void assertNotAborted() throws java.io.InterruptedIOException {
        // Байткод инструкций: 10
        // Строковые константы: "Connection has been shut down"
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.isReleased, java.io.InterruptedIOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isReleased() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.AbstractClientConnAdapter.released
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void assertValid(org.apache.http.conn.OperatedClientConnection arg0) throws org.apache.http.impl.conn.ConnectionShutdownException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.isReleased, org.apache.http.impl.conn.ConnectionShutdownException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.conn.OperatedClientConnection.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStale() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.isReleased, org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.conn.OperatedClientConnection.isStale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setSocketTimeout(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.conn.OperatedClientConnection.setSocketTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSocketTimeout() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.conn.OperatedClientConnection.getSocketTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.HttpConnectionMetrics getMetrics() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.conn.OperatedClientConnection.getMetrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void flush() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.conn.OperatedClientConnection.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isResponseAvailable(int arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.conn.OperatedClientConnection.isResponseAvailable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void receiveResponseEntity(org.apache.http.HttpResponse arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.impl.conn.AbstractClientConnAdapter.unmarkReusable, org.apache.http.conn.OperatedClientConnection.receiveResponseEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpResponse receiveResponseHeader() throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.impl.conn.AbstractClientConnAdapter.unmarkReusable, org.apache.http.conn.OperatedClientConnection.receiveResponseHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendRequestEntity(org.apache.http.HttpEntityEnclosingRequest arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.impl.conn.AbstractClientConnAdapter.unmarkReusable, org.apache.http.conn.OperatedClientConnection.sendRequestEntity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendRequestHeader(org.apache.http.HttpRequest arg0) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.impl.conn.AbstractClientConnAdapter.unmarkReusable, org.apache.http.conn.OperatedClientConnection.sendRequestHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.InetAddress getLocalAddress() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.conn.OperatedClientConnection.getLocalAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getLocalPort() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.conn.OperatedClientConnection.getLocalPort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.net.InetAddress getRemoteAddress() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.conn.OperatedClientConnection.getRemoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRemotePort() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.conn.OperatedClientConnection.getRemotePort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isSecure() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.conn.OperatedClientConnection.isSecure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void bind(java.net.Socket arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.Socket getSocket() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.impl.conn.AbstractClientConnAdapter.isOpen, org.apache.http.conn.OperatedClientConnection.getSocket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.net.ssl.SSLSession getSSLSession() {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.impl.conn.AbstractClientConnAdapter.isOpen, org.apache.http.conn.OperatedClientConnection.getSocket, javax.net.ssl.SSLSocket.getSession
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void markReusable() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.conn.AbstractClientConnAdapter.markedReusable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unmarkReusable() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.conn.AbstractClientConnAdapter.markedReusable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isMarkedReusable() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.AbstractClientConnAdapter.markedReusable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setIdleDuration(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 16
        // Числовые константы: -1
        // Вызовы методов: java.util.concurrent.TimeUnit.toMillis
        // Доступ к полям: org.apache.http.impl.conn.AbstractClientConnAdapter.duration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void releaseConnection() {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.conn.ClientConnectionManager.releaseConnection
        // Доступ к полям: org.apache.http.impl.conn.AbstractClientConnAdapter.released, org.apache.http.impl.conn.AbstractClientConnAdapter.connManager, org.apache.http.impl.conn.AbstractClientConnAdapter.duration, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void abortConnection() {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.unmarkReusable, org.apache.http.impl.conn.AbstractClientConnAdapter.shutdown, org.apache.http.conn.ClientConnectionManager.releaseConnection
        // Доступ к полям: org.apache.http.impl.conn.AbstractClientConnAdapter.released, org.apache.http.impl.conn.AbstractClientConnAdapter.connManager, org.apache.http.impl.conn.AbstractClientConnAdapter.duration, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAttribute(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.protocol.HttpContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object removeAttribute(java.lang.String arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.protocol.HttpContext.removeAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAttribute(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.getWrappedConnection, org.apache.http.impl.conn.AbstractClientConnAdapter.assertValid, org.apache.http.protocol.HttpContext.setAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

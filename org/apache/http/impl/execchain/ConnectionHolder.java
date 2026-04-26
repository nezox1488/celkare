package org.apache.http.impl.execchain;

// Декомпилировано с демаппингом из: org/apache/http/impl/execchain/ConnectionHolder.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class ConnectionHolder implements org.apache.http.conn.ConnectionReleaseTrigger, org.apache.http.concurrent.Cancellable, java.io.Closeable {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.conn.HttpClientConnectionManager manager;
    private final org.apache.http.HttpClientConnection managedConn;
    private volatile boolean reusable;
    private volatile java.lang.Object state;
    private volatile long validDuration;
    private volatile java.util.concurrent.TimeUnit tunit;
    private volatile boolean released;

    // ========== МЕТОДЫ ==========

    public ConnectionHolder(org.apache.commons.logging.Log arg0, org.apache.http.conn.HttpClientConnectionManager arg1, org.apache.http.HttpClientConnection arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.execchain.ConnectionHolder.log, org.apache.http.impl.execchain.ConnectionHolder.manager, org.apache.http.impl.execchain.ConnectionHolder.managedConn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isReusable() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.execchain.ConnectionHolder.reusable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void markReusable() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.execchain.ConnectionHolder.reusable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void markNonReusable() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.execchain.ConnectionHolder.reusable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setState(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.execchain.ConnectionHolder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setValidFor(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 25
        // Доступ к полям: org.apache.http.impl.execchain.ConnectionHolder.managedConn, org.apache.http.impl.execchain.ConnectionHolder.validDuration, org.apache.http.impl.execchain.ConnectionHolder.tunit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseConnection() {
        // Байткод инструкций: 99
        // Строковые константы: "Connection discarded"
        // Вызовы методов: org.apache.http.conn.HttpClientConnectionManager.releaseConnection, org.apache.http.HttpClientConnection.close, org.apache.commons.logging.Log.debug, org.apache.commons.logging.Log.isDebugEnabled, java.io.IOException.getMessage и другие...
        // Доступ к полям: org.apache.http.impl.execchain.ConnectionHolder.managedConn, org.apache.http.impl.execchain.ConnectionHolder.released, org.apache.http.impl.execchain.ConnectionHolder.reusable, org.apache.http.impl.execchain.ConnectionHolder.manager, org.apache.http.impl.execchain.ConnectionHolder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void abortConnection() {
        // Байткод инструкций: 84
        // Строковые константы: "Connection discarded"
        // Вызовы методов: org.apache.http.HttpClientConnection.shutdown, org.apache.commons.logging.Log.debug, org.apache.http.conn.HttpClientConnectionManager.releaseConnection, org.apache.commons.logging.Log.isDebugEnabled, java.io.IOException.getMessage и другие...
        // Доступ к полям: org.apache.http.impl.execchain.ConnectionHolder.managedConn, org.apache.http.impl.execchain.ConnectionHolder.released, org.apache.http.impl.execchain.ConnectionHolder.log, org.apache.http.impl.execchain.ConnectionHolder.manager, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel() {
        // Байткод инструкций: 17
        // Строковые константы: "Cancelling request execution"
        // Вызовы методов: org.apache.commons.logging.Log.debug, org.apache.http.impl.execchain.ConnectionHolder.abortConnection
        // Доступ к полям: org.apache.http.impl.execchain.ConnectionHolder.released, org.apache.http.impl.execchain.ConnectionHolder.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isReleased() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.execchain.ConnectionHolder.released
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.execchain.ConnectionHolder.abortConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

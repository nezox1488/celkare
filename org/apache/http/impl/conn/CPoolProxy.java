package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/CPoolProxy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class CPoolProxy implements java.lang.reflect.InvocationHandler {

    // ========== ПОЛЯ ==========
    private static final java.lang.reflect.Method CLOSE_METHOD;
    private static final java.lang.reflect.Method SHUTDOWN_METHOD;
    private static final java.lang.reflect.Method IS_OPEN_METHOD;
    private static final java.lang.reflect.Method IS_STALE_METHOD;
    private volatile org.apache.http.impl.conn.CPoolEntry poolEntry;

    // ========== МЕТОДЫ ==========

    CPoolProxy(org.apache.http.impl.conn.CPoolEntry arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.conn.CPoolProxy.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    org.apache.http.impl.conn.CPoolEntry getPoolEntry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.CPoolProxy.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.impl.conn.CPoolEntry detach() {
        // Байткод инструкций: 8
        // Доступ к полям: org.apache.http.impl.conn.CPoolProxy.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.HttpClientConnection getConnection() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.CPoolEntry.getConnection
        // Доступ к полям: org.apache.http.impl.conn.CPoolProxy.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.CPoolEntry.closeConnection
        // Доступ к полям: org.apache.http.impl.conn.CPoolProxy.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.CPoolEntry.shutdownConnection
        // Доступ к полям: org.apache.http.impl.conn.CPoolProxy.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.impl.conn.CPoolEntry.isClosed
        // Доступ к полям: org.apache.http.impl.conn.CPoolProxy.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStale() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.conn.CPoolProxy.getConnection, org.apache.http.HttpClientConnection.isStale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object invoke(java.lang.Object arg0, java.lang.reflect.Method arg1, java.lang.Object[] arg2) throws java.lang.Throwable {
        // Байткод инструкций: 64
        // Вызовы методов: java.lang.reflect.Method.equals, org.apache.http.impl.conn.CPoolProxy.close, org.apache.http.impl.conn.CPoolProxy.shutdown, org.apache.http.impl.conn.CPoolProxy.isOpen, java.lang.Boolean.valueOf и другие...
        // Доступ к полям: org.apache.http.impl.conn.CPoolProxy.CLOSE_METHOD, org.apache.http.impl.conn.CPoolProxy.SHUTDOWN_METHOD, org.apache.http.impl.conn.CPoolProxy.IS_OPEN_METHOD, org.apache.http.impl.conn.CPoolProxy.IS_STALE_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.HttpClientConnection newProxy(org.apache.http.impl.conn.CPoolEntry arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Class.getClassLoader, org.apache.http.impl.conn.CPoolProxy.<init>, java.lang.reflect.Proxy.newProxyInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.http.impl.conn.CPoolProxy getHandler(org.apache.http.HttpClientConnection arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "Unexpected proxy handler class..."
        // Вызовы методов: java.lang.reflect.Proxy.getInvocationHandler, java.lang.Class.isInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.impl.conn.CPoolEntry getPoolEntry(org.apache.http.HttpClientConnection arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.conn.CPoolProxy.getHandler, org.apache.http.impl.conn.CPoolProxy.getPoolEntry, org.apache.http.impl.conn.ConnectionShutdownException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.impl.conn.CPoolEntry detach(org.apache.http.HttpClientConnection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.CPoolProxy.getHandler, org.apache.http.impl.conn.CPoolProxy.detach
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

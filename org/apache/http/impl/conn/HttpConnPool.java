package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/HttpConnPool.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class HttpConnPool extends org.apache.http.pool.AbstractConnPool {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicLong COUNTER;
    private final org.apache.commons.logging.Log log;
    private final long timeToLive;
    private final java.util.concurrent.TimeUnit tunit;

    // ========== МЕТОДЫ ==========

    public HttpConnPool(org.apache.commons.logging.Log arg0, org.apache.http.conn.ClientConnectionOperator arg1, int arg2, int arg3, long arg4, java.util.concurrent.TimeUnit arg5) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.http.impl.conn.HttpConnPool$InternalConnFactory.<init>, org.apache.http.pool.AbstractConnPool.<init>
        // Доступ к полям: org.apache.http.impl.conn.HttpConnPool.log, org.apache.http.impl.conn.HttpConnPool.timeToLive, org.apache.http.impl.conn.HttpConnPool.tunit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.impl.conn.HttpPoolEntry createEntry(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.conn.OperatedClientConnection arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.getAndIncrement, java.lang.Long.toString, org.apache.http.impl.conn.HttpPoolEntry.<init>
        // Доступ к полям: org.apache.http.impl.conn.HttpConnPool.COUNTER, org.apache.http.impl.conn.HttpConnPool.log, org.apache.http.impl.conn.HttpConnPool.timeToLive, org.apache.http.impl.conn.HttpConnPool.tunit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.pool.PoolEntry createEntry(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.HttpConnPool.createEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

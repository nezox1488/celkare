package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/CPool.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class CPool extends org.apache.http.pool.AbstractConnPool {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicLong COUNTER;
    private final org.apache.commons.logging.Log log;
    private final long timeToLive;
    private final java.util.concurrent.TimeUnit tunit;

    // ========== МЕТОДЫ ==========

    public CPool(org.apache.http.pool.ConnFactory arg0, int arg1, int arg2, long arg3, java.util.concurrent.TimeUnit arg4) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.pool.AbstractConnPool.<init>, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.impl.conn.CPool.log, org.apache.http.impl.conn.CPool.timeToLive, org.apache.http.impl.conn.CPool.tunit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.impl.conn.CPoolEntry createEntry(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.conn.ManagedHttpClientConnection arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.getAndIncrement, java.lang.Long.toString, org.apache.http.impl.conn.CPoolEntry.<init>
        // Доступ к полям: org.apache.http.impl.conn.CPool.COUNTER, org.apache.http.impl.conn.CPool.log, org.apache.http.impl.conn.CPool.timeToLive, org.apache.http.impl.conn.CPool.tunit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.pool.PoolEntry createEntry(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.CPool.createEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

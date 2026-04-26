package org.apache.http.impl.pool;

// Декомпилировано с демаппингом из: org/apache/http/impl/pool/BasicConnPool.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicConnPool extends org.apache.http.pool.AbstractConnPool {

    // ========== ПОЛЯ ==========
    private static final java.util.concurrent.atomic.AtomicLong COUNTER;

    // ========== МЕТОДЫ ==========

    public BasicConnPool(org.apache.http.pool.ConnFactory arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.pool.AbstractConnPool.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicConnPool(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.pool.BasicConnFactory.<init>, org.apache.http.pool.AbstractConnPool.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicConnPool(org.apache.http.config.SocketConfig arg0, org.apache.http.config.ConnectionConfig arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.pool.BasicConnFactory.<init>, org.apache.http.pool.AbstractConnPool.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicConnPool() {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.pool.BasicConnFactory.<init>, org.apache.http.pool.AbstractConnPool.<init>
        // Доступ к полям: org.apache.http.config.SocketConfig.DEFAULT, org.apache.http.config.ConnectionConfig.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.impl.pool.BasicPoolEntry createEntry(org.apache.http.HttpHost arg0, org.apache.http.HttpClientConnection arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.getAndIncrement, java.lang.Long.toString, org.apache.http.impl.pool.BasicPoolEntry.<init>
        // Доступ к полям: org.apache.http.impl.pool.BasicConnPool.COUNTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.pool.PoolEntry createEntry(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.pool.BasicConnPool.createEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

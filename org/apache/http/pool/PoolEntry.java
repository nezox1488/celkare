package org.apache.http.pool;

// Декомпилировано с демаппингом из: org/apache/http/pool/PoolEntry.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class PoolEntry {

    // ========== ПОЛЯ ==========
    private final java.lang.String field4;
    private final java.lang.Object route;
    private final java.lang.Object conn;
    private final long created;
    private final long validUnit;
    private long updated;
    private long expiry;
    private volatile java.lang.Object state;

    // ========== МЕТОДЫ ==========

    public PoolEntry(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, long arg3, java.util.concurrent.TimeUnit arg4) {
        // Байткод инструкций: 49
        // Строковые константы: "Route", "Connection", "Time unit"
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, java.lang.System.currentTimeMillis, java.util.concurrent.TimeUnit.toMillis
        // Доступ к полям: org.apache.http.pool.PoolEntry.id, org.apache.http.pool.PoolEntry.route, org.apache.http.pool.PoolEntry.conn, org.apache.http.pool.PoolEntry.created, org.apache.http.pool.PoolEntry.validUnit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PoolEntry(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.pool.PoolEntry.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.pool.PoolEntry.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getRoute() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.pool.PoolEntry.route
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getConnection() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.pool.PoolEntry.conn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getCreated() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.pool.PoolEntry.created
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getValidUnit() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.pool.PoolEntry.validUnit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object getState() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.pool.PoolEntry.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setState(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.pool.PoolEntry.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized long getUpdated() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.pool.PoolEntry.updated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized long getExpiry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.pool.PoolEntry.expiry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized void updateExpiry(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "Time unit"
        // Числовые константы: 9223372036854775807
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.System.currentTimeMillis, java.util.concurrent.TimeUnit.toMillis, java.lang.Math.min
        // Доступ к полям: org.apache.http.pool.PoolEntry.updated, org.apache.http.pool.PoolEntry.validUnit, org.apache.http.pool.PoolEntry.expiry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean isExpired(long arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.http.pool.PoolEntry.expiry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract void close();

    public abstract boolean isClosed();

    public java.lang.String toString() {
        // Байткод инструкций: 38
        // Строковые константы: "[id:", "][route:", "][state:" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.pool.PoolEntry.id, org.apache.http.pool.PoolEntry.route, org.apache.http.pool.PoolEntry.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

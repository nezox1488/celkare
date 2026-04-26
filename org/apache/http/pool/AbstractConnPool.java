package org.apache.http.pool;

// Декомпилировано с демаппингом из: org/apache/http/pool/AbstractConnPool.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractConnPool implements org.apache.http.pool.ConnPool, org.apache.http.pool.ConnPoolControl {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.locks.Lock lock;
    private final org.apache.http.pool.ConnFactory connFactory;
    private final java.util.Map routeToPool;
    private final java.util.Set leased;
    private final java.util.LinkedList available;
    private final java.util.LinkedList pending;
    private final java.util.Map maxPerRoute;
    private volatile boolean isShutDown;
    private volatile int defaultMaxPerRoute;
    private volatile int maxTotal;

    // ========== МЕТОДЫ ==========

    public AbstractConnPool(org.apache.http.pool.ConnFactory arg0, int arg1, int arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "Connection factory", "Max per route value", "Max total value"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.Args.notNegative, java.util.concurrent.locks.ReentrantLock.<init>, java.util.HashMap.<init>
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.connFactory, org.apache.http.pool.AbstractConnPool.defaultMaxPerRoute, org.apache.http.pool.AbstractConnPool.maxTotal, org.apache.http.pool.AbstractConnPool.lock, org.apache.http.pool.AbstractConnPool.routeToPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract org.apache.http.pool.PoolEntry createEntry(java.lang.Object arg0, java.lang.Object arg1);

    protected void onLease(org.apache.http.pool.PoolEntry arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onRelease(org.apache.http.pool.PoolEntry arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isShutdown() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.isShutDown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void shutdown() throws java.io.IOException {
        // Байткод инструкций: 85
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.LinkedList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.pool.PoolEntry.close и другие...
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.isShutDown, org.apache.http.pool.AbstractConnPool.lock, org.apache.http.pool.AbstractConnPool.available, org.apache.http.pool.AbstractConnPool.leased, org.apache.http.pool.AbstractConnPool.routeToPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.http.pool.RouteSpecificPool getPool(java.lang.Object arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.util.Map.get, org.apache.http.pool.AbstractConnPool$1.<init>, java.util.Map.put
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.routeToPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future lease(java.lang.Object arg0, java.lang.Object arg1, org.apache.http.concurrent.FutureCallback arg2) {
        // Байткод инструкций: 24
        // Строковые константы: "Route", "Connection pool shut down"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Asserts.check, org.apache.http.pool.AbstractConnPool$2.<init>
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.isShutDown, org.apache.http.pool.AbstractConnPool.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.concurrent.Future lease(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.pool.AbstractConnPool.lease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.http.pool.PoolEntry getPoolEntryBlocking(java.lang.Object arg0, java.lang.Object arg1, long arg2, java.util.concurrent.TimeUnit arg3, org.apache.http.pool.PoolEntryFuture arg4) throws java.io.IOException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 267
        // Строковые константы: "Connection pool shut down", "Timeout waiting for connection"
        // Вызовы методов: java.lang.System.currentTimeMillis, java.util.concurrent.TimeUnit.toMillis, java.util.Date.<init>, java.util.concurrent.locks.Lock.lock, org.apache.http.pool.AbstractConnPool.getPool и другие...
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.lock, org.apache.http.pool.AbstractConnPool.isShutDown, org.apache.http.pool.AbstractConnPool.available, org.apache.http.pool.AbstractConnPool.leased, org.apache.http.pool.AbstractConnPool.maxTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void release(org.apache.http.pool.PoolEntry arg0, boolean arg1) {
        // Байткод инструкций: 72
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.Set.remove, org.apache.http.pool.PoolEntry.getRoute, org.apache.http.pool.AbstractConnPool.getPool, org.apache.http.pool.RouteSpecificPool.free и другие...
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.lock, org.apache.http.pool.AbstractConnPool.leased, org.apache.http.pool.AbstractConnPool.isShutDown, org.apache.http.pool.AbstractConnPool.available, org.apache.http.pool.AbstractConnPool.pending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getMax(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map.get, java.lang.Integer.intValue
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.maxPerRoute, org.apache.http.pool.AbstractConnPool.defaultMaxPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxTotal(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Max value"
        // Вызовы методов: org.apache.http.util.Args.notNegative, java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.lock, org.apache.http.pool.AbstractConnPool.maxTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxTotal() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.lock, org.apache.http.pool.AbstractConnPool.maxTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDefaultMaxPerRoute(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Max per route value"
        // Вызовы методов: org.apache.http.util.Args.notNegative, java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.lock, org.apache.http.pool.AbstractConnPool.defaultMaxPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDefaultMaxPerRoute() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.lock, org.apache.http.pool.AbstractConnPool.defaultMaxPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxPerRoute(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "Route", "Max per route value"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.util.Args.notNegative, java.util.concurrent.locks.Lock.lock, java.lang.Integer.valueOf, java.util.Map.put
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.lock, org.apache.http.pool.AbstractConnPool.maxPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxPerRoute(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Route"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.concurrent.locks.Lock.lock, org.apache.http.pool.AbstractConnPool.getMax, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.pool.PoolStats getTotalStats() {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.Set.size, java.util.LinkedList.size, org.apache.http.pool.PoolStats.<init>, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.lock, org.apache.http.pool.AbstractConnPool.leased, org.apache.http.pool.AbstractConnPool.pending, org.apache.http.pool.AbstractConnPool.available, org.apache.http.pool.AbstractConnPool.maxTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.pool.PoolStats getStats(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "Route"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.concurrent.locks.Lock.lock, org.apache.http.pool.AbstractConnPool.getPool, org.apache.http.pool.RouteSpecificPool.getLeasedCount, org.apache.http.pool.RouteSpecificPool.getPendingCount
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void enumAvailable(org.apache.http.pool.PoolEntryCallback arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.LinkedList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.pool.PoolEntryCallback.process и другие...
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.lock, org.apache.http.pool.AbstractConnPool.available
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void enumLeased(org.apache.http.pool.PoolEntryCallback arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.pool.PoolEntryCallback.process
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.lock, org.apache.http.pool.AbstractConnPool.leased
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void purgePoolMap() {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.routeToPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeIdle(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "Time unit"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.concurrent.TimeUnit.toMillis, java.lang.System.currentTimeMillis, org.apache.http.pool.AbstractConnPool$3.<init>, org.apache.http.pool.AbstractConnPool.enumAvailable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeExpired() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.System.currentTimeMillis, org.apache.http.pool.AbstractConnPool$4.<init>, org.apache.http.pool.AbstractConnPool.enumAvailable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 38
        // Строковые константы: "[leased: ", "][available: ", "][pending: " и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.pool.AbstractConnPool.leased, org.apache.http.pool.AbstractConnPool.available, org.apache.http.pool.AbstractConnPool.pending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void release(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.pool.AbstractConnPool.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.apache.http.pool.PoolEntry access$000(org.apache.http.pool.AbstractConnPool arg0, java.lang.Object arg1, java.lang.Object arg2, long arg3, java.util.concurrent.TimeUnit arg4, org.apache.http.pool.PoolEntryFuture arg5) throws java.io.IOException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.pool.AbstractConnPool.getPoolEntryBlocking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

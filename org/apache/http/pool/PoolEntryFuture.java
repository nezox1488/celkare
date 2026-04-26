package org.apache.http.pool;

// Декомпилировано с демаппингом из: org/apache/http/pool/PoolEntryFuture.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

abstract class PoolEntryFuture implements java.util.concurrent.Future {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.locks.Lock lock;
    private final org.apache.http.concurrent.FutureCallback callback;
    private final java.util.concurrent.locks.Condition condition;
    private volatile boolean cancelled;
    private volatile boolean completed;
    private java.lang.Object result;

    // ========== МЕТОДЫ ==========

    PoolEntryFuture(java.util.concurrent.locks.Lock arg0, org.apache.http.concurrent.FutureCallback arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.locks.Lock.newCondition
        // Доступ к полям: org.apache.http.pool.PoolEntryFuture.lock, org.apache.http.pool.PoolEntryFuture.condition, org.apache.http.pool.PoolEntryFuture.callback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel(boolean arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock, org.apache.http.concurrent.FutureCallback.cancelled, java.util.concurrent.locks.Condition.signalAll
        // Доступ к полям: org.apache.http.pool.PoolEntryFuture.lock, org.apache.http.pool.PoolEntryFuture.completed, org.apache.http.pool.PoolEntryFuture.cancelled, org.apache.http.pool.PoolEntryFuture.callback, org.apache.http.pool.PoolEntryFuture.condition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCancelled() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.pool.PoolEntryFuture.cancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isDone() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.pool.PoolEntryFuture.completed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get() throws java.lang.InterruptedException, java.util.concurrent.ExecutionException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.pool.PoolEntryFuture.get, java.util.concurrent.ExecutionException.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        // Байткод инструкций: 77
        // Строковые константы: "Time unit"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock, org.apache.http.pool.PoolEntryFuture.getPoolEntry, org.apache.http.concurrent.FutureCallback.completed и другие...
        // Доступ к полям: org.apache.http.pool.PoolEntryFuture.lock, org.apache.http.pool.PoolEntryFuture.completed, org.apache.http.pool.PoolEntryFuture.result, org.apache.http.pool.PoolEntryFuture.callback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.lang.Object getPoolEntry(long arg0, java.util.concurrent.TimeUnit arg1) throws java.io.IOException, java.lang.InterruptedException, java.util.concurrent.TimeoutException;

    public boolean await(java.util.Date arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 53
        // Строковые константы: "Operation interrupted", "Operation interrupted"
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.lang.InterruptedException.<init>, java.util.concurrent.locks.Condition.awaitUntil, java.util.concurrent.locks.Condition.await, java.util.concurrent.locks.Lock.unlock и другие...
        // Доступ к полям: org.apache.http.pool.PoolEntryFuture.lock, org.apache.http.pool.PoolEntryFuture.cancelled, org.apache.http.pool.PoolEntryFuture.condition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void wakeup() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Condition.signalAll, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.pool.PoolEntryFuture.lock, org.apache.http.pool.PoolEntryFuture.condition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

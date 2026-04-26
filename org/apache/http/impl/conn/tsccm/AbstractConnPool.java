package org.apache.http.impl.conn.tsccm;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/tsccm/AbstractConnPool.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractConnPool {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    protected final java.util.concurrent.locks.Lock poolLock;
    protected java.util.Set leasedConnections;
    protected int numConnections;
    protected volatile boolean isShutDown;
    protected java.util.Set issuedConnections;
    protected java.lang.ref.ReferenceQueue refQueue;
    protected org.apache.http.impl.conn.IdleConnectionHandler idleConnHandler;

    // ========== МЕТОДЫ ==========

    protected AbstractConnPool() {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, java.util.HashSet.<init>, org.apache.http.impl.conn.IdleConnectionHandler.<init>
        // Доступ к полям: org.apache.http.impl.conn.tsccm.AbstractConnPool.log, org.apache.http.impl.conn.tsccm.AbstractConnPool.leasedConnections, org.apache.http.impl.conn.tsccm.AbstractConnPool.idleConnHandler, org.apache.http.impl.conn.tsccm.AbstractConnPool.poolLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void enableConnectionGC() throws java.lang.IllegalStateException {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final org.apache.http.impl.conn.tsccm.BasicPoolEntry getEntry(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1, long arg2, java.util.concurrent.TimeUnit arg3) throws org.apache.http.conn.ConnectionPoolTimeoutException, java.lang.InterruptedException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.conn.tsccm.AbstractConnPool.requestPoolEntry, org.apache.http.impl.conn.tsccm.PoolEntryRequest.getPoolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract org.apache.http.impl.conn.tsccm.PoolEntryRequest requestPoolEntry(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1);

    public abstract void freeEntry(org.apache.http.impl.conn.tsccm.BasicPoolEntry arg0, boolean arg1, long arg2, java.util.concurrent.TimeUnit arg3);

    public void handleReference(java.lang.ref.Reference arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void handleLostEntry(org.apache.http.conn.routing.HttpRoute arg0);

    public void closeIdleConnections(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Time unit"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.concurrent.locks.Lock.lock, java.util.concurrent.TimeUnit.toMillis, org.apache.http.impl.conn.IdleConnectionHandler.closeIdleConnections, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.impl.conn.tsccm.AbstractConnPool.poolLock, org.apache.http.impl.conn.tsccm.AbstractConnPool.idleConnHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeExpiredConnections() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.apache.http.impl.conn.IdleConnectionHandler.closeExpiredConnections, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.impl.conn.tsccm.AbstractConnPool.poolLock, org.apache.http.impl.conn.tsccm.AbstractConnPool.idleConnHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void deleteClosedConnections();

    public void shutdown() {
        // Байткод инструкций: 54
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.AbstractConnPool.poolLock, org.apache.http.impl.conn.tsccm.AbstractConnPool.isShutDown, org.apache.http.impl.conn.tsccm.AbstractConnPool.leasedConnections, org.apache.http.impl.conn.tsccm.AbstractConnPool.idleConnHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void closeConnection(org.apache.http.conn.OperatedClientConnection arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "I/O error closing connection"
        // Вызовы методов: org.apache.http.conn.OperatedClientConnection.close, org.apache.commons.logging.Log.debug
        // Доступ к полям: org.apache.http.impl.conn.tsccm.AbstractConnPool.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

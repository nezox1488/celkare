package org.apache.http.impl.conn.tsccm;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/tsccm/ConnPoolByRoute.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ConnPoolByRoute extends org.apache.http.impl.conn.tsccm.AbstractConnPool {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final java.util.concurrent.locks.Lock poolLock;
    protected final org.apache.http.conn.ClientConnectionOperator operator;
    protected final org.apache.http.conn.params.ConnPerRoute connPerRoute;
    protected final java.util.Set leasedConnections;
    protected final java.util.Queue freeConnections;
    protected final java.util.Queue waitingThreads;
    protected final java.util.Map routeToPool;
    private final long connTTL;
    private final java.util.concurrent.TimeUnit connTTLTimeUnit;
    protected volatile boolean shutdown;
    protected volatile int maxTotalConnections;
    protected volatile int numConnections;

    // ========== МЕТОДЫ ==========

    public ConnPoolByRoute(org.apache.http.conn.ClientConnectionOperator arg0, org.apache.http.conn.params.ConnPerRoute arg1, int arg2) {
        // Байткод инструкций: 8
        // Числовые константы: -1
        // Вызовы методов: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ConnPoolByRoute(org.apache.http.conn.ClientConnectionOperator arg0, org.apache.http.conn.params.ConnPerRoute arg1, int arg2, long arg3, java.util.concurrent.TimeUnit arg4) {
        // Байткод инструкций: 51
        // Строковые константы: "Connection operator", "Connections per route"
        // Вызовы методов: org.apache.http.impl.conn.tsccm.AbstractConnPool.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.util.Args.notNull, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.createFreeConnQueue и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.log, org.apache.http.impl.conn.tsccm.AbstractConnPool.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.AbstractConnPool.leasedConnections, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.leasedConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.concurrent.locks.Lock getLock() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ConnPoolByRoute(org.apache.http.conn.ClientConnectionOperator arg0, org.apache.http.params.HttpParams arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.conn.params.ConnManagerParams.getMaxConnectionsPerRoute, org.apache.http.conn.params.ConnManagerParams.getMaxTotalConnections, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Queue createFreeConnQueue() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.LinkedList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Queue createWaitingThreadQueue() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.LinkedList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.Map createRouteToPoolMap() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.impl.conn.tsccm.RouteSpecificPool newRouteSpecificPool(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.tsccm.RouteSpecificPool.<init>
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.connPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.impl.conn.tsccm.WaitingThread newWaitingThread(java.util.concurrent.locks.Condition arg0, org.apache.http.impl.conn.tsccm.RouteSpecificPool arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.tsccm.WaitingThread.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void closeConnection(org.apache.http.impl.conn.tsccm.BasicPoolEntry arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "I/O error closing connection"
        // Вызовы методов: org.apache.http.impl.conn.tsccm.BasicPoolEntry.getConnection, org.apache.http.conn.OperatedClientConnection.close, org.apache.commons.logging.Log.debug
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.impl.conn.tsccm.RouteSpecificPool getRoutePool(org.apache.http.conn.routing.HttpRoute arg0, boolean arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.Map.get, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.newRouteSpecificPool, java.util.Map.put, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.routeToPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getConnectionsInPool(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.getRoutePool, org.apache.http.impl.conn.tsccm.RouteSpecificPool.getEntryCount, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getConnectionsInPool() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.numConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.impl.conn.tsccm.PoolEntryRequest requestPoolEntry(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.tsccm.WaitingThreadAborter.<init>, org.apache.http.impl.conn.tsccm.ConnPoolByRoute$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.impl.conn.tsccm.BasicPoolEntry getEntryBlocking(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1, long arg2, java.util.concurrent.TimeUnit arg3, org.apache.http.impl.conn.tsccm.WaitingThreadAborter arg4) throws org.apache.http.conn.ConnectionPoolTimeoutException, java.lang.InterruptedException {
        // Байткод инструкций: 272
        // Строковые константы: "Connection pool shut down", "[", "] total kept alive: " и еще 12
        // Вызовы методов: java.lang.System.currentTimeMillis, java.util.concurrent.TimeUnit.toMillis, java.util.Date.<init>, java.util.concurrent.locks.Lock.lock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.getRoutePool и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.shutdown, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.log, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.freeConnections, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.leasedConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void freeEntry(org.apache.http.impl.conn.tsccm.BasicPoolEntry arg0, boolean arg1, long arg2, java.util.concurrent.TimeUnit arg3) {
        // Байткод инструкций: 148
        // Строковые константы: "Releasing connection [", "][", "]" и еще 6
        // Вызовы методов: org.apache.http.impl.conn.tsccm.BasicPoolEntry.getPlannedRoute, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.impl.conn.tsccm.BasicPoolEntry.getState и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.log, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.shutdown, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.leasedConnections, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.freeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.impl.conn.tsccm.BasicPoolEntry getFreeEntry(org.apache.http.impl.conn.tsccm.RouteSpecificPool arg0, java.lang.Object arg1) {
        // Байткод инструкций: 135
        // Строковые константы: "Getting free connection [", "][", "]" и еще 6
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.apache.http.impl.conn.tsccm.RouteSpecificPool.allocEntry, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.log, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.freeConnections, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.numConnections, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.leasedConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.impl.conn.tsccm.BasicPoolEntry createEntry(org.apache.http.impl.conn.tsccm.RouteSpecificPool arg0, org.apache.http.conn.ClientConnectionOperator arg1) {
        // Байткод инструкций: 64
        // Строковые константы: "Creating new connection [", "]"
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.impl.conn.tsccm.RouteSpecificPool.getRoute, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.log, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.connTTL, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.connTTLTimeUnit, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.numConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void deleteEntry(org.apache.http.impl.conn.tsccm.BasicPoolEntry arg0) {
        // Байткод инструкций: 71
        // Строковые константы: "Deleting connection [", "][", "]"
        // Вызовы методов: org.apache.http.impl.conn.tsccm.BasicPoolEntry.getPlannedRoute, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.impl.conn.tsccm.BasicPoolEntry.getState и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.log, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.numConnections, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.routeToPool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void deleteLeastUsedEntry() {
        // Байткод инструкций: 39
        // Строковые константы: "No free connection to delete"
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.Queue.remove, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.deleteEntry, org.apache.commons.logging.Log.isDebugEnabled, org.apache.commons.logging.Log.debug
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.freeConnections, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleLostEntry(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.getRoutePool, org.apache.http.impl.conn.tsccm.RouteSpecificPool.dropEntry, org.apache.http.impl.conn.tsccm.RouteSpecificPool.isUnused, java.util.Map.remove
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.routeToPool, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.numConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyWaitingThread(org.apache.http.impl.conn.tsccm.RouteSpecificPool arg0) {
        // Байткод инструкций: 83
        // Строковые константы: "Notifying thread waiting on po...", "]", "Notifying thread waiting on an..." и еще 1
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, org.apache.http.impl.conn.tsccm.RouteSpecificPool.hasThread, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.log, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.waitingThreads
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deleteClosedConnections() {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.Queue.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.impl.conn.tsccm.BasicPoolEntry.getConnection
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.freeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeIdleConnections(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 103
        // Строковые константы: "Time unit", "Closing connections idle longe...", " " и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.log, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.freeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeExpiredConnections() {
        // Байткод инструкций: 68
        // Строковые константы: "Closing expired connections", "Closing connection expired @ "
        // Вызовы методов: org.apache.commons.logging.Log.debug, java.lang.System.currentTimeMillis, java.util.concurrent.locks.Lock.lock, java.util.Queue.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.log, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.freeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() {
        // Байткод инструкций: 114
        // Строковые константы: "Closing connection [", "][", "]"
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.shutdown, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.leasedConnections, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.freeConnections, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setMaxTotalConnections(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.maxTotalConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxTotalConnections() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.maxTotalConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.concurrent.locks.Lock access$000(org.apache.http.impl.conn.tsccm.ConnPoolByRoute arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.poolLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

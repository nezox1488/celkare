package org.apache.http.impl.conn.tsccm;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/tsccm/ThreadSafeClientConnManager.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ThreadSafeClientConnManager implements org.apache.http.conn.ClientConnectionManager {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    protected final org.apache.http.conn.scheme.SchemeRegistry schemeRegistry;
    protected final org.apache.http.impl.conn.tsccm.AbstractConnPool connectionPool;
    protected final org.apache.http.impl.conn.tsccm.ConnPoolByRoute pool;
    protected final org.apache.http.conn.ClientConnectionOperator connOperator;
    protected final org.apache.http.conn.params.ConnPerRouteBean connPerRoute;

    // ========== МЕТОДЫ ==========

    public ThreadSafeClientConnManager(org.apache.http.conn.scheme.SchemeRegistry arg0) {
        // Байткод инструкций: 6
        // Числовые константы: -1
        // Вызовы методов: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.<init>
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ThreadSafeClientConnManager() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.SchemeRegistryFactory.createDefault, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ThreadSafeClientConnManager(org.apache.http.conn.scheme.SchemeRegistry arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.conn.params.ConnPerRouteBean.<init>, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ThreadSafeClientConnManager(org.apache.http.conn.scheme.SchemeRegistry arg0, long arg1, java.util.concurrent.TimeUnit arg2, org.apache.http.conn.params.ConnPerRouteBean arg3) {
        // Байткод инструкций: 33
        // Строковые константы: "Scheme registry"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.createConnectionOperator
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.log, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.schemeRegistry, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.connPerRoute, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.connOperator, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ThreadSafeClientConnManager(org.apache.http.params.HttpParams arg0, org.apache.http.conn.scheme.SchemeRegistry arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "Scheme registry"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.http.conn.params.ConnPerRouteBean.<init>
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.log, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.schemeRegistry, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.connPerRoute, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.connOperator, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void finalize() throws java.lang.Throwable {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.shutdown, java.lang.Object.finalize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.apache.http.impl.conn.tsccm.AbstractConnPool createConnectionPool(org.apache.http.params.HttpParams arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.<init>
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.connOperator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.impl.conn.tsccm.ConnPoolByRoute createConnectionPool(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.<init>
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.connOperator, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.connPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.conn.ClientConnectionOperator createConnectionOperator(org.apache.http.conn.scheme.SchemeRegistry arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.DefaultClientConnectionOperator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.scheme.SchemeRegistry getSchemeRegistry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.schemeRegistry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.conn.ClientConnectionRequest requestConnection(org.apache.http.conn.routing.HttpRoute arg0, java.lang.Object arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.requestPoolEntry, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager$1.<init>
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void releaseConnection(org.apache.http.conn.ManagedClientConnection arg0, long arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 167
        // Строковые константы: "Connection class mismatch, con...", "Connection not obtained from t...", "Released connection is reusabl..." и еще 6
        // Вызовы методов: org.apache.http.util.Args.check, org.apache.http.impl.conn.tsccm.BasicPooledConnAdapter.getPoolEntry, org.apache.http.impl.conn.tsccm.BasicPooledConnAdapter.getManager, org.apache.http.util.Asserts.check, org.apache.http.impl.conn.tsccm.BasicPooledConnAdapter.isOpen и другие...
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.log, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() {
        // Байткод инструкций: 8
        // Строковые константы: "Shutting down"
        // Вызовы методов: org.apache.commons.logging.Log.debug, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.shutdown
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.log, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getConnectionsInPool(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.getConnectionsInPool
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getConnectionsInPool() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.getConnectionsInPool
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void closeIdleConnections(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Closing connections idle longe...", " "
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.commons.logging.Log.debug
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.log, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeExpiredConnections() {
        // Байткод инструкций: 8
        // Строковые константы: "Closing expired connections"
        // Вызовы методов: org.apache.commons.logging.Log.debug, org.apache.http.impl.conn.tsccm.ConnPoolByRoute.closeExpiredConnections
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.log, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxTotal() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.getMaxTotalConnections
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxTotal(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.setMaxTotalConnections
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.pool
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDefaultMaxPerRoute() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.conn.params.ConnPerRouteBean.getDefaultMaxPerRoute
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.connPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setDefaultMaxPerRoute(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.params.ConnPerRouteBean.setDefaultMaxPerRoute
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.connPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxForRoute(org.apache.http.conn.routing.HttpRoute arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.conn.params.ConnPerRouteBean.getMaxForRoute
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.connPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxForRoute(org.apache.http.conn.routing.HttpRoute arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.conn.params.ConnPerRouteBean.setMaxForRoute
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.connPerRoute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.apache.commons.logging.Log access$000(org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

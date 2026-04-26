package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/AbstractPooledConnAdapter.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractPooledConnAdapter extends org.apache.http.impl.conn.AbstractClientConnAdapter {

    // ========== ПОЛЯ ==========
    protected volatile org.apache.http.impl.conn.AbstractPoolEntry poolEntry;

    // ========== МЕТОДЫ ==========

    protected AbstractPooledConnAdapter(org.apache.http.conn.ClientConnectionManager arg0, org.apache.http.impl.conn.AbstractPoolEntry arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.<init>
        // Доступ к полям: org.apache.http.impl.conn.AbstractPoolEntry.connection, org.apache.http.impl.conn.AbstractPooledConnAdapter.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getId() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.http.impl.conn.AbstractPoolEntry getPoolEntry() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.conn.AbstractPooledConnAdapter.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void assertValid(org.apache.http.impl.conn.AbstractPoolEntry arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.AbstractPooledConnAdapter.isReleased, org.apache.http.impl.conn.ConnectionShutdownException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void assertAttached() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.ConnectionShutdownException.<init>
        // Доступ к полям: org.apache.http.impl.conn.AbstractPooledConnAdapter.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void detach() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.conn.AbstractClientConnAdapter.detach
        // Доступ к полям: org.apache.http.impl.conn.AbstractPooledConnAdapter.poolEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.routing.HttpRoute getRoute() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.impl.conn.AbstractPooledConnAdapter.getPoolEntry, org.apache.http.impl.conn.AbstractPooledConnAdapter.assertValid, org.apache.http.conn.routing.RouteTracker.toRoute
        // Доступ к полям: org.apache.http.impl.conn.AbstractPoolEntry.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void open(org.apache.http.conn.routing.HttpRoute arg0, org.apache.http.protocol.HttpContext arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.AbstractPooledConnAdapter.getPoolEntry, org.apache.http.impl.conn.AbstractPooledConnAdapter.assertValid, org.apache.http.impl.conn.AbstractPoolEntry.open
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void tunnelTarget(boolean arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.conn.AbstractPooledConnAdapter.getPoolEntry, org.apache.http.impl.conn.AbstractPooledConnAdapter.assertValid, org.apache.http.impl.conn.AbstractPoolEntry.tunnelTarget
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void tunnelProxy(org.apache.http.HttpHost arg0, boolean arg1, org.apache.http.params.HttpParams arg2) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.AbstractPooledConnAdapter.getPoolEntry, org.apache.http.impl.conn.AbstractPooledConnAdapter.assertValid, org.apache.http.impl.conn.AbstractPoolEntry.tunnelProxy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void layerProtocol(org.apache.http.protocol.HttpContext arg0, org.apache.http.params.HttpParams arg1) throws java.io.IOException {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.http.impl.conn.AbstractPooledConnAdapter.getPoolEntry, org.apache.http.impl.conn.AbstractPooledConnAdapter.assertValid, org.apache.http.impl.conn.AbstractPoolEntry.layerProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.impl.conn.AbstractPooledConnAdapter.getPoolEntry, org.apache.http.impl.conn.AbstractPoolEntry.shutdownEntry, org.apache.http.impl.conn.AbstractPooledConnAdapter.getWrappedConnection, org.apache.http.conn.OperatedClientConnection.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.impl.conn.AbstractPooledConnAdapter.getPoolEntry, org.apache.http.impl.conn.AbstractPoolEntry.shutdownEntry, org.apache.http.impl.conn.AbstractPooledConnAdapter.getWrappedConnection, org.apache.http.conn.OperatedClientConnection.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getState() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.impl.conn.AbstractPooledConnAdapter.getPoolEntry, org.apache.http.impl.conn.AbstractPooledConnAdapter.assertValid, org.apache.http.impl.conn.AbstractPoolEntry.getState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setState(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.conn.AbstractPooledConnAdapter.getPoolEntry, org.apache.http.impl.conn.AbstractPooledConnAdapter.assertValid, org.apache.http.impl.conn.AbstractPoolEntry.setState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

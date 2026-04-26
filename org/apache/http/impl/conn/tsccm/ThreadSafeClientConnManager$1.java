package org.apache.http.impl.conn.tsccm;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/tsccm/ThreadSafeClientConnManager$1.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class ThreadSafeClientConnManager$1 implements org.apache.http.conn.ClientConnectionRequest {

    // ========== ПОЛЯ ==========
    final org.apache.http.impl.conn.tsccm.PoolEntryRequest val$poolRequest;
    final org.apache.http.conn.routing.HttpRoute val$route;
    final org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager this$0;

    // ========== МЕТОДЫ ==========

    ThreadSafeClientConnManager$1(org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager arg0, org.apache.http.impl.conn.tsccm.PoolEntryRequest arg1, org.apache.http.conn.routing.HttpRoute arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager$1.this$0, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager$1.val$poolRequest, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager$1.val$route
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void abortRequest() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.conn.tsccm.PoolEntryRequest.abortRequest
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager$1.val$poolRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.conn.ManagedClientConnection getConnection(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException, org.apache.http.conn.ConnectionPoolTimeoutException {
        // Байткод инструкций: 41
        // Строковые константы: "Route", "Get connection: ", ", timeout = "
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager.access$000, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager$1.val$route, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager$1.this$0, org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager$1.val$poolRequest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

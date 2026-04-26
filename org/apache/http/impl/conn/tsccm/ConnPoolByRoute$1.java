package org.apache.http.impl.conn.tsccm;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/tsccm/ConnPoolByRoute$1.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class ConnPoolByRoute$1 implements org.apache.http.impl.conn.tsccm.PoolEntryRequest {

    // ========== ПОЛЯ ==========
    final org.apache.http.impl.conn.tsccm.WaitingThreadAborter val$aborter;
    final org.apache.http.conn.routing.HttpRoute val$route;
    final java.lang.Object val$state;
    final org.apache.http.impl.conn.tsccm.ConnPoolByRoute this$0;

    // ========== МЕТОДЫ ==========

    ConnPoolByRoute$1(org.apache.http.impl.conn.tsccm.ConnPoolByRoute arg0, org.apache.http.impl.conn.tsccm.WaitingThreadAborter arg1, org.apache.http.conn.routing.HttpRoute arg2, java.lang.Object arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute$1.this$0, org.apache.http.impl.conn.tsccm.ConnPoolByRoute$1.val$aborter, org.apache.http.impl.conn.tsccm.ConnPoolByRoute$1.val$route, org.apache.http.impl.conn.tsccm.ConnPoolByRoute$1.val$state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void abortRequest() {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.access$000, java.util.concurrent.locks.Lock.lock, org.apache.http.impl.conn.tsccm.WaitingThreadAborter.abort, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute$1.this$0, org.apache.http.impl.conn.tsccm.ConnPoolByRoute$1.val$aborter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.impl.conn.tsccm.BasicPoolEntry getPoolEntry(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException, org.apache.http.conn.ConnectionPoolTimeoutException {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.conn.tsccm.ConnPoolByRoute.getEntryBlocking
        // Доступ к полям: org.apache.http.impl.conn.tsccm.ConnPoolByRoute$1.this$0, org.apache.http.impl.conn.tsccm.ConnPoolByRoute$1.val$route, org.apache.http.impl.conn.tsccm.ConnPoolByRoute$1.val$state, org.apache.http.impl.conn.tsccm.ConnPoolByRoute$1.val$aborter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/PoolingHttpClientConnectionManager$1.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class PoolingHttpClientConnectionManager$1 implements org.apache.http.conn.ConnectionRequest {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.Future val$future;
    final org.apache.http.impl.conn.PoolingHttpClientConnectionManager this$0;

    // ========== МЕТОДЫ ==========

    PoolingHttpClientConnectionManager$1(org.apache.http.impl.conn.PoolingHttpClientConnectionManager arg0, java.util.concurrent.Future arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$1.this$0, org.apache.http.impl.conn.PoolingHttpClientConnectionManager$1.val$future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean cancel() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.Future.cancel
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$1.val$future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.HttpClientConnection get(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException, java.util.concurrent.ExecutionException, org.apache.http.conn.ConnectionPoolTimeoutException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.impl.conn.PoolingHttpClientConnectionManager.leaseConnection
        // Доступ к полям: org.apache.http.impl.conn.PoolingHttpClientConnectionManager$1.this$0, org.apache.http.impl.conn.PoolingHttpClientConnectionManager$1.val$future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/HttpRequestTaskCallable.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class HttpRequestTaskCallable implements java.util.concurrent.Callable {

    // ========== ПОЛЯ ==========
    private final org.apache.http.client.methods.HttpUriRequest request;
    private final org.apache.http.client.HttpClient httpclient;
    private final java.util.concurrent.atomic.AtomicBoolean cancelled;
    private final long scheduled;
    private long started;
    private long ended;
    private final org.apache.http.protocol.HttpContext context;
    private final org.apache.http.client.ResponseHandler responseHandler;
    private final org.apache.http.concurrent.FutureCallback callback;
    private final org.apache.http.impl.client.FutureRequestExecutionMetrics metrics;

    // ========== МЕТОДЫ ==========

    HttpRequestTaskCallable(org.apache.http.client.HttpClient arg0, org.apache.http.client.methods.HttpUriRequest arg1, org.apache.http.protocol.HttpContext arg2, org.apache.http.client.ResponseHandler arg3, org.apache.http.concurrent.FutureCallback arg4, org.apache.http.impl.client.FutureRequestExecutionMetrics arg5) {
        // Байткод инструкций: 36
        // Числовые константы: -1, -1
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicBoolean.<init>, java.lang.System.currentTimeMillis
        // Доступ к полям: org.apache.http.impl.client.HttpRequestTaskCallable.cancelled, org.apache.http.impl.client.HttpRequestTaskCallable.scheduled, org.apache.http.impl.client.HttpRequestTaskCallable.started, org.apache.http.impl.client.HttpRequestTaskCallable.ended, org.apache.http.impl.client.HttpRequestTaskCallable.httpclient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getScheduled() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.HttpRequestTaskCallable.scheduled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getStarted() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.HttpRequestTaskCallable.started
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getEnded() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.HttpRequestTaskCallable.ended
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Object call() throws java.lang.Exception {
        // Байткод инструкций: 126
        // Строковые константы: "call has been cancelled for re..."
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.get, org.apache.http.impl.client.FutureRequestExecutionMetrics.getActiveConnections, java.util.concurrent.atomic.AtomicLong.incrementAndGet, java.lang.System.currentTimeMillis, org.apache.http.impl.client.FutureRequestExecutionMetrics.getScheduledConnections и другие...
        // Доступ к полям: org.apache.http.impl.client.HttpRequestTaskCallable.cancelled, org.apache.http.impl.client.HttpRequestTaskCallable.metrics, org.apache.http.impl.client.HttpRequestTaskCallable.started, org.apache.http.impl.client.HttpRequestTaskCallable.httpclient, org.apache.http.impl.client.HttpRequestTaskCallable.request
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void cancel() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.set, org.apache.http.concurrent.FutureCallback.cancelled
        // Доступ к полям: org.apache.http.impl.client.HttpRequestTaskCallable.cancelled, org.apache.http.impl.client.HttpRequestTaskCallable.callback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/FutureRequestExecutionService.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class FutureRequestExecutionService implements java.io.Closeable {

    // ========== ПОЛЯ ==========
    private final org.apache.http.client.HttpClient httpclient;
    private final java.util.concurrent.ExecutorService executorService;
    private final org.apache.http.impl.client.FutureRequestExecutionMetrics metrics;
    private final java.util.concurrent.atomic.AtomicBoolean closed;

    // ========== МЕТОДЫ ==========

    public FutureRequestExecutionService(org.apache.http.client.HttpClient arg0, java.util.concurrent.ExecutorService arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.impl.client.FutureRequestExecutionMetrics.<init>, java.util.concurrent.atomic.AtomicBoolean.<init>
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionService.metrics, org.apache.http.impl.client.FutureRequestExecutionService.closed, org.apache.http.impl.client.FutureRequestExecutionService.httpclient, org.apache.http.impl.client.FutureRequestExecutionService.executorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.impl.client.HttpRequestFutureTask execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.protocol.HttpContext arg1, org.apache.http.client.ResponseHandler arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.client.FutureRequestExecutionService.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.impl.client.HttpRequestFutureTask execute(org.apache.http.client.methods.HttpUriRequest arg0, org.apache.http.protocol.HttpContext arg1, org.apache.http.client.ResponseHandler arg2, org.apache.http.concurrent.FutureCallback arg3) {
        // Байткод инструкций: 39
        // Строковые константы: "Close has been called on this ..."
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.get, java.lang.IllegalStateException.<init>, org.apache.http.impl.client.FutureRequestExecutionMetrics.getScheduledConnections, java.util.concurrent.atomic.AtomicLong.incrementAndGet, org.apache.http.impl.client.HttpRequestTaskCallable.<init>
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionService.closed, org.apache.http.impl.client.FutureRequestExecutionService.metrics, org.apache.http.impl.client.FutureRequestExecutionService.httpclient, org.apache.http.impl.client.FutureRequestExecutionService.executorService
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.impl.client.FutureRequestExecutionMetrics metrics() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionService.metrics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.set, java.util.concurrent.ExecutorService.shutdownNow, java.io.Closeable.close
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionService.closed, org.apache.http.impl.client.FutureRequestExecutionService.executorService, org.apache.http.impl.client.FutureRequestExecutionService.httpclient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

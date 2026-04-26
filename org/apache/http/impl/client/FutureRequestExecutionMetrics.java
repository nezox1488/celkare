package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/FutureRequestExecutionMetrics.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public final class FutureRequestExecutionMetrics {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicLong activeConnections;
    private final java.util.concurrent.atomic.AtomicLong scheduledConnections;
    private final org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter successfulConnections;
    private final org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter failedConnections;
    private final org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter requests;
    private final org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter tasks;

    // ========== МЕТОДЫ ==========

    FutureRequestExecutionMetrics() {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicLong.<init>, org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.<init>
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.activeConnections, org.apache.http.impl.client.FutureRequestExecutionMetrics.scheduledConnections, org.apache.http.impl.client.FutureRequestExecutionMetrics.successfulConnections, org.apache.http.impl.client.FutureRequestExecutionMetrics.failedConnections, org.apache.http.impl.client.FutureRequestExecutionMetrics.requests
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.concurrent.atomic.AtomicLong getActiveConnections() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.activeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.concurrent.atomic.AtomicLong getScheduledConnections() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.scheduledConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter getSuccessfulConnections() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.successfulConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter getFailedConnections() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.failedConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter getRequests() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.requests
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter getTasks() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.tasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getActiveConnectionCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.activeConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getScheduledConnectionCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.scheduledConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getSuccessfulConnectionCount() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.count
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.successfulConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getSuccessfulConnectionAverageDuration() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.averageDuration
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.successfulConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getFailedConnectionCount() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.count
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.failedConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getFailedConnectionAverageDuration() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.averageDuration
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.failedConnections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getRequestCount() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.count
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.requests
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getRequestAverageDuration() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.averageDuration
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.requests
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getTaskCount() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.count
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.tasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getTaskAverageDuration() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.averageDuration
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.tasks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 41
        // Строковые константы: "[activeConnections=", ", scheduledConnections=", ", successfulConnections=" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics.activeConnections, org.apache.http.impl.client.FutureRequestExecutionMetrics.scheduledConnections, org.apache.http.impl.client.FutureRequestExecutionMetrics.successfulConnections, org.apache.http.impl.client.FutureRequestExecutionMetrics.failedConnections, org.apache.http.impl.client.FutureRequestExecutionMetrics.requests
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

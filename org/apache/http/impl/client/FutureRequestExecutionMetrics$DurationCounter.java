package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/FutureRequestExecutionMetrics$DurationCounter.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class FutureRequestExecutionMetrics$DurationCounter {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.atomic.AtomicLong count;
    private final java.util.concurrent.atomic.AtomicLong cumulativeDuration;

    // ========== МЕТОДЫ ==========

    FutureRequestExecutionMetrics$DurationCounter() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicLong.<init>
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.count, org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.cumulativeDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void increment(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.incrementAndGet, java.lang.System.currentTimeMillis, java.util.concurrent.atomic.AtomicLong.addAndGet
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.count, org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.cumulativeDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long count() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long averageDuration() {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.count, org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.cumulativeDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 21
        // Строковые константы: "[count=", ", averageDuration=", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.count, org.apache.http.impl.client.FutureRequestExecutionMetrics$DurationCounter.averageDuration, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

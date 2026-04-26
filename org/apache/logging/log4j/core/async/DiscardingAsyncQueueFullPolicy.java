package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/DiscardingAsyncQueueFullPolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DiscardingAsyncQueueFullPolicy extends org.apache.logging.log4j.core.async.DefaultAsyncQueueFullPolicy {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final org.apache.logging.log4j.Level thresholdLevel;
    private final java.util.concurrent.atomic.AtomicLong discardCount;

    // ========== МЕТОДЫ ==========

    public DiscardingAsyncQueueFullPolicy(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "thresholdLevel"
        // Вызовы методов: org.apache.logging.log4j.core.async.DefaultAsyncQueueFullPolicy.<init>, java.util.concurrent.atomic.AtomicLong.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.async.DiscardingAsyncQueueFullPolicy.discardCount, org.apache.logging.log4j.core.async.DiscardingAsyncQueueFullPolicy.thresholdLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.async.EventRoute getRoute(long arg0, org.apache.logging.log4j.Level arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "Async queue is full, discardin..."
        // Вызовы методов: org.apache.logging.log4j.Level.isLessSpecificThan, java.util.concurrent.atomic.AtomicLong.getAndIncrement, org.apache.logging.log4j.Logger.warn, org.apache.logging.log4j.core.async.DefaultAsyncQueueFullPolicy.getRoute
        // Доступ к полям: org.apache.logging.log4j.core.async.DiscardingAsyncQueueFullPolicy.thresholdLevel, org.apache.logging.log4j.core.async.DiscardingAsyncQueueFullPolicy.discardCount, org.apache.logging.log4j.core.async.DiscardingAsyncQueueFullPolicy.LOGGER, org.apache.logging.log4j.core.async.EventRoute.DISCARD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long getDiscardCount(org.apache.logging.log4j.core.async.AsyncQueueFullPolicy arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.atomic.AtomicLong.get
        // Доступ к полям: org.apache.logging.log4j.core.async.DiscardingAsyncQueueFullPolicy.discardCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public org.apache.logging.log4j.Level getThresholdLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.async.DiscardingAsyncQueueFullPolicy.thresholdLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

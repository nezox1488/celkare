package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/AwaitCompletionReliabilityStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AwaitCompletionReliabilityStrategy implements org.apache.logging.log4j.core.config.ReliabilityStrategy {

    // ========== ПОЛЯ ==========
    private static final int MAX_RETRIES = 3;
    private final java.util.concurrent.atomic.AtomicInteger counter;
    private final java.util.concurrent.atomic.AtomicBoolean shutdown;
    private final java.util.concurrent.locks.Lock shutdownLock;
    private final java.util.concurrent.locks.Condition noLogEvents;
    private final org.apache.logging.log4j.core.config.LoggerConfig loggerConfig;

    // ========== МЕТОДЫ ==========

    public AwaitCompletionReliabilityStrategy(org.apache.logging.log4j.core.config.LoggerConfig arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "loggerConfig is null"
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicInteger.<init>, java.util.concurrent.atomic.AtomicBoolean.<init>, java.util.concurrent.locks.ReentrantLock.<init>, java.util.concurrent.locks.Lock.newCondition
        // Доступ к полям: org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.counter, org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.shutdown, org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.shutdownLock, org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.noLogEvents, org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.util.Supplier arg0, java.lang.String arg1, java.lang.String arg2, org.apache.logging.log4j.Marker arg3, org.apache.logging.log4j.Level arg4, org.apache.logging.log4j.message.Message arg5, java.lang.Throwable arg6) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.getActiveLoggerConfig, org.apache.logging.log4j.core.config.LoggerConfig.log, org.apache.logging.log4j.core.config.LoggerConfig.getReliabilityStrategy, org.apache.logging.log4j.core.config.ReliabilityStrategy.afterLogEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.util.Supplier arg0, org.apache.logging.log4j.core.LogEvent arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.getActiveLoggerConfig, org.apache.logging.log4j.core.config.LoggerConfig.log, org.apache.logging.log4j.core.config.LoggerConfig.getReliabilityStrategy, org.apache.logging.log4j.core.config.ReliabilityStrategy.afterLogEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.LoggerConfig getActiveLoggerConfig(org.apache.logging.log4j.util.Supplier arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.beforeLogEvent, org.apache.logging.log4j.util.Supplier.get, org.apache.logging.log4j.core.config.LoggerConfig.getReliabilityStrategy, org.apache.logging.log4j.core.config.ReliabilityStrategy.getActiveLoggerConfig
        // Доступ к полям: org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean beforeLogEvent() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.incrementAndGet
        // Доступ к полям: org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.counter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void afterLogEvent() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.decrementAndGet, java.util.concurrent.atomic.AtomicBoolean.get, org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.signalCompletionIfShutdown
        // Доступ к полям: org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.counter, org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void signalCompletionIfShutdown() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Condition.signalAll, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.shutdownLock, org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.noLogEvents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void beforeStopAppenders() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.waitForCompletion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void waitForCompletion() {
        // Байткод инструкций: 64
        // Числовые константы: -2147483648
        // Вызовы методов: java.util.concurrent.locks.Lock.lock, java.util.concurrent.atomic.AtomicBoolean.compareAndSet, java.util.concurrent.atomic.AtomicInteger.compareAndSet, java.util.concurrent.atomic.AtomicInteger.get, java.util.concurrent.locks.Lock.unlock и другие...
        // Доступ к полям: org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.shutdownLock, org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.shutdown, org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.counter, org.apache.logging.log4j.core.config.AwaitCompletionReliabilityStrategy.noLogEvents, java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void beforeStopConfiguration(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

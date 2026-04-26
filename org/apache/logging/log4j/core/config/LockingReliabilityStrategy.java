package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/LockingReliabilityStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LockingReliabilityStrategy implements org.apache.logging.log4j.core.config.ReliabilityStrategy {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.config.LoggerConfig loggerConfig;
    private final java.util.concurrent.locks.ReadWriteLock reconfigureLock;
    private volatile boolean isStopping;

    // ========== МЕТОДЫ ==========

    public LockingReliabilityStrategy(org.apache.logging.log4j.core.config.LoggerConfig arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "loggerConfig was null"
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.locks.ReentrantReadWriteLock.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.config.LockingReliabilityStrategy.reconfigureLock, org.apache.logging.log4j.core.config.LockingReliabilityStrategy.isStopping, org.apache.logging.log4j.core.config.LockingReliabilityStrategy.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.util.Supplier arg0, java.lang.String arg1, java.lang.String arg2, org.apache.logging.log4j.Marker arg3, org.apache.logging.log4j.Level arg4, org.apache.logging.log4j.message.Message arg5, java.lang.Throwable arg6) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.config.LockingReliabilityStrategy.getActiveLoggerConfig, org.apache.logging.log4j.core.config.LoggerConfig.log, org.apache.logging.log4j.core.config.LoggerConfig.getReliabilityStrategy, org.apache.logging.log4j.core.config.ReliabilityStrategy.afterLogEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.util.Supplier arg0, org.apache.logging.log4j.core.LogEvent arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.core.config.LockingReliabilityStrategy.getActiveLoggerConfig, org.apache.logging.log4j.core.config.LoggerConfig.log, org.apache.logging.log4j.core.config.LoggerConfig.getReliabilityStrategy, org.apache.logging.log4j.core.config.ReliabilityStrategy.afterLogEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.LoggerConfig getActiveLoggerConfig(org.apache.logging.log4j.util.Supplier arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.config.LockingReliabilityStrategy.beforeLogEvent, org.apache.logging.log4j.util.Supplier.get, org.apache.logging.log4j.core.config.LoggerConfig.getReliabilityStrategy, org.apache.logging.log4j.core.config.ReliabilityStrategy.getActiveLoggerConfig
        // Доступ к полям: org.apache.logging.log4j.core.config.LockingReliabilityStrategy.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean beforeLogEvent() {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.readLock, java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.logging.log4j.core.config.LockingReliabilityStrategy.reconfigureLock, org.apache.logging.log4j.core.config.LockingReliabilityStrategy.isStopping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void afterLogEvent() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.readLock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.logging.log4j.core.config.LockingReliabilityStrategy.reconfigureLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void beforeStopAppenders() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.writeLock, java.util.concurrent.locks.Lock.lock, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: org.apache.logging.log4j.core.config.LockingReliabilityStrategy.reconfigureLock, org.apache.logging.log4j.core.config.LockingReliabilityStrategy.isStopping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void beforeStopConfiguration(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

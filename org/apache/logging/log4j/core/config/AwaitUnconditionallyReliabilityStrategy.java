package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/AwaitUnconditionallyReliabilityStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AwaitUnconditionallyReliabilityStrategy implements org.apache.logging.log4j.core.config.ReliabilityStrategy {

    // ========== ПОЛЯ ==========
    private static final long DEFAULT_SLEEP_MILLIS = 5000;
    private static final long SLEEP_MILLIS;
    private final org.apache.logging.log4j.core.config.LoggerConfig loggerConfig;

    // ========== МЕТОДЫ ==========

    public AwaitUnconditionallyReliabilityStrategy(org.apache.logging.log4j.core.config.LoggerConfig arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "loggerConfig is null"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.config.AwaitUnconditionallyReliabilityStrategy.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long sleepMillis() {
        // Байткод инструкций: 5
        // Строковые константы: "log4j.waitMillisBeforeStopOldC..."
        // Числовые константы: 5000
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getLongProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void log(org.apache.logging.log4j.util.Supplier arg0, java.lang.String arg1, java.lang.String arg2, org.apache.logging.log4j.Marker arg3, org.apache.logging.log4j.Level arg4, org.apache.logging.log4j.message.Message arg5, java.lang.Throwable arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.log
        // Доступ к полям: org.apache.logging.log4j.core.config.AwaitUnconditionallyReliabilityStrategy.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.util.Supplier arg0, org.apache.logging.log4j.core.LogEvent arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.log
        // Доступ к полям: org.apache.logging.log4j.core.config.AwaitUnconditionallyReliabilityStrategy.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.LoggerConfig getActiveLoggerConfig(org.apache.logging.log4j.util.Supplier arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AwaitUnconditionallyReliabilityStrategy.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void afterLogEvent() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void beforeStopAppenders() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void beforeStopConfiguration(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Sleep before stop configuratio..."
        // Вызовы методов: org.apache.logging.log4j.core.config.Configuration.getRootLogger, java.lang.Thread.sleep, org.apache.logging.log4j.status.StatusLogger.getLogger, org.apache.logging.log4j.status.StatusLogger.warn
        // Доступ к полям: org.apache.logging.log4j.core.config.AwaitUnconditionallyReliabilityStrategy.loggerConfig, org.apache.logging.log4j.core.config.AwaitUnconditionallyReliabilityStrategy.SLEEP_MILLIS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

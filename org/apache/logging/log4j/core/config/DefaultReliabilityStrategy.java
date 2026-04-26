package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/DefaultReliabilityStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DefaultReliabilityStrategy implements org.apache.logging.log4j.core.config.ReliabilityStrategy {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.config.LoggerConfig loggerConfig;

    // ========== МЕТОДЫ ==========

    public DefaultReliabilityStrategy(org.apache.logging.log4j.core.config.LoggerConfig arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "loggerConfig is null"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.config.DefaultReliabilityStrategy.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.util.Supplier arg0, java.lang.String arg1, java.lang.String arg2, org.apache.logging.log4j.Marker arg3, org.apache.logging.log4j.Level arg4, org.apache.logging.log4j.message.Message arg5, java.lang.Throwable arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.log
        // Доступ к полям: org.apache.logging.log4j.core.config.DefaultReliabilityStrategy.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void log(org.apache.logging.log4j.util.Supplier arg0, org.apache.logging.log4j.core.LogEvent arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.config.LoggerConfig.log
        // Доступ к полям: org.apache.logging.log4j.core.config.DefaultReliabilityStrategy.loggerConfig
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.LoggerConfig getActiveLoggerConfig(org.apache.logging.log4j.util.Supplier arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.DefaultReliabilityStrategy.loggerConfig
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
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

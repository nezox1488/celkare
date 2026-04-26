package org.apache.logging.log4j.simple;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/simple/SimpleLoggerContext.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SimpleLoggerContext implements org.apache.logging.log4j.spi.LoggerContext {

    // ========== ПОЛЯ ==========
    private static final java.lang.String SYSTEM_OUT = "system.out";
    private static final java.lang.String SYSTEM_ERR = "system.err";
    protected static final java.lang.String DEFAULT_DATE_TIME_FORMAT = "yyyy/MM/dd HH:mm:ss:SSS zzz";
    protected static final java.lang.String SYSTEM_PREFIX = "org.apache.logging.log4j.simplelog.";
    private final org.apache.logging.log4j.util.PropertiesUtil props;
    private final boolean showLogName;
    private final boolean showShortName;
    private final boolean showDateTime;
    private final boolean showContextMap;
    private final java.lang.String dateTimeFormat;
    private final org.apache.logging.log4j.Level defaultLevel;
    private final java.io.PrintStream stream;
    private final org.apache.logging.log4j.spi.LoggerRegistry loggerRegistry;

    // ========== МЕТОДЫ ==========

    public SimpleLoggerContext() {
        // Байткод инструкций: 108
        // Строковые константы: "log4j2.simplelog.properties", "org.apache.logging.log4j.simpl...", "org.apache.logging.log4j.simpl..." и еще 9
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.spi.LoggerRegistry.<init>, org.apache.logging.log4j.util.PropertiesUtil.<init>, org.apache.logging.log4j.util.PropertiesUtil.getBooleanProperty, org.apache.logging.log4j.util.PropertiesUtil.getStringProperty и другие...
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLoggerContext.loggerRegistry, org.apache.logging.log4j.simple.SimpleLoggerContext.props, org.apache.logging.log4j.simple.SimpleLoggerContext.showContextMap, org.apache.logging.log4j.simple.SimpleLoggerContext.showLogName, org.apache.logging.log4j.simple.SimpleLoggerContext.showShortName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.spi.ExtendedLogger getLogger(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.simple.SimpleLoggerContext.getLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.spi.ExtendedLogger getLogger(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: org.apache.logging.log4j.spi.LoggerRegistry.getLogger, org.apache.logging.log4j.spi.AbstractLogger.checkMessageFactory, org.apache.logging.log4j.simple.SimpleLogger.<init>, org.apache.logging.log4j.spi.LoggerRegistry.putIfAbsent
        // Доступ к полям: org.apache.logging.log4j.simple.SimpleLoggerContext.loggerRegistry, org.apache.logging.log4j.simple.SimpleLoggerContext.defaultLevel, org.apache.logging.log4j.simple.SimpleLoggerContext.showLogName, org.apache.logging.log4j.simple.SimpleLoggerContext.showShortName, org.apache.logging.log4j.simple.SimpleLoggerContext.showDateTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasLogger(java.lang.String arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasLogger(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasLogger(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getExternalContext() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

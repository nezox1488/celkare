package org.apache.commons.logging.impl;

// Декомпилировано с демаппингом из: org/apache/commons/logging/impl/Log4JLogger.class
// Версия Java: 196653
// Обфусцированные имена заменены на читаемые

public class Log4JLogger implements org.apache.commons.logging.Log, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 5160705895411730424;
    private static final java.lang.String FQCN;
    private volatile transient org.apache.log4j.Logger logger;
    private final java.lang.String name;
    private static final org.apache.log4j.Priority traceLevel;
    static java.lang.Class class$org$apache$commons$logging$impl$Log4JLogger;
    static java.lang.Class class$org$apache$log4j$Level;
    static java.lang.Class class$org$apache$log4j$Priority;

    // ========== МЕТОДЫ ==========

    public Log4JLogger() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.logger, org.apache.commons.logging.impl.Log4JLogger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4JLogger(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.logging.impl.Log4JLogger.getLogger
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.logger, org.apache.commons.logging.impl.Log4JLogger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Log4JLogger(org.apache.log4j.Logger arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Warning - null logger in const..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, org.apache.log4j.Category.getName
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.logger, org.apache.commons.logging.impl.Log4JLogger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.log
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.FQCN, org.apache.commons.logging.impl.Log4JLogger.traceLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.log
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.FQCN, org.apache.commons.logging.impl.Log4JLogger.traceLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.log
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.FQCN, org.apache.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.log
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.FQCN, org.apache.log4j.Level.DEBUG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.log
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.FQCN, org.apache.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.log
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.FQCN, org.apache.log4j.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.log
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.FQCN, org.apache.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.log
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.FQCN, org.apache.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.log
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.FQCN, org.apache.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.log
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.FQCN, org.apache.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.log
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.FQCN, org.apache.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.log
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.FQCN, org.apache.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.log4j.Logger getLogger() {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.log4j.Logger.getLogger
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.logger, org.apache.commons.logging.impl.Log4JLogger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isDebugEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.isDebugEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isErrorEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.isEnabledFor
        // Доступ к полям: org.apache.log4j.Level.ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFatalEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.isEnabledFor
        // Доступ к полям: org.apache.log4j.Level.FATAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInfoEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.isInfoEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTraceEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.isEnabledFor
        // Доступ к полям: org.apache.commons.logging.impl.Log4JLogger.traceLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWarnEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Log4JLogger.getLogger, org.apache.log4j.Category.isEnabledFor
        // Доступ к полям: org.apache.log4j.Level.WARN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.lang.Class class$(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Class.forName, java.lang.Throwable.getMessage, java.lang.NoClassDefFoundError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

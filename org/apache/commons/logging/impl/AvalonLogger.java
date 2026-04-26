package org.apache.commons.logging.impl;

// Декомпилировано с демаппингом из: org/apache/commons/logging/impl/AvalonLogger.class
// Версия Java: 196653
// Обфусцированные имена заменены на читаемые

public class AvalonLogger implements org.apache.commons.logging.Log {

    // ========== ПОЛЯ ==========
    private static volatile org.apache.avalon.framework.logger.Logger defaultLogger;
    private final transient org.apache.avalon.framework.logger.Logger logger;

    // ========== МЕТОДЫ ==========

    public AvalonLogger(org.apache.avalon.framework.logger.Logger arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.commons.logging.impl.AvalonLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AvalonLogger(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "default logger has to be speci..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, org.apache.avalon.framework.logger.Logger.getChildLogger
        // Доступ к полям: org.apache.commons.logging.impl.AvalonLogger.defaultLogger, org.apache.commons.logging.impl.AvalonLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.avalon.framework.logger.Logger getLogger() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.logging.impl.AvalonLogger.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void setDefaultLogger(org.apache.avalon.framework.logger.Logger arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.logging.impl.AvalonLogger.defaultLogger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isDebugEnabled, java.lang.String.valueOf, org.apache.avalon.framework.logger.Logger.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isDebugEnabled, java.lang.String.valueOf, org.apache.avalon.framework.logger.Logger.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isErrorEnabled, java.lang.String.valueOf, org.apache.avalon.framework.logger.Logger.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isErrorEnabled, java.lang.String.valueOf, org.apache.avalon.framework.logger.Logger.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isFatalErrorEnabled, java.lang.String.valueOf, org.apache.avalon.framework.logger.Logger.fatalError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isFatalErrorEnabled, java.lang.String.valueOf, org.apache.avalon.framework.logger.Logger.fatalError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isInfoEnabled, java.lang.String.valueOf, org.apache.avalon.framework.logger.Logger.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isInfoEnabled, java.lang.String.valueOf, org.apache.avalon.framework.logger.Logger.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDebugEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isDebugEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isErrorEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isErrorEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFatalEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isFatalErrorEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInfoEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isInfoEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTraceEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isDebugEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWarnEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isWarnEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trace(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isDebugEnabled, java.lang.String.valueOf, org.apache.avalon.framework.logger.Logger.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isDebugEnabled, java.lang.String.valueOf, org.apache.avalon.framework.logger.Logger.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isWarnEnabled, java.lang.String.valueOf, org.apache.avalon.framework.logger.Logger.warn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.AvalonLogger.getLogger, org.apache.avalon.framework.logger.Logger.isWarnEnabled, java.lang.String.valueOf, org.apache.avalon.framework.logger.Logger.warn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

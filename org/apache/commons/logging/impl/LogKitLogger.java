package org.apache.commons.logging.impl;

// Декомпилировано с демаппингом из: org/apache/commons/logging/impl/LogKitLogger.class
// Версия Java: 196653
// Обфусцированные имена заменены на читаемые

public class LogKitLogger implements org.apache.commons.logging.Log, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 3768538055836059519;
    protected volatile transient org.apache.log.Logger logger;
    protected java.lang.String name;

    // ========== МЕТОДЫ ==========

    public LogKitLogger(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.logging.impl.LogKitLogger.getLogger
        // Доступ к полям: org.apache.commons.logging.impl.LogKitLogger.logger, org.apache.commons.logging.impl.LogKitLogger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.log.Logger getLogger() {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.log.Hierarchy.getDefaultHierarchy, org.apache.log.Hierarchy.getLoggerFor
        // Доступ к полям: org.apache.commons.logging.impl.LogKitLogger.logger, org.apache.commons.logging.impl.LogKitLogger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void trace(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, java.lang.String.valueOf, org.apache.log.Logger.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, java.lang.String.valueOf, org.apache.log.Logger.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, java.lang.String.valueOf, org.apache.log.Logger.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, java.lang.String.valueOf, org.apache.log.Logger.info
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, java.lang.String.valueOf, org.apache.log.Logger.warn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, java.lang.String.valueOf, org.apache.log.Logger.warn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, java.lang.String.valueOf, org.apache.log.Logger.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, java.lang.String.valueOf, org.apache.log.Logger.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, java.lang.String.valueOf, org.apache.log.Logger.fatalError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, java.lang.String.valueOf, org.apache.log.Logger.fatalError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDebugEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, org.apache.log.Logger.isDebugEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isErrorEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, org.apache.log.Logger.isErrorEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFatalEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, org.apache.log.Logger.isFatalErrorEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInfoEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, org.apache.log.Logger.isInfoEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTraceEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, org.apache.log.Logger.isDebugEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWarnEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.impl.LogKitLogger.getLogger, org.apache.log.Logger.isWarnEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

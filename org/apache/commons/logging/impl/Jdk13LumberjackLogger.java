package org.apache.commons.logging.impl;

// Декомпилировано с демаппингом из: org/apache/commons/logging/impl/Jdk13LumberjackLogger.class
// Версия Java: 196653
// Обфусцированные имена заменены на читаемые

public class Jdk13LumberjackLogger implements org.apache.commons.logging.Log, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -8649807923527610591;
    protected transient java.util.logging.Logger logger;
    protected java.lang.String name;
    private java.lang.String sourceClassName;
    private java.lang.String sourceMethodName;
    private boolean classAndMethodFound;
    protected static final java.util.logging.Level dummyLevel;

    // ========== МЕТОДЫ ==========

    public Jdk13LumberjackLogger(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "unknown", "unknown"
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.logging.impl.Jdk13LumberjackLogger.getLogger
        // Доступ к полям: org.apache.commons.logging.impl.Jdk13LumberjackLogger.logger, org.apache.commons.logging.impl.Jdk13LumberjackLogger.name, org.apache.commons.logging.impl.Jdk13LumberjackLogger.sourceClassName, org.apache.commons.logging.impl.Jdk13LumberjackLogger.sourceMethodName, org.apache.commons.logging.impl.Jdk13LumberjackLogger.classAndMethodFound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void log(java.util.logging.Level arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: org.apache.commons.logging.impl.Jdk13LumberjackLogger.getLogger, java.util.logging.Logger.isLoggable, java.util.logging.LogRecord.<init>, org.apache.commons.logging.impl.Jdk13LumberjackLogger.getClassAndMethod, java.util.logging.LogRecord.setSourceClassName
        // Доступ к полям: org.apache.commons.logging.impl.Jdk13LumberjackLogger.classAndMethodFound, org.apache.commons.logging.impl.Jdk13LumberjackLogger.sourceClassName, org.apache.commons.logging.impl.Jdk13LumberjackLogger.sourceMethodName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void getClassAndMethod() {
        // Байткод инструкций: 101
        // Строковые константы: "\n", "at "
        // Вызовы методов: java.lang.Throwable.<init>, java.lang.Throwable.fillInStackTrace, java.io.StringWriter.<init>, java.io.PrintWriter.<init>, java.lang.Throwable.printStackTrace и другие...
        // Доступ к полям: org.apache.commons.logging.impl.Jdk13LumberjackLogger.sourceClassName, org.apache.commons.logging.impl.Jdk13LumberjackLogger.sourceMethodName, org.apache.commons.logging.impl.Jdk13LumberjackLogger.classAndMethodFound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk13LumberjackLogger.log
        // Доступ к полям: java.util.logging.Level.FINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk13LumberjackLogger.log
        // Доступ к полям: java.util.logging.Level.FINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk13LumberjackLogger.log
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk13LumberjackLogger.log
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk13LumberjackLogger.log
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk13LumberjackLogger.log
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.logging.Logger getLogger() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.logging.Logger.getLogger
        // Доступ к полям: org.apache.commons.logging.impl.Jdk13LumberjackLogger.logger, org.apache.commons.logging.impl.Jdk13LumberjackLogger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void info(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk13LumberjackLogger.log
        // Доступ к полям: java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk13LumberjackLogger.log
        // Доступ к полям: java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDebugEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Jdk13LumberjackLogger.getLogger, java.util.logging.Logger.isLoggable
        // Доступ к полям: java.util.logging.Level.FINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isErrorEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Jdk13LumberjackLogger.getLogger, java.util.logging.Logger.isLoggable
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFatalEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Jdk13LumberjackLogger.getLogger, java.util.logging.Logger.isLoggable
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInfoEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Jdk13LumberjackLogger.getLogger, java.util.logging.Logger.isLoggable
        // Доступ к полям: java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTraceEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Jdk13LumberjackLogger.getLogger, java.util.logging.Logger.isLoggable
        // Доступ к полям: java.util.logging.Level.FINEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWarnEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Jdk13LumberjackLogger.getLogger, java.util.logging.Logger.isLoggable
        // Доступ к полям: java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trace(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk13LumberjackLogger.log
        // Доступ к полям: java.util.logging.Level.FINEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk13LumberjackLogger.log
        // Доступ к полям: java.util.logging.Level.FINEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk13LumberjackLogger.log
        // Доступ к полям: java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk13LumberjackLogger.log
        // Доступ к полям: java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

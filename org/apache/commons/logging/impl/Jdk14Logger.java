package org.apache.commons.logging.impl;

// Декомпилировано с демаппингом из: org/apache/commons/logging/impl/Jdk14Logger.class
// Версия Java: 196653
// Обфусцированные имена заменены на читаемые

public class Jdk14Logger implements org.apache.commons.logging.Log, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 4784713551416303804;
    protected static final java.util.logging.Level dummyLevel;
    protected transient java.util.logging.Logger logger;
    protected java.lang.String name;

    // ========== МЕТОДЫ ==========

    public Jdk14Logger(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.logging.impl.Jdk14Logger.getLogger
        // Доступ к полям: org.apache.commons.logging.impl.Jdk14Logger.logger, org.apache.commons.logging.impl.Jdk14Logger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void log(java.util.logging.Level arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 52
        // Строковые константы: "unknown"
        // Вызовы методов: org.apache.commons.logging.impl.Jdk14Logger.getLogger, java.util.logging.Logger.isLoggable, java.lang.Throwable.<init>, java.lang.Throwable.getStackTrace, java.lang.StackTraceElement.getMethodName и другие...
        // Доступ к полям: org.apache.commons.logging.impl.Jdk14Logger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk14Logger.log
        // Доступ к полям: java.util.logging.Level.FINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void debug(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk14Logger.log
        // Доступ к полям: java.util.logging.Level.FINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk14Logger.log
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk14Logger.log
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk14Logger.log
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fatal(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk14Logger.log
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.logging.Logger getLogger() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.logging.Logger.getLogger
        // Доступ к полям: org.apache.commons.logging.impl.Jdk14Logger.logger, org.apache.commons.logging.impl.Jdk14Logger.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void info(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk14Logger.log
        // Доступ к полям: java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void info(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk14Logger.log
        // Доступ к полям: java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isDebugEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Jdk14Logger.getLogger, java.util.logging.Logger.isLoggable
        // Доступ к полям: java.util.logging.Level.FINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isErrorEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Jdk14Logger.getLogger, java.util.logging.Logger.isLoggable
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFatalEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Jdk14Logger.getLogger, java.util.logging.Logger.isLoggable
        // Доступ к полям: java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInfoEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Jdk14Logger.getLogger, java.util.logging.Logger.isLoggable
        // Доступ к полям: java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isTraceEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Jdk14Logger.getLogger, java.util.logging.Logger.isLoggable
        // Доступ к полям: java.util.logging.Level.FINEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isWarnEnabled() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.Jdk14Logger.getLogger, java.util.logging.Logger.isLoggable
        // Доступ к полям: java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void trace(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk14Logger.log
        // Доступ к полям: java.util.logging.Level.FINEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void trace(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk14Logger.log
        // Доступ к полям: java.util.logging.Level.FINEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk14Logger.log
        // Доступ к полям: java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void warn(java.lang.Object arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.valueOf, org.apache.commons.logging.impl.Jdk14Logger.log
        // Доступ к полям: java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

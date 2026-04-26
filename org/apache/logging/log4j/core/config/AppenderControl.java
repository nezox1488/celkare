package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/AppenderControl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class AppenderControl extends org.apache.logging.log4j.core.filter.AbstractFilterable {

    // ========== ПОЛЯ ==========
    private final java.lang.ThreadLocal recursive;
    private final org.apache.logging.log4j.core.Appender appender;
    private final org.apache.logging.log4j.Level level;
    private final int intLevel;
    private final java.lang.String appenderName;

    // ========== МЕТОДЫ ==========

    public AppenderControl(org.apache.logging.log4j.core.Appender arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.core.Filter arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilterable.<init>, java.lang.ThreadLocal.<init>, org.apache.logging.log4j.core.Appender.getName, org.apache.logging.log4j.Level.intLevel, org.apache.logging.log4j.core.config.AppenderControl.start
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.recursive, org.apache.logging.log4j.core.config.AppenderControl.appender, org.apache.logging.log4j.core.config.AppenderControl.appenderName, org.apache.logging.log4j.core.config.AppenderControl.level, org.apache.logging.log4j.Level.ALL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getAppenderName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.appenderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Appender getAppender() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void callAppender(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControl.shouldSkip, org.apache.logging.log4j.core.config.AppenderControl.callAppenderPreventRecursion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean shouldSkip(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControl.isFilteredByAppenderControl, org.apache.logging.log4j.core.config.AppenderControl.isFilteredByLevel, org.apache.logging.log4j.core.config.AppenderControl.isRecursiveCall
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isFilteredByAppenderControl(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControl.getFilter, org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isFilteredByLevel(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getLevel, org.apache.logging.log4j.Level.intLevel
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.level, org.apache.logging.log4j.core.config.AppenderControl.intLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isRecursiveCall() {
        // Байткод инструкций: 13
        // Строковые константы: "Recursive call to appender "
        // Вызовы методов: java.lang.ThreadLocal.get, org.apache.logging.log4j.core.config.AppenderControl.appenderErrorHandlerMessage
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.recursive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String appenderErrorHandlerMessage(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControl.createErrorMsg, org.apache.logging.log4j.core.Appender.getHandler, org.apache.logging.log4j.core.ErrorHandler.error
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void callAppenderPreventRecursion(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.ThreadLocal.set, org.apache.logging.log4j.core.config.AppenderControl.callAppender0
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.recursive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void callAppender0(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControl.ensureAppenderStarted, org.apache.logging.log4j.core.config.AppenderControl.isFilteredByAppender, org.apache.logging.log4j.core.config.AppenderControl.tryCallAppender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureAppenderStarted() {
        // Байткод инструкций: 9
        // Строковые константы: "Attempted to append to non-sta..."
        // Вызовы методов: org.apache.logging.log4j.core.Appender.isStarted, org.apache.logging.log4j.core.config.AppenderControl.handleError
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleError(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.config.AppenderControl.appenderErrorHandlerMessage, org.apache.logging.log4j.core.Appender.ignoreExceptions, org.apache.logging.log4j.core.appender.AppenderLoggingException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String createErrorMsg(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.Appender.getName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isFilteredByAppender(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.core.filter.Filterable.isFiltered
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void tryCallAppender(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.core.Appender.append, org.apache.logging.log4j.core.config.AppenderControl.handleAppenderError, org.apache.logging.log4j.core.appender.AppenderLoggingException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleAppenderError(java.lang.RuntimeException arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "An exception occurred processi..."
        // Вызовы методов: org.apache.logging.log4j.core.Appender.getHandler, org.apache.logging.log4j.core.config.AppenderControl.createErrorMsg, org.apache.logging.log4j.core.ErrorHandler.error, org.apache.logging.log4j.core.Appender.ignoreExceptions
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.appender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.appenderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.appenderName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 40
        // Строковые константы: "[appender=", ", appenderName=", ", level=" и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, org.apache.logging.log4j.core.config.AppenderControl.getFilter, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.config.AppenderControl.appender, org.apache.logging.log4j.core.config.AppenderControl.appenderName, org.apache.logging.log4j.core.config.AppenderControl.level, org.apache.logging.log4j.core.config.AppenderControl.intLevel, org.apache.logging.log4j.core.config.AppenderControl.recursive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/AbstractAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractAppender extends org.apache.logging.log4j.core.filter.AbstractFilterable implements org.apache.logging.log4j.core.Appender {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private final boolean ignoreExceptions;
    private final org.apache.logging.log4j.core.Layout layout;
    private org.apache.logging.log4j.core.ErrorHandler handler;

    // ========== МЕТОДЫ ==========

    protected AbstractAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, org.apache.logging.log4j.core.Layout arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractAppender(java.lang.String arg0, org.apache.logging.log4j.core.Filter arg1, org.apache.logging.log4j.core.Layout arg2, boolean arg3) {
        // Байткод инструкций: 22
        // Строковые константы: "name"
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilterable.<init>, org.apache.logging.log4j.core.appender.DefaultErrorHandler.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender.handler, org.apache.logging.log4j.core.appender.AbstractAppender.name, org.apache.logging.log4j.core.appender.AbstractAppender.layout, org.apache.logging.log4j.core.appender.AbstractAppender.ignoreExceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int parseInt(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "Could not parse "{}" as an int..."
        // Вызовы методов: org.apache.logging.log4j.core.util.Integers.parseInt, java.lang.Integer.valueOf, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void error(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.ErrorHandler.error
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, org.apache.logging.log4j.core.LogEvent arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.ErrorHandler.error
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void error(java.lang.String arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.ErrorHandler.error
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.ErrorHandler getHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Layout getLayout() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender.layout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean ignoreExceptions() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender.ignoreExceptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setHandler(org.apache.logging.log4j.core.ErrorHandler arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "The handler cannot be set to n...", "The handler cannot be changed ..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.appender.AbstractAppender.isStarted
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender.LOGGER, org.apache.logging.log4j.core.appender.AbstractAppender.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractAppender.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

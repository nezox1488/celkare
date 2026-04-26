package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/AbstractAction.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractAction implements org.apache.logging.log4j.core.appender.rolling.action.Action {

    // ========== ПОЛЯ ==========
    protected static final org.apache.logging.log4j.Logger LOGGER;
    private boolean complete;
    private boolean interrupted;

    // ========== МЕТОДЫ ==========

    protected AbstractAction() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.complete, org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.interrupted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract boolean execute() throws java.io.IOException;

    public synchronized void run() {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.execute, org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.reportException
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.interrupted, org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.complete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void close() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.interrupted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isComplete() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.complete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInterrupted() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.interrupted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void reportException(java.lang.Exception arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

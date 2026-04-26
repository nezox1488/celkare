package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/CompositeAction.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CompositeAction extends org.apache.logging.log4j.core.appender.rolling.action.AbstractAction {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.appender.rolling.action.Action[] actions;
    private final boolean stopOnError;

    // ========== МЕТОДЫ ==========

    public CompositeAction(java.util.List arg0, boolean arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.<init>, java.util.List.size, java.util.List.toArray
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CompositeAction.actions, org.apache.logging.log4j.core.appender.rolling.action.CompositeAction.stopOnError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 14
        // Строковые константы: "Exception during file rollover..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.CompositeAction.execute, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CompositeAction.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean execute() throws java.io.IOException {
        // Байткод инструкций: 78
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.Action.execute и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CompositeAction.stopOnError, org.apache.logging.log4j.core.appender.rolling.action.CompositeAction.actions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CompositeAction.actions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.rolling.action.Action[] getActions() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CompositeAction.actions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isStopOnError() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.CompositeAction.stopOnError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

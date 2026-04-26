package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/RollingFileManager$AsyncAction.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class RollingFileManager$AsyncAction extends org.apache.logging.log4j.core.appender.rolling.action.AbstractAction {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.appender.rolling.action.Action action;
    private final org.apache.logging.log4j.core.appender.rolling.RollingFileManager manager;

    // ========== МЕТОДЫ ==========

    public RollingFileManager$AsyncAction(org.apache.logging.log4j.core.appender.rolling.action.Action arg0, org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager$AsyncAction.action, org.apache.logging.log4j.core.appender.rolling.RollingFileManager$AsyncAction.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean execute() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.Action.execute, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.access$100, java.util.concurrent.Semaphore.release
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager$AsyncAction.action, org.apache.logging.log4j.core.appender.rolling.RollingFileManager$AsyncAction.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.Action.close
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager$AsyncAction.action
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isComplete() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.Action.isComplete
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager$AsyncAction.action
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 52
        // Строковые константы: "[action=", ", manager=", ", isComplete()=" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.rolling.RollingFileManager$AsyncAction.isComplete, org.apache.logging.log4j.core.appender.rolling.RollingFileManager$AsyncAction.isInterrupted и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager$AsyncAction.action, org.apache.logging.log4j.core.appender.rolling.RollingFileManager$AsyncAction.manager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

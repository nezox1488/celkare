package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/IfAny.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class IfAny implements org.apache.logging.log4j.core.appender.rolling.action.PathCondition {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] components;

    // ========== МЕТОДЫ ==========

    private IfAny(org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "filters"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAny.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] getDeleteFilters() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAny.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean accept(java.nio.file.Path arg0, java.nio.file.Path arg1, java.nio.file.attribute.BasicFileAttributes arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.PathCondition.accept
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAny.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void beforeFileTreeWalk() {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.PathCondition.beforeFileTreeWalk
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAny.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.rolling.action.IfAny createOrCondition(org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.IfAny.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 11
        // Строковые константы: "IfAny"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAny.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/IfAll.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class IfAll implements org.apache.logging.log4j.core.appender.rolling.action.PathCondition {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] components;

    // ========== МЕТОДЫ ==========

    private IfAll(org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "filters"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAll.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] getDeleteFilters() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAll.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean accept(java.nio.file.Path arg0, java.nio.file.Path arg1, java.nio.file.attribute.BasicFileAttributes arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.IfAll.accept
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAll.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean accept(org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg0, java.nio.file.Path arg1, java.nio.file.Path arg2, java.nio.file.attribute.BasicFileAttributes arg3) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.PathCondition.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void beforeFileTreeWalk() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.IfAll.beforeFileTreeWalk
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAll.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void beforeFileTreeWalk(org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.PathCondition.beforeFileTreeWalk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.rolling.action.IfAll createAndCondition(org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.IfAll.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 11
        // Строковые константы: "IfAll"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAll.components
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

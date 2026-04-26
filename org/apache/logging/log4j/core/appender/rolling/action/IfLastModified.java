package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/IfLastModified.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class IfLastModified implements org.apache.logging.log4j.core.appender.rolling.action.PathCondition {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static final org.apache.logging.log4j.core.util.Clock CLOCK;
    private final org.apache.logging.log4j.core.appender.rolling.action.Duration age;
    private final org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] nestedConditions;

    // ========== МЕТОДЫ ==========

    private IfLastModified(org.apache.logging.log4j.core.appender.rolling.action.Duration arg0, org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "age"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, java.util.Arrays.copyOf
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfLastModified.age, org.apache.logging.log4j.core.appender.rolling.action.IfLastModified.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.appender.rolling.action.Duration getAge() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfLastModified.age
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getNestedConditions() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Arrays.asList, java.util.Collections.unmodifiableList
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfLastModified.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean accept(java.nio.file.Path arg0, java.nio.file.Path arg1, java.nio.file.attribute.BasicFileAttributes arg2) {
        // Байткод инструкций: 61
        // Строковые константы: ">=", "<", "ACCEPTED" и еще 2
        // Вызовы методов: java.nio.file.attribute.BasicFileAttributes.lastModifiedTime, java.nio.file.attribute.FileTime.toMillis, org.apache.logging.log4j.core.util.Clock.currentTimeMillis, org.apache.logging.log4j.core.appender.rolling.action.Duration.toMillis, java.lang.Long.valueOf и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfLastModified.CLOCK, org.apache.logging.log4j.core.appender.rolling.action.IfLastModified.age, org.apache.logging.log4j.core.appender.rolling.action.IfLastModified.LOGGER, org.apache.logging.log4j.core.appender.rolling.action.IfLastModified.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void beforeFileTreeWalk() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.IfAll.beforeFileTreeWalk
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfLastModified.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.rolling.action.IfLastModified createAgeCondition(org.apache.logging.log4j.core.appender.rolling.action.Duration arg0, org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.IfLastModified.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 33
        // Строковые константы: "", " AND ", "IfLastModified(age=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfLastModified.nestedConditions, org.apache.logging.log4j.core.appender.rolling.action.IfLastModified.age
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

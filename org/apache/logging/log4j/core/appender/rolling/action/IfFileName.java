package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/IfFileName.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class IfFileName implements org.apache.logging.log4j.core.appender.rolling.action.PathCondition {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final java.nio.file.PathMatcher pathMatcher;
    private final java.lang.String syntaxAndPattern;
    private final org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] nestedConditions;

    // ========== МЕТОДЫ ==========

    private IfFileName(java.lang.String arg0, java.lang.String arg1, org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg2) {
        // Байткод инструкций: 38
        // Строковые константы: "Specify either a path glob or ..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, org.apache.logging.log4j.core.appender.rolling.action.IfFileName.createSyntaxAndPatternString, java.nio.file.FileSystems.getDefault, java.nio.file.FileSystem.getPathMatcher
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfFileName.syntaxAndPattern, org.apache.logging.log4j.core.appender.rolling.action.IfFileName.pathMatcher, org.apache.logging.log4j.core.appender.rolling.action.IfFileName.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String createSyntaxAndPatternString(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "glob:", "glob:", "regex:" и еще 1
        // Вызовы методов: java.lang.String.startsWith, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getSyntaxAndPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfFileName.syntaxAndPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getNestedConditions() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Arrays.asList, java.util.Collections.unmodifiableList
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfFileName.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean accept(java.nio.file.Path arg0, java.nio.file.Path arg1, java.nio.file.attribute.BasicFileAttributes arg2) {
        // Байткод инструкций: 41
        // Строковые константы: "matches", "does not match", "ACCEPTED" и еще 2
        // Вызовы методов: java.nio.file.PathMatcher.matches, org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.appender.rolling.action.IfAll.accept
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfFileName.pathMatcher, org.apache.logging.log4j.core.appender.rolling.action.IfFileName.LOGGER, org.apache.logging.log4j.core.appender.rolling.action.IfFileName.syntaxAndPattern, org.apache.logging.log4j.core.appender.rolling.action.IfFileName.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void beforeFileTreeWalk() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.IfAll.beforeFileTreeWalk
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfFileName.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.rolling.action.IfFileName createNameCondition(java.lang.String arg0, java.lang.String arg1, org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.IfFileName.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 33
        // Строковые константы: "", " AND ", "IfFileName(" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfFileName.nestedConditions, org.apache.logging.log4j.core.appender.rolling.action.IfFileName.syntaxAndPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

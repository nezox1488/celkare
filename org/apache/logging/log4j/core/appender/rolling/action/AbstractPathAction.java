package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/AbstractPathAction.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractPathAction extends org.apache.logging.log4j.core.appender.rolling.action.AbstractAction {

    // ========== ПОЛЯ ==========
    private final java.lang.String basePathString;
    private final java.util.Set options;
    private final int maxDepth;
    private final java.util.List pathConditions;
    private final org.apache.logging.log4j.core.lookup.StrSubstitutor subst;

    // ========== МЕТОДЫ ==========

    protected AbstractPathAction(java.lang.String arg0, boolean arg1, int arg2, org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg3, org.apache.logging.log4j.core.lookup.StrSubstitutor arg4) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.AbstractAction.<init>, java.util.EnumSet.of, java.util.Collections.emptySet, java.util.Arrays.copyOf, java.util.Arrays.asList
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.basePathString, java.nio.file.FileVisitOption.FOLLOW_LINKS, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.options, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.maxDepth, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.pathConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean execute() throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.getBasePath, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.createFileVisitor, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.execute
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.pathConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean execute(java.nio.file.FileVisitor arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "Starting {}", "{} complete in {} seconds"
        // Вызовы методов: java.lang.System.nanoTime, org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.getBasePath, java.nio.file.Files.walkFileTree, java.lang.Object.getClass
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.LOGGER, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.options, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.maxDepth, java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected abstract java.nio.file.FileVisitor createFileVisitor(java.nio.file.Path arg0, java.util.List arg1);

    public java.nio.file.Path getBasePath() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.getBasePathString, org.apache.logging.log4j.core.lookup.StrSubstitutor.replace, java.nio.file.Paths.get
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.subst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getBasePathString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.basePathString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.lookup.StrSubstitutor getStrSubstitutor() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.subst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getOptions() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableSet
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFollowSymbolicLinks() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Set.contains
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.options, java.nio.file.FileVisitOption.FOLLOW_LINKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getMaxDepth() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.maxDepth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List getPathConditions() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Collections.unmodifiableList
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.pathConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 31
        // Строковые константы: "[basePath=", ", options=", ", maxDepth=" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.getBasePath
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.options, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.maxDepth, org.apache.logging.log4j.core.appender.rolling.action.AbstractPathAction.pathConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

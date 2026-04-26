package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/IfAccumulatedFileCount.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class IfAccumulatedFileCount implements org.apache.logging.log4j.core.appender.rolling.action.PathCondition {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final int threshold;
    private int count;
    private final org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] nestedConditions;

    // ========== МЕТОДЫ ==========

    private IfAccumulatedFileCount(int arg0, org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "Count must be a positive integ..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.threshold, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getThresholdCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List getNestedConditions() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Arrays.asList, java.util.Collections.unmodifiableList
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean accept(java.nio.file.Path arg0, java.nio.file.Path arg1, java.nio.file.attribute.BasicFileAttributes arg2) {
        // Байткод инструкций: 56
        // Строковые константы: ">", "<=", "ACCEPTED" и еще 2
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.appender.rolling.action.IfAll.accept и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.count, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.threshold, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.LOGGER, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void beforeFileTreeWalk() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.IfAll.beforeFileTreeWalk
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.count, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount createFileCountCondition(int arg0, org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "IfAccumulatedFileCount invalid..."
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 33
        // Строковые константы: "", " AND ", "IfAccumulatedFileCount(exceeds..." и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.nestedConditions, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileCount.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

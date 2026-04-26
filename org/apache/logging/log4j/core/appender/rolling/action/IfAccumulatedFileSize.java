package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/IfAccumulatedFileSize.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class IfAccumulatedFileSize implements org.apache.logging.log4j.core.appender.rolling.action.PathCondition {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final long thresholdBytes;
    private long accumulatedSize;
    private final org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] nestedConditions;

    // ========== МЕТОДЫ ==========

    private IfAccumulatedFileSize(long arg0, org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Count must be a positive integ..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.thresholdBytes, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getThresholdBytes() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.thresholdBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.util.List getNestedConditions() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Arrays.asList, java.util.Collections.unmodifiableList
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean accept(java.nio.file.Path arg0, java.nio.file.Path arg1, java.nio.file.attribute.BasicFileAttributes arg2) {
        // Байткод инструкций: 59
        // Строковые константы: ">", "<=", "ACCEPTED" и еще 2
        // Вызовы методов: java.nio.file.attribute.BasicFileAttributes.size, java.lang.Long.valueOf, org.apache.logging.log4j.Logger.trace, org.apache.logging.log4j.core.appender.rolling.action.IfAll.accept и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.accumulatedSize, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.thresholdBytes, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.LOGGER, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void beforeFileTreeWalk() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.IfAll.beforeFileTreeWalk
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.accumulatedSize, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.nestedConditions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize createFileSizeCondition(java.lang.String arg0, org.apache.logging.log4j.core.appender.rolling.action.PathCondition[] arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "IfAccumulatedFileSize missing ..."
        // Числовые константы: 9223372036854775807, 9223372036854775807
        // Вызовы методов: org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.appender.rolling.FileSize.parse, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 33
        // Строковые константы: "", " AND ", "IfAccumulatedFileSize(exceeds=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.nestedConditions, org.apache.logging.log4j.core.appender.rolling.action.IfAccumulatedFileSize.thresholdBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

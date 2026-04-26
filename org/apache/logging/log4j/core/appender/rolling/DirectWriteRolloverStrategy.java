package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/DirectWriteRolloverStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DirectWriteRolloverStrategy extends org.apache.logging.log4j.core.appender.rolling.AbstractRolloverStrategy implements org.apache.logging.log4j.core.appender.rolling.DirectFileRolloverStrategy {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_MAX_FILES = 7;
    private final int maxFiles;
    private final int compressionLevel;
    private final java.util.List customActions;
    private final boolean stopCustomActionsOnError;
    private volatile java.lang.String currentFileName;
    private int nextIndex;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy createStrategy(java.lang.String arg0, java.lang.String arg1, org.apache.logging.log4j.core.appender.rolling.action.Action[] arg2, boolean arg3, org.apache.logging.log4j.core.config.Configuration arg4) {
        // Байткод инструкций: 36
        // Строковые константы: "Maximum files too small. Limit..."
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: java.lang.Integer.parseInt, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.util.Integers.parseInt, org.apache.logging.log4j.core.config.Configuration.getStrSubstitutor, org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected DirectWriteRolloverStrategy(int arg0, int arg1, org.apache.logging.log4j.core.lookup.StrSubstitutor arg2, org.apache.logging.log4j.core.appender.rolling.action.Action[] arg3, boolean arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.AbstractRolloverStrategy.<init>, java.util.Collections.emptyList, java.util.Arrays.asList
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.nextIndex, org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.maxFiles, org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.compressionLevel, org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.stopCustomActionsOnError, org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.customActions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCompressionLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.compressionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List getCustomActions() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.customActions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxFiles() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.maxFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isStopCustomActionsOnError() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.stopCustomActionsOnError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int purge(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0) {
        // Байткод инструкций: 57
        // Строковые константы: "Found {} eligible files, max i...", "Unable to delete {}"
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.getEligibleFiles, java.util.SortedMap.size, java.lang.Integer.valueOf, org.apache.logging.log4j.Logger.debug, java.util.SortedMap.firstKey и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.LOGGER, org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.maxFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getCurrentFileName(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.getEligibleFiles, java.util.SortedMap.size, java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getPatternProcessor, java.lang.Integer.valueOf и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.currentFileName, org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.nextIndex, org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.strSubstitutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.rolling.RolloverDescription rollover(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0) throws java.lang.SecurityException {
        // Байткод инструкций: 90
        // Строковые константы: "Rolling ", "DirectWriteRolloverStrategy.pu..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.debug, java.lang.System.nanoTime и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.LOGGER, org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.currentFileName, org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.maxFiles, java.util.concurrent.TimeUnit.NANOSECONDS, org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.nextIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "DirectWriteRolloverStrategy(ma..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DirectWriteRolloverStrategy.maxFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

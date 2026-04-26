package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/DefaultRolloverStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DefaultRolloverStrategy extends org.apache.logging.log4j.core.appender.rolling.AbstractRolloverStrategy {

    // ========== ПОЛЯ ==========
    private static final int MIN_WINDOW_SIZE = 1;
    private static final int DEFAULT_WINDOW_SIZE = 7;
    private final int maxIndex;
    private final int minIndex;
    private final boolean useMax;
    private final int compressionLevel;
    private final java.util.List customActions;
    private final boolean stopCustomActionsOnError;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy createStrategy(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, org.apache.logging.log4j.core.appender.rolling.action.Action[] arg4, boolean arg5, org.apache.logging.log4j.core.config.Configuration arg6) {
        // Байткод инструкций: 86
        // Строковые константы: "nomax", "max", "Minimum window size too small...." и еще 1
        // Числовые константы: -2147483648, 2147483647
        // Вызовы методов: java.lang.String.equalsIgnoreCase, java.lang.Integer.parseInt, org.apache.logging.log4j.Logger.error, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected DefaultRolloverStrategy(int arg0, int arg1, boolean arg2, int arg3, org.apache.logging.log4j.core.lookup.StrSubstitutor arg4, org.apache.logging.log4j.core.appender.rolling.action.Action[] arg5, boolean arg6) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.AbstractRolloverStrategy.<init>, java.util.Collections.emptyList, java.util.Arrays.asList
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.minIndex, org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.maxIndex, org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.useMax, org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.compressionLevel, org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.stopCustomActionsOnError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getCompressionLevel() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.compressionLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.List getCustomActions() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.customActions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.maxIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.minIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isStopCustomActionsOnError() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.stopCustomActionsOnError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isUseMax() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.useMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int purge(int arg0, int arg1, org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.purgeAscending, org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.purgeDescending
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.useMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int purgeAscending(int arg0, int arg1, org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg2) {
        // Байткод инструкций: 182
        // Строковые константы: "Eligible files: {}", "Deleting {}", "Unable to delete {}, {}" и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.getEligibleFiles, java.util.SortedMap.size, org.apache.logging.log4j.Logger.debug, java.util.SortedMap.firstKey, java.util.SortedMap.get и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.LOGGER, org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.strSubstitutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int purgeDescending(int arg0, int arg1, org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg2) {
        // Байткод инструкций: 143
        // Строковые константы: "Unable to delete {}, {}", "DefaultRolloverStrategy.purgeD...", "Exception during purge in Roll..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.getEligibleFiles, java.util.SortedMap.size, java.util.SortedMap.firstKey, java.util.SortedMap.get, java.nio.file.Files.delete и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.LOGGER, org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.strSubstitutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.core.appender.rolling.RolloverDescription rollover(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0) throws java.lang.SecurityException {
        // Байткод инструкций: 154
        // Строковые константы: "DefaultRolloverStrategy.purge(...", "Attempt to rename file {} to i..."
        // Числовые константы: -2147483648
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.getEligibleFiles, java.util.SortedMap.size, java.util.SortedMap.lastKey, java.lang.Integer.intValue, java.lang.System.nanoTime и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.minIndex, org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.maxIndex, org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.LOGGER, java.util.concurrent.TimeUnit.NANOSECONDS, org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.strSubstitutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "DefaultRolloverStrategy(min=", ", max=", ", useMax=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.minIndex, org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.maxIndex, org.apache.logging.log4j.core.appender.rolling.DefaultRolloverStrategy.useMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/RegexFilter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RegexFilter extends org.apache.logging.log4j.core.filter.AbstractFilter {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_PATTERN_FLAGS = 0;
    private final java.util.regex.Pattern pattern;
    private final boolean useRawMessage;

    // ========== МЕТОДЫ ==========

    private RegexFilter(boolean arg0, java.util.regex.Pattern arg1, org.apache.logging.log4j.core.Filter$Result arg2, org.apache.logging.log4j.core.Filter$Result arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.<init>
        // Доступ к полям: org.apache.logging.log4j.core.filter.RegexFilter.pattern, org.apache.logging.log4j.core.filter.RegexFilter.useRawMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.filter.RegexFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.Object arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.toString, org.apache.logging.log4j.core.filter.RegexFilter.filter
        // Доступ к полям: org.apache.logging.log4j.core.filter.RegexFilter.onMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.message.Message.getFormat, org.apache.logging.log4j.message.Message.getFormattedMessage, org.apache.logging.log4j.core.filter.RegexFilter.filter
        // Доступ к полям: org.apache.logging.log4j.core.filter.RegexFilter.onMismatch, org.apache.logging.log4j.core.filter.RegexFilter.useRawMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getMessage, org.apache.logging.log4j.message.Message.getFormat, org.apache.logging.log4j.message.Message.getFormattedMessage, org.apache.logging.log4j.core.filter.RegexFilter.filter
        // Доступ к полям: org.apache.logging.log4j.core.filter.RegexFilter.useRawMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.Filter$Result filter(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches
        // Доступ к полям: org.apache.logging.log4j.core.filter.RegexFilter.onMismatch, org.apache.logging.log4j.core.filter.RegexFilter.pattern, org.apache.logging.log4j.core.filter.RegexFilter.onMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 22
        // Строковые константы: "useRaw=", ", pattern="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.regex.Pattern.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.filter.RegexFilter.useRawMessage, org.apache.logging.log4j.core.filter.RegexFilter.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.filter.RegexFilter createFilter(java.lang.String arg0, java.lang.String[] arg1, java.lang.Boolean arg2, org.apache.logging.log4j.core.Filter$Result arg3, org.apache.logging.log4j.core.Filter$Result arg4) throws java.lang.IllegalArgumentException, java.lang.IllegalAccessException {
        // Байткод инструкций: 20
        // Строковые константы: "A regular expression must be p..."
        // Вызовы методов: org.apache.logging.log4j.Logger.error, java.lang.Boolean.booleanValue, org.apache.logging.log4j.core.filter.RegexFilter.toPatternFlags, java.util.regex.Pattern.compile, org.apache.logging.log4j.core.filter.RegexFilter.<init>
        // Доступ к полям: org.apache.logging.log4j.core.filter.RegexFilter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int toPatternFlags(java.lang.String[] arg0) throws java.lang.IllegalArgumentException, java.lang.IllegalAccessException {
        // Байткод инструкций: 79
        // Вызовы методов: java.lang.Class.getDeclaredFields, org.apache.logging.log4j.core.filter.RegexFilter$1.<init>, java.util.Arrays.sort, java.lang.reflect.Field.getName, java.util.Arrays.binarySearch и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

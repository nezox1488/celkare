package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/Duration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Duration implements java.io.Serializable, java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -3756810052716342061;
    public static final org.apache.logging.log4j.core.appender.rolling.action.Duration ZERO;
    private static final int HOURS_PER_DAY = 24;
    private static final int MINUTES_PER_HOUR = 60;
    private static final int SECONDS_PER_MINUTE = 60;
    private static final int SECONDS_PER_HOUR = 3600;
    private static final int SECONDS_PER_DAY = 86400;
    private static final java.util.regex.Pattern PATTERN;
    private final long seconds;

    // ========== МЕТОДЫ ==========

    private Duration(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.Duration.seconds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.rolling.action.Duration parse(java.lang.CharSequence arg0) {
        // Байткод инструкций: 102
        // Строковые константы: "text", "T", "days" и еще 5
        // Числовые константы: 86400
        // Вызовы методов: java.util.Objects.requireNonNull, java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, java.util.regex.Matcher.group, java.lang.String.equals и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.Duration.PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long parseNumber(java.lang.CharSequence arg0, java.lang.String arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 35
        // Строковые константы: "Text cannot be parsed to a Dur...", " (in ", ")"
        // Вызовы методов: java.lang.Long.parseLong, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static org.apache.logging.log4j.core.appender.rolling.action.Duration create(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.Duration.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.appender.rolling.action.Duration create(long arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.Duration.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.Duration.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long toMillis() {
        // Байткод инструкций: 5
        // Числовые константы: 1000
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.Duration.seconds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.Duration.seconds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.Duration.seconds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 105
        // Строковые константы: "PT0S", "P"
        // Числовые константы: 86400, 86400, 3600, 3600, 60 и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.length, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.action.Duration.ZERO, org.apache.logging.log4j.core.appender.rolling.action.Duration.seconds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(org.apache.logging.log4j.core.appender.rolling.action.Duration arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.Duration.toMillis, java.lang.Long.signum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.action.Duration.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

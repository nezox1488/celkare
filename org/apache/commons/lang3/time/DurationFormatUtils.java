package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/DurationFormatUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DurationFormatUtils {

    // ========== ПОЛЯ ==========
    public static final java.lang.String ISO_EXTENDED_FORMAT_PATTERN = "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.SSS'S'";
    static final java.lang.Object y;
    static final java.lang.Object field47;
    static final java.lang.Object field34;
    static final java.lang.Object field80;
    static final java.lang.Object m;
    static final java.lang.Object s;
    static final java.lang.Object field71;

    // ========== МЕТОДЫ ==========

    public DurationFormatUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.lang.String formatDurationHMS(long arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "HH:mm:ss.SSS"
        // Вызовы методов: org.apache.commons.lang3.time.DurationFormatUtils.formatDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatDurationISO(long arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.S..."
        // Вызовы методов: org.apache.commons.lang3.time.DurationFormatUtils.formatDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatDuration(long arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DurationFormatUtils.formatDuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatDuration(long arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 89
        // Строковые константы: "durationMillis must not be neg..."
        // Числовые константы: 9223372036854775807, 86400000, 86400000, 3600000, 3600000 и еще 4
        // Вызовы методов: org.apache.commons.lang3.Validate.inclusiveBetween, org.apache.commons.lang3.time.DurationFormatUtils.lexx, org.apache.commons.lang3.time.DurationFormatUtils$Token.containsTokenWithValue, org.apache.commons.lang3.time.DurationFormatUtils.format и другие...
        // Доступ к полям: org.apache.commons.lang3.time.DurationFormatUtils.d, org.apache.commons.lang3.time.DurationFormatUtils.H, org.apache.commons.lang3.time.DurationFormatUtils.m, org.apache.commons.lang3.time.DurationFormatUtils.s
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatDurationWords(long arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 139
        // Строковые константы: "d' days 'H' hours 'm' minutes ...", " ", " 0 days" и еще 24
        // Вызовы методов: org.apache.commons.lang3.time.DurationFormatUtils.formatDuration, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.commons.lang3.StringUtils.replaceOnce и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatPeriodISO(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Строковые константы: "'P'yyyy'Y'M'M'd'DT'H'H'm'M's.S..."
        // Вызовы методов: java.util.TimeZone.getDefault, org.apache.commons.lang3.time.DurationFormatUtils.formatPeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatPeriod(long arg0, long arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.TimeZone.getDefault, org.apache.commons.lang3.time.DurationFormatUtils.formatPeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatPeriod(long arg0, long arg1, java.lang.String arg2, boolean arg3, java.util.TimeZone arg4) {
        // Байткод инструкций: 324
        // Строковые константы: "startMillis must not be greate..."
        // Вызовы методов: org.apache.commons.lang3.Validate.isTrue, org.apache.commons.lang3.time.DurationFormatUtils.lexx, java.util.Calendar.getInstance, java.util.Date.<init>, java.util.Calendar.setTime и другие...
        // Доступ к полям: org.apache.commons.lang3.time.DurationFormatUtils.M, org.apache.commons.lang3.time.DurationFormatUtils.y, org.apache.commons.lang3.time.DurationFormatUtils.d, org.apache.commons.lang3.time.DurationFormatUtils.H, org.apache.commons.lang3.time.DurationFormatUtils.m
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String format(org.apache.commons.lang3.time.DurationFormatUtils$Token[] arg0, long arg1, long arg2, long arg3, long arg4, long arg5, long arg6, long arg7, boolean arg8) {
        // Байткод инструкций: 169
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.lang3.time.DurationFormatUtils$Token.getValue, org.apache.commons.lang3.time.DurationFormatUtils$Token.getCount, java.lang.Object.toString, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.commons.lang3.time.DurationFormatUtils.y, org.apache.commons.lang3.time.DurationFormatUtils.M, org.apache.commons.lang3.time.DurationFormatUtils.d, org.apache.commons.lang3.time.DurationFormatUtils.H, org.apache.commons.lang3.time.DurationFormatUtils.m
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String paddedValue(long arg0, boolean arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Long.toString, org.apache.commons.lang3.StringUtils.leftPad
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.commons.lang3.time.DurationFormatUtils$Token[] lexx(java.lang.String arg0) {
        // Байткод инструкций: 162
        // Строковые константы: "Unmatched quote in format: "
        // Вызовы методов: java.lang.String.length, java.util.ArrayList.<init>, java.lang.String.charAt, java.lang.StringBuilder.append, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.commons.lang3.time.DurationFormatUtils.y, org.apache.commons.lang3.time.DurationFormatUtils.M, org.apache.commons.lang3.time.DurationFormatUtils.d, org.apache.commons.lang3.time.DurationFormatUtils.H, org.apache.commons.lang3.time.DurationFormatUtils.m
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

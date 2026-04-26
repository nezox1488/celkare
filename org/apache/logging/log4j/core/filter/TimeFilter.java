package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/TimeFilter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class TimeFilter extends org.apache.logging.log4j.core.filter.AbstractFilter {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.util.Clock CLOCK;
    private static final long HOUR_MS = 3600000;
    private static final long MINUTE_MS = 60000;
    private static final long SECOND_MS = 1000;
    private final long start;
    private final long end;
    private final java.util.TimeZone timezone;
    private long midnightToday;
    private long midnightTomorrow;

    // ========== МЕТОДЫ ==========

    private TimeFilter(long arg0, long arg1, java.util.TimeZone arg2, org.apache.logging.log4j.core.Filter$Result arg3, org.apache.logging.log4j.core.Filter$Result arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilter.<init>, org.apache.logging.log4j.core.filter.TimeFilter.initMidnight
        // Доступ к полям: org.apache.logging.log4j.core.filter.TimeFilter.start, org.apache.logging.log4j.core.filter.TimeFilter.end, org.apache.logging.log4j.core.filter.TimeFilter.timezone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void initMidnight(long arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.util.Calendar.getInstance, java.util.Calendar.setTimeInMillis, java.util.Calendar.set, java.util.Calendar.getTimeInMillis, java.util.Calendar.add
        // Доступ к полям: org.apache.logging.log4j.core.filter.TimeFilter.timezone, org.apache.logging.log4j.core.filter.TimeFilter.midnightToday, org.apache.logging.log4j.core.filter.TimeFilter.midnightTomorrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    org.apache.logging.log4j.core.Filter$Result filter(long arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.initMidnight
        // Доступ к полям: org.apache.logging.log4j.core.filter.TimeFilter.midnightTomorrow, org.apache.logging.log4j.core.filter.TimeFilter.midnightToday, org.apache.logging.log4j.core.filter.TimeFilter.start, org.apache.logging.log4j.core.filter.TimeFilter.end, org.apache.logging.log4j.core.filter.TimeFilter.onMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getTimeMillis, org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.Filter$Result filter() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.util.Clock.currentTimeMillis, org.apache.logging.log4j.core.filter.TimeFilter.filter
        // Доступ к полям: org.apache.logging.log4j.core.filter.TimeFilter.CLOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, org.apache.logging.log4j.message.Message arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.Object arg3, java.lang.Throwable arg4) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object[] arg4) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.Filter$Result filter(org.apache.logging.log4j.core.Logger arg0, org.apache.logging.log4j.Level arg1, org.apache.logging.log4j.Marker arg2, java.lang.String arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12, java.lang.Object arg13) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 29
        // Строковые константы: "start=", ", end=", ", timezone="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.core.filter.TimeFilter.start, org.apache.logging.log4j.core.filter.TimeFilter.end, org.apache.logging.log4j.core.filter.TimeFilter.timezone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.filter.TimeFilter createFilter(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, org.apache.logging.log4j.core.Filter$Result arg3, org.apache.logging.log4j.core.Filter$Result arg4) {
        // Байткод инструкций: 42
        // Числовые константы: 9223372036854775807
        // Вызовы методов: org.apache.logging.log4j.core.filter.TimeFilter.parseTimestamp, java.util.TimeZone.getDefault, java.util.TimeZone.getTimeZone, org.apache.logging.log4j.core.filter.TimeFilter.<init>
        // Доступ к полям: org.apache.logging.log4j.core.Filter$Result.NEUTRAL, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long parseTimestamp(java.lang.String arg0, long arg1) {
        // Байткод инструкций: 30
        // Строковые константы: "HH:mm:ss", "UTC", "Error parsing TimeFilter times..."
        // Вызовы методов: java.text.SimpleDateFormat.<init>, java.util.TimeZone.getTimeZone, java.text.SimpleDateFormat.setTimeZone, java.text.SimpleDateFormat.parse, java.util.Date.getTime
        // Доступ к полям: org.apache.logging.log4j.core.filter.TimeFilter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}

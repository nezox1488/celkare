package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/FixedDateFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class FixedDateFormat {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat fixedFormat;
    private final java.util.TimeZone timeZone;
    private final int length;
    private final org.apache.logging.log4j.core.util.datetime.FastDateFormat fastDateFormat;
    private final char timeSeparatorChar;
    private final char millisSeparatorChar;
    private final int timeSeparatorLength;
    private final int millisSeparatorLength;
    private volatile long midnightToday;
    private volatile long midnightTomorrow;
    private char[] cachedDate;
    private int dateLength;

    // ========== МЕТОДЫ ==========

    FixedDateFormat(org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat arg0, java.util.TimeZone arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.access$000, org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.access$100, org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.access$200
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.midnightToday, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.midnightTomorrow, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.fixedFormat, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.timeZone, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.timeSeparatorChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.util.datetime.FixedDateFormat createIfSupported(java.lang.String[] arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: java.util.TimeZone.getDefault, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.<init>, java.util.TimeZone.getTimeZone, org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.lookup и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FixedDateFormat create(org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.TimeZone.getDefault, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FixedDateFormat create(org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat arg0, java.util.TimeZone arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.TimeZone.getDefault, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.getPattern
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.fixedFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.TimeZone getTimeZone() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long millisSinceMidnight(long arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.updateMidnightMillis
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.midnightTomorrow, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.midnightToday
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void updateMidnightMillis(long arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.updateCachedDate, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.calcMidnightMillis
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.midnightTomorrow, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.midnightToday
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long calcMidnightMillis(long arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.Calendar.getInstance, java.util.Calendar.setTimeInMillis, java.util.Calendar.set, java.util.Calendar.add, java.util.Calendar.getTimeInMillis
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void updateCachedDate(long arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.core.util.datetime.FastDateFormat.format, java.lang.StringBuilder.toString, java.lang.String.toCharArray, java.lang.StringBuilder.length
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.fastDateFormat, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.cachedDate, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.dateLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String format(long arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.format, java.lang.String.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int format(long arg0, char[] arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.millisSinceMidnight, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.writeDate, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.writeTime
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.dateLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void writeDate(char[] arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.cachedDate, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.dateLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int writeTime(int arg0, char[] arg1, int arg2) {
        // Байткод инструкций: 178
        // Числовые константы: 3600000, 3600000, 60000, 60000
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat.timeSeparatorChar, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.timeSeparatorLength, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.millisSeparatorChar, org.apache.logging.log4j.core.util.datetime.FixedDateFormat.millisSeparatorLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

package org.apache.logging.log4j.core.pattern;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/pattern/CachedDateFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class CachedDateFormat extends java.text.DateFormat {

    // ========== ПОЛЯ ==========
    public static final int NO_MILLISECONDS = -2;
    public static final int UNRECOGNIZED_MILLISECONDS = -1;
    private static final long serialVersionUID = -1253877934598423628;
    private static final java.lang.String DIGITS = "0123456789";
    private static final int MAGIC1 = 654;
    private static final java.lang.String MAGICSTRING1 = "654";
    private static final int MAGIC2 = 987;
    private static final java.lang.String MAGICSTRING2 = "987";
    private static final java.lang.String ZERO_STRING = "000";
    private static final int BUF_SIZE = 50;
    private static final int DEFAULT_VALIDITY = 1000;
    private static final int THREE_DIGITS = 100;
    private static final int TWO_DIGITS = 10;
    private static final long SLOTS = 1000;
    private final java.text.DateFormat formatter;
    private int millisecondStart;
    private long slotBegin;
    private final java.lang.StringBuffer cache;
    private final int expiration;
    private long previousTime;
    private final java.util.Date tmpDate;

    // ========== МЕТОДЫ ==========

    public CachedDateFormat(java.text.DateFormat arg0, int arg1) {
        // Байткод инструкций: 46
        // Строковые константы: "dateFormat cannot be null", "expiration must be non-negativ..."
        // Числовые константы: -9223372036854775808, -9223372036854775808
        // Вызовы методов: java.text.DateFormat.<init>, java.lang.StringBuffer.<init>, java.util.Date.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.core.pattern.CachedDateFormat.cache, org.apache.logging.log4j.core.pattern.CachedDateFormat.tmpDate, org.apache.logging.log4j.core.pattern.CachedDateFormat.formatter, org.apache.logging.log4j.core.pattern.CachedDateFormat.expiration, org.apache.logging.log4j.core.pattern.CachedDateFormat.millisecondStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int findMillisecondStart(long arg0, java.lang.String arg1, java.text.DateFormat arg2) {
        // Байткод инструкций: 121
        // Строковые константы: "654", "987", "ABC" и еще 2
        // Числовые константы: 1000, 1000, 1000
        // Вызовы методов: java.util.Date.<init>, java.text.DateFormat.format, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuffer.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.StringBuffer format(java.util.Date arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Date.getTime, org.apache.logging.log4j.core.pattern.CachedDateFormat.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(long arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 124
        // Числовые константы: 1000, 1000, 1000, 1000
        // Вызовы методов: java.lang.StringBuffer.append, org.apache.logging.log4j.core.pattern.CachedDateFormat.millisecondFormat, java.lang.StringBuffer.setLength, java.util.Date.setTime, java.text.DateFormat.format и другие...
        // Доступ к полям: org.apache.logging.log4j.core.pattern.CachedDateFormat.previousTime, org.apache.logging.log4j.core.pattern.CachedDateFormat.cache, org.apache.logging.log4j.core.pattern.CachedDateFormat.millisecondStart, org.apache.logging.log4j.core.pattern.CachedDateFormat.slotBegin, org.apache.logging.log4j.core.pattern.CachedDateFormat.expiration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void millisecondFormat(int arg0, java.lang.StringBuffer arg1, int arg2) {
        // Байткод инструкций: 31
        // Строковые константы: "0123456789", "0123456789", "0123456789"
        // Вызовы методов: java.lang.String.charAt, java.lang.StringBuffer.setCharAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTimeZone(java.util.TimeZone arg0) {
        // Байткод инструкций: 11
        // Числовые константы: -9223372036854775808, -9223372036854775808
        // Вызовы методов: java.text.DateFormat.setTimeZone
        // Доступ к полям: org.apache.logging.log4j.core.pattern.CachedDateFormat.formatter, org.apache.logging.log4j.core.pattern.CachedDateFormat.previousTime, org.apache.logging.log4j.core.pattern.CachedDateFormat.slotBegin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date parse(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.text.DateFormat.parse
        // Доступ к полям: org.apache.logging.log4j.core.pattern.CachedDateFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.NumberFormat getNumberFormat() {
        // Байткод инструкций: 4
        // Вызовы методов: java.text.DateFormat.getNumberFormat
        // Доступ к полям: org.apache.logging.log4j.core.pattern.CachedDateFormat.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int getMaximumCacheValidity(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "SSS"
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.lastIndexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

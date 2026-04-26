package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/FixedDateFormat$FixedFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final enum FixedDateFormat$FixedFormat extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat ABSOLUTE;
    public static final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat ABSOLUTE_PERIOD;
    public static final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat COMPACT;
    public static final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat DATE;
    public static final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat DATE_PERIOD;
    public static final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat DEFAULT;
    public static final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat DEFAULT_PERIOD;
    public static final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat ISO8601_BASIC;
    public static final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat ISO8601_BASIC_PERIOD;
    public static final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat ISO8601;
    public static final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat ISO8601_PERIOD;
    private final java.lang.String pattern;
    private final java.lang.String datePattern;
    private final int escapeCount;
    private final char timeSeparatorChar;
    private final int timeSeparatorLength;
    private final char millisSeparatorChar;
    private final int millisSeparatorLength;
    private static final org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat;.clone
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private FixedDateFormat$FixedFormat(java.lang.String arg0, int arg1, java.lang.String arg2, java.lang.String arg3, int arg4, char arg5, int arg6, char arg7, int arg8) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Enum.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.timeSeparatorChar, org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.timeSeparatorLength, org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.millisSeparatorChar, org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.millisSeparatorLength, org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDatePattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.datePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat lookup(java.lang.String arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.values, org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.name, java.lang.String.equals, org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.getPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getLength() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.pattern, org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.escapeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getDatePatternLength() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.getDatePattern, java.lang.String.length
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.escapeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.core.util.datetime.FastDateFormat getFastDateFormat() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.getFastDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.util.datetime.FastDateFormat getFastDateFormat(java.util.TimeZone arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.getDatePattern, org.apache.logging.log4j.core.util.datetime.FastDateFormat.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static char access$000(org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.timeSeparatorChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    static int access$100(org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.timeSeparatorLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static char access$200(org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.millisSeparatorChar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    static int access$300(org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FixedDateFormat$FixedFormat.millisSeparatorLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/DateFormatter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class DateFormatter {

    // ========== ПОЛЯ ==========
    private static final java.util.BitSet DELIMITERS;
    private static final java.lang.String[] DAY_OF_WEEK_TO_SHORT_NAME;
    private static final java.lang.String[] CALENDAR_MONTH_TO_SHORT_NAME;
    private static final io.netty.util.concurrent.FastThreadLocal INSTANCES;
    private final java.util.GregorianCalendar cal;
    private final java.lang.StringBuilder field62;
    private boolean timeFound;
    private int hours;
    private int minutes;
    private int seconds;
    private boolean dayOfMonthFound;
    private int dayOfMonth;
    private boolean monthFound;
    private int month;
    private boolean yearFound;
    private int year;

    // ========== МЕТОДЫ ==========

    public static java.util.Date parseHttpDate(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.CharSequence.length, io.netty.handler.codec.DateFormatter.parseHttpDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date parseHttpDate(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 35
        // Строковые константы: "Can't have end < start", "Can't parse more than 64 chars...", "txt"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.DateFormatter.formatter, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.DateFormatter.parse0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String format(java.util.Date arg0) {
        // Байткод инструкций: 7
        // Строковые константы: "date"
        // Вызовы методов: io.netty.handler.codec.DateFormatter.formatter, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.DateFormatter.format0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.StringBuilder append(java.util.Date arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "date", "sb"
        // Вызовы методов: io.netty.handler.codec.DateFormatter.formatter, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.DateFormatter.append0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.DateFormatter formatter() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.get, io.netty.handler.codec.DateFormatter.reset
        // Доступ к полям: io.netty.handler.codec.DateFormatter.INSTANCES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isDelim(char arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.BitSet.get
        // Доступ к полям: io.netty.handler.codec.DateFormatter.DELIMITERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isDigit(char arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int getNumericalValue(char arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private DateFormatter() {
        // Байткод инструкций: 18
        // Строковые константы: "UTC"
        // Вызовы методов: java.lang.Object.<init>, java.util.TimeZone.getTimeZone, java.util.GregorianCalendar.<init>, java.lang.StringBuilder.<init>, io.netty.handler.codec.DateFormatter.reset
        // Доступ к полям: io.netty.handler.codec.DateFormatter.cal, io.netty.handler.codec.DateFormatter.sb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.GregorianCalendar.clear, java.lang.StringBuilder.setLength
        // Доступ к полям: io.netty.handler.codec.DateFormatter.timeFound, io.netty.handler.codec.DateFormatter.hours, io.netty.handler.codec.DateFormatter.minutes, io.netty.handler.codec.DateFormatter.seconds, io.netty.handler.codec.DateFormatter.dayOfMonthFound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean tryParseTime(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 113
        // Вызовы методов: java.lang.CharSequence.charAt, io.netty.handler.codec.DateFormatter.isDigit, io.netty.handler.codec.DateFormatter.getNumericalValue и другие...
        // Доступ к полям: io.netty.handler.codec.DateFormatter.hours, io.netty.handler.codec.DateFormatter.minutes, io.netty.handler.codec.DateFormatter.seconds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean tryParseDayOfMonth(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.CharSequence.charAt, io.netty.handler.codec.DateFormatter.isDigit, io.netty.handler.codec.DateFormatter.getNumericalValue и другие...
        // Доступ к полям: io.netty.handler.codec.DateFormatter.dayOfMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean matchMonth(java.lang.String arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.util.AsciiString.regionMatchesAscii
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean tryParseMonth(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 135
        // Строковые константы: "Jan", "Feb", "Mar" и еще 9
        // Вызовы методов: io.netty.handler.codec.DateFormatter.matchMonth и другие...
        // Доступ к полям: io.netty.handler.codec.DateFormatter.month
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean tryParseYear(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 98
        // Вызовы методов: java.lang.CharSequence.charAt, io.netty.handler.codec.DateFormatter.isDigit, io.netty.handler.codec.DateFormatter.getNumericalValue и другие...
        // Доступ к полям: io.netty.handler.codec.DateFormatter.year
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean parseToken(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 116
        // Вызовы методов: io.netty.handler.codec.DateFormatter.tryParseTime, io.netty.handler.codec.DateFormatter.tryParseDayOfMonth, io.netty.handler.codec.DateFormatter.tryParseMonth, io.netty.handler.codec.DateFormatter.tryParseYear и другие...
        // Доступ к полям: io.netty.handler.codec.DateFormatter.timeFound, io.netty.handler.codec.DateFormatter.dayOfMonthFound, io.netty.handler.codec.DateFormatter.monthFound, io.netty.handler.codec.DateFormatter.yearFound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.Date parse0(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.DateFormatter.parse1, io.netty.handler.codec.DateFormatter.normalizeAndValidate, io.netty.handler.codec.DateFormatter.computeDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean parse1(java.lang.CharSequence arg0, int arg1, int arg2) {
        // Байткод инструкций: 56
        // Вызовы методов: java.lang.CharSequence.charAt, io.netty.handler.codec.DateFormatter.isDelim, io.netty.handler.codec.DateFormatter.parseToken, java.lang.CharSequence.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean normalizeAndValidate() {
        // Байткод инструкций: 64
        // Доступ к полям: io.netty.handler.codec.DateFormatter.dayOfMonth, io.netty.handler.codec.DateFormatter.hours, io.netty.handler.codec.DateFormatter.minutes, io.netty.handler.codec.DateFormatter.seconds, io.netty.handler.codec.DateFormatter.year
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.Date computeDate() {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.GregorianCalendar.set, java.util.GregorianCalendar.getTime
        // Доступ к полям: io.netty.handler.codec.DateFormatter.cal, io.netty.handler.codec.DateFormatter.dayOfMonth, io.netty.handler.codec.DateFormatter.month, io.netty.handler.codec.DateFormatter.year, io.netty.handler.codec.DateFormatter.hours
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String format0(java.util.Date arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.DateFormatter.append0, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.DateFormatter.sb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuilder append0(java.util.Date arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 73
        // Строковые константы: ", ", " GMT"
        // Вызовы методов: java.util.GregorianCalendar.setTime, java.util.GregorianCalendar.get, java.lang.StringBuilder.append, io.netty.handler.codec.DateFormatter.appendZeroLeftPadded и другие...
        // Доступ к полям: io.netty.handler.codec.DateFormatter.cal, io.netty.handler.codec.DateFormatter.DAY_OF_WEEK_TO_SHORT_NAME, io.netty.handler.codec.DateFormatter.CALENDAR_MONTH_TO_SHORT_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.StringBuilder appendZeroLeftPadded(int arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    DateFormatter(io.netty.handler.codec.DateFormatter$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.DateFormatter.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/FastDateFormat.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class FastDateFormat extends org.apache.logging.log4j.core.util.datetime.Format implements org.apache.logging.log4j.core.util.datetime.DateParser, org.apache.logging.log4j.core.util.datetime.DatePrinter {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 2;
    public static final int FULL = 0;
    public static final int LONG = 1;
    public static final int MEDIUM = 2;
    public static final int SHORT = 3;
    private static final org.apache.logging.log4j.core.util.datetime.FormatCache cache;
    private final org.apache.logging.log4j.core.util.datetime.FastDatePrinter printer;
    private final org.apache.logging.log4j.core.util.datetime.FastDateParser parser;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getInstance(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getInstance(java.lang.String arg0, java.util.TimeZone arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getInstance(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getInstance(java.lang.String arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getDateInstance(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getDateInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getDateInstance(int arg0, java.util.Locale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getDateInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getDateInstance(int arg0, java.util.TimeZone arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getDateInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getDateInstance(int arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getDateInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getTimeInstance(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getTimeInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getTimeInstance(int arg0, java.util.Locale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getTimeInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getTimeInstance(int arg0, java.util.TimeZone arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getTimeInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getTimeInstance(int arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getTimeInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getDateTimeInstance(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getDateTimeInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getDateTimeInstance(int arg0, int arg1, java.util.Locale arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getDateTimeInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getDateTimeInstance(int arg0, int arg1, java.util.TimeZone arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateFormat.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.util.datetime.FastDateFormat getDateTimeInstance(int arg0, int arg1, java.util.TimeZone arg2, java.util.Locale arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FormatCache.getDateTimeInstance
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected FastDateFormat(java.lang.String arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected FastDateFormat(java.lang.String arg0, java.util.TimeZone arg1, java.util.Locale arg2, java.util.Date arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.Format.<init>, org.apache.logging.log4j.core.util.datetime.FastDatePrinter.<init>, org.apache.logging.log4j.core.util.datetime.FastDateParser.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer, org.apache.logging.log4j.core.util.datetime.FastDateFormat.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.StringBuilder format(java.lang.Object arg0, java.lang.StringBuilder arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.format, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.format
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.format
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(java.util.Calendar arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.format
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable format(long arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.format
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable format(java.util.Date arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.format
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable format(java.util.Calendar arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.format
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date parse(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.parse
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date parse(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.parse
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean parse(java.lang.String arg0, java.text.ParsePosition arg1, java.util.Calendar arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.parse
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDateParser.parseObject
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPattern() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.getPattern
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.TimeZone getTimeZone() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.getTimeZone
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Locale getLocale() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.getLocale
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxLengthEstimate() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.getMaxLengthEstimate
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.equals
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.datetime.FastDatePrinter.hashCode
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: "FastDateFormat[", ",", "," и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.util.datetime.FastDatePrinter.getPattern, org.apache.logging.log4j.core.util.datetime.FastDatePrinter.getLocale, org.apache.logging.log4j.core.util.datetime.FastDatePrinter.getTimeZone
        // Доступ к полям: org.apache.logging.log4j.core.util.datetime.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

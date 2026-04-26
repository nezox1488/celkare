package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/FastDateFormat.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FastDateFormat extends java.text.Format implements org.apache.commons.lang3.time.DateParser, org.apache.commons.lang3.time.DatePrinter {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 2;
    public static final int FULL = 0;
    public static final int LONG = 1;
    public static final int MEDIUM = 2;
    public static final int SHORT = 3;
    private static final org.apache.commons.lang3.time.FormatCache cache;
    private final org.apache.commons.lang3.time.FastDatePrinter printer;
    private final org.apache.commons.lang3.time.FastDateParser parser;

    // ========== МЕТОДЫ ==========

    public static org.apache.commons.lang3.time.FastDateFormat getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getInstance(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getInstance(java.lang.String arg0, java.util.TimeZone arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getInstance(java.lang.String arg0, java.util.Locale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getInstance(java.lang.String arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getDateInstance(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getDateInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getDateInstance(int arg0, java.util.Locale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getDateInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getDateInstance(int arg0, java.util.TimeZone arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getDateInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getDateInstance(int arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getDateInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getTimeInstance(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getTimeInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getTimeInstance(int arg0, java.util.Locale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getTimeInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getTimeInstance(int arg0, java.util.TimeZone arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getTimeInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getTimeInstance(int arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getTimeInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getDateTimeInstance(int arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getDateTimeInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getDateTimeInstance(int arg0, int arg1, java.util.Locale arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getDateTimeInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getDateTimeInstance(int arg0, int arg1, java.util.TimeZone arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.FastDateFormat.getDateTimeInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.lang3.time.FastDateFormat getDateTimeInstance(int arg0, int arg1, java.util.TimeZone arg2, java.util.Locale arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.lang3.time.FormatCache.getDateTimeInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.cache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected FastDateFormat(java.lang.String arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FastDateFormat.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected FastDateFormat(java.lang.String arg0, java.util.TimeZone arg1, java.util.Locale arg2, java.util.Date arg3) {
        // Байткод инструкций: 20
        // Вызовы методов: java.text.Format.<init>, org.apache.commons.lang3.time.FastDatePrinter.<init>, org.apache.commons.lang3.time.FastDateParser.<init>
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer, org.apache.commons.lang3.time.FastDateFormat.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.format, java.lang.StringBuffer.append
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.format
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.format
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(java.util.Calendar arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.format
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(long arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.format
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.util.Date arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.format
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.util.Calendar arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.format
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable format(long arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.format
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable format(java.util.Date arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.format
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable format(java.util.Calendar arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.format
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date parse(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.FastDateParser.parse
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date parse(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.FastDateParser.parse
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean parse(java.lang.String arg0, java.text.ParsePosition arg1, java.util.Calendar arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.lang3.time.FastDateParser.parse
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.FastDateParser.parseObject
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.parser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPattern() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.getPattern
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.TimeZone getTimeZone() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.getTimeZone
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Locale getLocale() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.getLocale
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxLengthEstimate() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.getMaxLengthEstimate
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.equals
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.hashCode
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: "FastDateFormat[", ",", "," и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.commons.lang3.time.FastDatePrinter.getPattern, org.apache.commons.lang3.time.FastDatePrinter.getLocale, org.apache.commons.lang3.time.FastDatePrinter.getTimeZone
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.StringBuffer applyRules(java.util.Calendar arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.applyRules
        // Доступ к полям: org.apache.commons.lang3.time.FastDateFormat.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

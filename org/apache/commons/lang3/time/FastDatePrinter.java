package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/FastDatePrinter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FastDatePrinter implements org.apache.commons.lang3.time.DatePrinter, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    public static final int FULL = 0;
    public static final int LONG = 1;
    public static final int MEDIUM = 2;
    public static final int SHORT = 3;
    private final java.lang.String mPattern;
    private final java.util.TimeZone mTimeZone;
    private final java.util.Locale mLocale;
    private transient org.apache.commons.lang3.time.FastDatePrinter$Rule[] mRules;
    private transient int mMaxLengthEstimate;
    private static final int MAX_DIGITS = 10;
    private static final java.util.concurrent.ConcurrentMap cTimeZoneDisplayCache;

    // ========== МЕТОДЫ ==========

    protected FastDatePrinter(java.lang.String arg0, java.util.TimeZone arg1, java.util.Locale arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.lang3.time.FastDatePrinter.init
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mPattern, org.apache.commons.lang3.time.FastDatePrinter.mTimeZone, org.apache.commons.lang3.time.FastDatePrinter.mLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init() {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.parsePattern, java.util.List.size, java.util.List.toArray, org.apache.commons.lang3.time.FastDatePrinter$Rule.estimateLength
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mRules, org.apache.commons.lang3.time.FastDatePrinter.mMaxLengthEstimate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.List parsePattern() {
        // Байткод инструкций: 358
        // Строковые константы: "Illegal pattern component: "
        // Вызовы методов: java.text.DateFormatSymbols.<init>, java.util.ArrayList.<init>, java.text.DateFormatSymbols.getEras, java.text.DateFormatSymbols.getMonths, java.text.DateFormatSymbols.getShortMonths и другие...
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mLocale, org.apache.commons.lang3.time.FastDatePrinter.mPattern, org.apache.commons.lang3.time.FastDatePrinter$TwoDigitYearField.INSTANCE, org.apache.commons.lang3.time.FastDatePrinter$TwoDigitMonthField.INSTANCE, org.apache.commons.lang3.time.FastDatePrinter$UnpaddedMonthField.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String parseToken(java.lang.String arg0, int[] arg1) {
        // Байткод инструкций: 135
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.commons.lang3.time.FastDatePrinter$NumberRule selectNumberRule(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter$UnpaddedNumberField.<init>, org.apache.commons.lang3.time.FastDatePrinter$TwoDigitNumberField.<init>, org.apache.commons.lang3.time.FastDatePrinter$PaddedNumberField.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2) {
        // Байткод инструкций: 51
        // Строковые константы: "Unknown class: ", "<null>"
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.format, java.lang.Long.longValue, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String format(java.lang.Object arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "Unknown class: ", "<null>"
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.format, java.lang.Long.longValue, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.newCalendar, java.util.Calendar.setTimeInMillis, org.apache.commons.lang3.time.FastDatePrinter.applyRulesToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String applyRulesToString(java.util.Calendar arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.lang3.time.FastDatePrinter.applyRules, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mMaxLengthEstimate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Calendar newCalendar() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Calendar.getInstance
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mTimeZone, org.apache.commons.lang3.time.FastDatePrinter.mLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(java.util.Date arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.newCalendar, java.util.Calendar.setTime, org.apache.commons.lang3.time.FastDatePrinter.applyRulesToString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(java.util.Calendar arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.commons.lang3.time.FastDatePrinter.format, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mMaxLengthEstimate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(long arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.newCalendar, java.util.Calendar.setTimeInMillis, org.apache.commons.lang3.time.FastDatePrinter.applyRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.util.Date arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.newCalendar, java.util.Calendar.setTime, org.apache.commons.lang3.time.FastDatePrinter.applyRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.StringBuffer format(java.util.Calendar arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Calendar.getTime, org.apache.commons.lang3.time.FastDatePrinter.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable format(long arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.newCalendar, java.util.Calendar.setTimeInMillis, org.apache.commons.lang3.time.FastDatePrinter.applyRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable format(java.util.Date arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.newCalendar, java.util.Calendar.setTime, org.apache.commons.lang3.time.FastDatePrinter.applyRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Appendable format(java.util.Calendar arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Calendar.getTimeZone, java.lang.Object.equals, java.util.Calendar.clone, java.util.Calendar.setTimeZone, org.apache.commons.lang3.time.FastDatePrinter.applyRules
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mTimeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.StringBuffer applyRules(java.util.Calendar arg0, java.lang.StringBuffer arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.applyRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Appendable applyRules(java.util.Calendar arg0, java.lang.Appendable arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter$Rule.appendTo, org.apache.commons.lang3.exception.ExceptionUtils.rethrow
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.TimeZone getTimeZone() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mTimeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Locale getLocale() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMaxLengthEstimate() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mMaxLengthEstimate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.String.equals, java.lang.Object.equals, java.util.Locale.equals
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mPattern, org.apache.commons.lang3.time.FastDatePrinter.mTimeZone, org.apache.commons.lang3.time.FastDatePrinter.mLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.String.hashCode, java.lang.Object.hashCode, java.util.Locale.hashCode
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mPattern, org.apache.commons.lang3.time.FastDatePrinter.mTimeZone, org.apache.commons.lang3.time.FastDatePrinter.mLocale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 23
        // Строковые константы: "FastDatePrinter[", ",", "," и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.TimeZone.getID, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.mPattern, org.apache.commons.lang3.time.FastDatePrinter.mLocale, org.apache.commons.lang3.time.FastDatePrinter.mTimeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, org.apache.commons.lang3.time.FastDatePrinter.init
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendDigits(java.lang.Appendable arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Appendable.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendFullDigits(java.lang.Appendable arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 151
        // Вызовы методов: java.lang.Appendable.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String getTimeZoneDisplay(java.util.TimeZone arg0, boolean arg1, int arg2, java.util.Locale arg3) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter$TimeZoneDisplayKey.<init>, java.util.concurrent.ConcurrentMap.get, java.util.TimeZone.getDisplayName, java.util.concurrent.ConcurrentMap.putIfAbsent
        // Доступ к полям: org.apache.commons.lang3.time.FastDatePrinter.cTimeZoneDisplayCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(java.lang.Appendable arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.appendDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(java.lang.Appendable arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.FastDatePrinter.appendFullDigits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

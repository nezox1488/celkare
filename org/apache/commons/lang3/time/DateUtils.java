package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/DateUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DateUtils {

    // ========== ПОЛЯ ==========
    public static final long MILLIS_PER_SECOND = 1000;
    public static final long MILLIS_PER_MINUTE = 60000;
    public static final long MILLIS_PER_HOUR = 3600000;
    public static final long MILLIS_PER_DAY = 86400000;
    public static final int SEMI_MONTH = 1001;
    private static final int[][] fields;
    public static final int RANGE_WEEK_SUNDAY = 1;
    public static final int RANGE_WEEK_MONDAY = 2;
    public static final int RANGE_WEEK_RELATIVE = 3;
    public static final int RANGE_WEEK_CENTER = 4;
    public static final int RANGE_MONTH_SUNDAY = 5;
    public static final int RANGE_MONTH_MONDAY = 6;

    // ========== МЕТОДЫ ==========

    public DateUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isSameDay(java.util.Date arg0, java.util.Date arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.getInstance, java.util.Calendar.setTime, org.apache.commons.lang3.time.DateUtils.isSameDay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isSameDay(java.util.Calendar arg0, java.util.Calendar arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isSameInstant(java.util.Date arg0, java.util.Date arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Date.getTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isSameInstant(java.util.Calendar arg0, java.util.Calendar arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.getTime, java.util.Date.getTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isSameLocalTime(java.util.Calendar arg0, java.util.Calendar arg1) {
        // Байткод инструкций: 71
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.get, java.lang.Object.getClass и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.util.Date parseDate(java.lang.String arg0, java.lang.String[] arg1) throws java.text.ParseException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.parseDate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date parseDate(java.lang.String arg0, java.util.Locale arg1, java.lang.String[] arg2) throws java.text.ParseException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.parseDateWithLeniency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date parseDateStrictly(java.lang.String arg0, java.lang.String[] arg1) throws java.text.ParseException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.parseDateStrictly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date parseDateStrictly(java.lang.String arg0, java.util.Locale arg1, java.lang.String[] arg2) throws java.text.ParseException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.parseDateWithLeniency
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Date parseDateWithLeniency(java.lang.String arg0, java.util.Locale arg1, java.lang.String[] arg2, boolean arg3) throws java.text.ParseException {
        // Байткод инструкций: 97
        // Строковые константы: "Date and Patterns must not be ...", "Unable to parse the date: "
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.TimeZone.getDefault, java.util.Locale.getDefault, java.text.ParsePosition.<init>, java.util.Calendar.getInstance и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date addYears(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date addMonths(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date addWeeks(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date addDays(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date addHours(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date addMinutes(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date addSeconds(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date addMilliseconds(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Date add(java.util.Date arg0, int arg1, int arg2) {
        // Байткод инструкций: 20
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.getInstance, java.util.Calendar.setTime, java.util.Calendar.add, java.util.Calendar.getTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date setYears(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date setMonths(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date setDays(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date setHours(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date setMinutes(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date setSeconds(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date setMilliseconds(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Date set(java.util.Date arg0, int arg1, int arg2) {
        // Байткод инструкций: 23
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.getInstance, java.util.Calendar.setLenient, java.util.Calendar.setTime, java.util.Calendar.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Calendar toCalendar(java.util.Date arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Calendar.getInstance, java.util.Calendar.setTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Calendar toCalendar(java.util.Date arg0, java.util.TimeZone arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Calendar.getInstance, java.util.Calendar.setTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date round(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.getInstance, java.util.Calendar.setTime, org.apache.commons.lang3.time.DateUtils.modify, java.util.Calendar.getTime
        // Доступ к полям: org.apache.commons.lang3.time.DateUtils$ModifyType.ROUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Calendar round(java.util.Calendar arg0, int arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.clone, org.apache.commons.lang3.time.DateUtils.modify
        // Доступ к полям: org.apache.commons.lang3.time.DateUtils$ModifyType.ROUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date round(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "The date must not be null", "Could not round "
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.time.DateUtils.round, java.util.Calendar.getTime, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date truncate(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.getInstance, java.util.Calendar.setTime, org.apache.commons.lang3.time.DateUtils.modify, java.util.Calendar.getTime
        // Доступ к полям: org.apache.commons.lang3.time.DateUtils$ModifyType.TRUNCATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Calendar truncate(java.util.Calendar arg0, int arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.clone, org.apache.commons.lang3.time.DateUtils.modify
        // Доступ к полям: org.apache.commons.lang3.time.DateUtils$ModifyType.TRUNCATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date truncate(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "The date must not be null", "Could not truncate "
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.time.DateUtils.truncate, java.util.Calendar.getTime, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date ceiling(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.getInstance, java.util.Calendar.setTime, org.apache.commons.lang3.time.DateUtils.modify, java.util.Calendar.getTime
        // Доступ к полям: org.apache.commons.lang3.time.DateUtils$ModifyType.CEILING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Calendar ceiling(java.util.Calendar arg0, int arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.clone, org.apache.commons.lang3.time.DateUtils.modify
        // Доступ к полям: org.apache.commons.lang3.time.DateUtils$ModifyType.CEILING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Date ceiling(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 40
        // Строковые константы: "The date must not be null", "Could not find ceiling of for ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.time.DateUtils.ceiling, java.util.Calendar.getTime, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void modify(java.util.Calendar arg0, int arg1, org.apache.commons.lang3.time.DateUtils$ModifyType arg2) {
        // Байткод инструкций: 341
        // Строковые константы: "Calendar value too large for a...", "The field ", " is not supported"
        // Числовые константы: 280000000, 1000, 60000
        // Вызовы методов: java.util.Calendar.get, java.lang.ArithmeticException.<init>, java.util.Calendar.getTime, java.util.Date.getTime, java.util.Date.setTime и другие...
        // Доступ к полям: org.apache.commons.lang3.time.DateUtils$ModifyType.TRUNCATE, org.apache.commons.lang3.time.DateUtils.fields, org.apache.commons.lang3.time.DateUtils$ModifyType.CEILING, org.apache.commons.lang3.time.DateUtils$ModifyType.ROUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Iterator iterator(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.getInstance, java.util.Calendar.setTime, org.apache.commons.lang3.time.DateUtils.iterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator iterator(java.util.Calendar arg0, int arg1) {
        // Байткод инструкций: 152
        // Строковые константы: "The date must not be null", "The range style ", " is not valid."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.time.DateUtils.truncate, java.util.Calendar.clone, java.util.Calendar.add, java.util.Calendar.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.Iterator iterator(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 38
        // Строковые константы: "The date must not be null", "Could not iterate based on "
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, org.apache.commons.lang3.time.DateUtils.iterator, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long getFragmentInMilliseconds(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.getFragment
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getFragmentInSeconds(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.getFragment
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getFragmentInMinutes(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.getFragment
        // Доступ к полям: java.util.concurrent.TimeUnit.MINUTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getFragmentInHours(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.getFragment
        // Доступ к полям: java.util.concurrent.TimeUnit.HOURS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getFragmentInDays(java.util.Date arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.getFragment
        // Доступ к полям: java.util.concurrent.TimeUnit.DAYS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getFragmentInMilliseconds(java.util.Calendar arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.getFragment
        // Доступ к полям: java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getFragmentInSeconds(java.util.Calendar arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.getFragment
        // Доступ к полям: java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getFragmentInMinutes(java.util.Calendar arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.getFragment
        // Доступ к полям: java.util.concurrent.TimeUnit.MINUTES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getFragmentInHours(java.util.Calendar arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.getFragment
        // Доступ к полям: java.util.concurrent.TimeUnit.HOURS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getFragmentInDays(java.util.Calendar arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.getFragment
        // Доступ к полям: java.util.concurrent.TimeUnit.DAYS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long getFragment(java.util.Date arg0, int arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 18
        // Строковые константы: "The date must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.getInstance, java.util.Calendar.setTime, org.apache.commons.lang3.time.DateUtils.getFragment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long getFragment(java.util.Calendar arg0, int arg1, java.util.concurrent.TimeUnit arg2) {
        // Байткод инструкций: 117
        // Строковые константы: "The date must not be null", "The fragment ", " is not supported"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.util.Calendar.get, java.util.concurrent.TimeUnit.convert, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: java.util.concurrent.TimeUnit.DAYS, java.util.concurrent.TimeUnit.HOURS, java.util.concurrent.TimeUnit.MINUTES, java.util.concurrent.TimeUnit.SECONDS, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean truncatedEquals(java.util.Calendar arg0, java.util.Calendar arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.truncatedCompareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean truncatedEquals(java.util.Date arg0, java.util.Date arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.truncatedCompareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int truncatedCompareTo(java.util.Calendar arg0, java.util.Calendar arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.truncate, java.util.Calendar.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int truncatedCompareTo(java.util.Date arg0, java.util.Date arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.lang3.time.DateUtils.truncate, java.util.Date.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

package org.apache.logging.log4j.core.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/CronExpression.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CronExpression {

    // ========== ПОЛЯ ==========
    protected static final int SECOND = 0;
    protected static final int MINUTE = 1;
    protected static final int HOUR = 2;
    protected static final int DAY_OF_MONTH = 3;
    protected static final int MONTH = 4;
    protected static final int DAY_OF_WEEK = 5;
    protected static final int YEAR = 6;
    protected static final int ALL_SPEC_INT = 99;
    protected static final int NO_SPEC_INT = 98;
    protected static final java.lang.Integer ALL_SPEC;
    protected static final java.lang.Integer NO_SPEC;
    protected static final java.util.Map monthMap;
    protected static final java.util.Map dayMap;
    private final java.lang.String cronExpression;
    private java.util.TimeZone timeZone;
    protected transient java.util.TreeSet seconds;
    protected transient java.util.TreeSet minutes;
    protected transient java.util.TreeSet hours;
    protected transient java.util.TreeSet daysOfMonth;
    protected transient java.util.TreeSet months;
    protected transient java.util.TreeSet daysOfWeek;
    protected transient java.util.TreeSet years;
    protected transient boolean lastdayOfWeek;
    protected transient int nthdayOfWeek;
    protected transient boolean lastdayOfMonth;
    protected transient boolean nearestWeekday;
    protected transient int lastdayOffset;
    protected transient boolean expressionParsed;
    public static final int MAX_YEAR;
    public static final java.util.Calendar MIN_CAL;
    public static final java.util.Date MIN_DATE;

    // ========== МЕТОДЫ ==========

    public CronExpression(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 41
        // Строковые константы: "cronExpression cannot be null"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.lang.String.toUpperCase, org.apache.logging.log4j.core.util.CronExpression.buildExpression
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.timeZone, org.apache.logging.log4j.core.util.CronExpression.lastdayOfWeek, org.apache.logging.log4j.core.util.CronExpression.nthdayOfWeek, org.apache.logging.log4j.core.util.CronExpression.lastdayOfMonth, org.apache.logging.log4j.core.util.CronExpression.nearestWeekday
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isSatisfiedBy(java.util.Date arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.getTimeZone, java.util.Calendar.getInstance, java.util.Calendar.setTime, java.util.Calendar.set, java.util.Calendar.getTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Date getNextValidTimeAfter(java.util.Date arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.getTimeAfter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getNextInvalidTimeAfter(java.util.Date arg0) {
        // Байткод инструкций: 51
        // Числовые константы: 1000, 1000, 1000, 1000
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.getTimeZone, java.util.Calendar.getInstance, java.util.Calendar.setTime, java.util.Calendar.set, java.util.Calendar.getTime и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.TimeZone getTimeZone() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.TimeZone.getDefault
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTimeZone(java.util.TimeZone arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.timeZone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.cronExpression
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isValidExpression(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void validateExpression(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void buildExpression(java.lang.String arg0) throws java.text.ParseException {
        // Байткод инструкций: 273
        // Строковые константы: " 	", ",", "Support for specifying 'L' and..." и еще 9
        // Вызовы методов: java.util.TreeSet.<init>, java.util.StringTokenizer.<init>, java.util.StringTokenizer.hasMoreTokens, java.util.StringTokenizer.nextToken, java.lang.String.trim и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.expressionParsed, org.apache.logging.log4j.core.util.CronExpression.seconds, org.apache.logging.log4j.core.util.CronExpression.minutes, org.apache.logging.log4j.core.util.CronExpression.hours, org.apache.logging.log4j.core.util.CronExpression.daysOfMonth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int storeExpressionVals(int arg0, java.lang.String arg1, int arg2) throws java.text.ParseException {
        // Байткод инструкций: 715
        // Строковые константы: "L", "LW", "^L-[0-9]*[W]?" и еще 23
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.skipWhiteSpace, java.lang.String.length, java.lang.String.charAt, java.lang.String.equals, java.lang.String.matches и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.nthdayOfWeek, org.apache.logging.log4j.core.util.CronExpression.lastdayOfWeek, org.apache.logging.log4j.core.util.CronExpression.lastdayOfMonth, org.apache.logging.log4j.core.util.CronExpression.daysOfMonth, org.apache.logging.log4j.core.util.CronExpression$ValueSet.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int checkNext(int arg0, java.lang.String arg1, int arg2, int arg3) throws java.text.ParseException {
        // Байткод инструкций: 408
        // Строковые константы: "Day-of-Week values must be bet...", "'L' option is not valid here. ...", ")" и еще 8
        // Вызовы методов: java.lang.String.length, org.apache.logging.log4j.core.util.CronExpression.addToSet, java.lang.String.charAt, java.text.ParseException.<init>, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.lastdayOfWeek, org.apache.logging.log4j.core.util.CronExpression.nearestWeekday, org.apache.logging.log4j.core.util.CronExpression.nthdayOfWeek, org.apache.logging.log4j.core.util.CronExpression$ValueSet.value, org.apache.logging.log4j.core.util.CronExpression$ValueSet.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getCronExpression() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.cronExpression
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getExpressionSummary() {
        // Байткод инструкций: 164
        // Строковые константы: "seconds: ", "\n", "minutes: " и еще 19
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.util.CronExpression.getExpressionSetSummary, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.seconds, org.apache.logging.log4j.core.util.CronExpression.minutes, org.apache.logging.log4j.core.util.CronExpression.hours, org.apache.logging.log4j.core.util.CronExpression.daysOfMonth, org.apache.logging.log4j.core.util.CronExpression.months
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getExpressionSetSummary(java.util.Set arg0) {
        // Байткод инструкций: 52
        // Строковые константы: "?", "*", ","
        // Вызовы методов: java.util.Set.contains, java.lang.StringBuilder.<init>, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.NO_SPEC, org.apache.logging.log4j.core.util.CronExpression.ALL_SPEC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String getExpressionSetSummary(java.util.ArrayList arg0) {
        // Байткод инструкций: 52
        // Строковые константы: "?", "*", ","
        // Вызовы методов: java.util.ArrayList.contains, java.lang.StringBuilder.<init>, java.util.ArrayList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.NO_SPEC, org.apache.logging.log4j.core.util.CronExpression.ALL_SPEC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int skipWhiteSpace(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int findNextWhiteSpace(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void addToSet(int arg0, int arg1, int arg2, int arg3) throws java.text.ParseException {
        // Байткод инструкций: 386
        // Строковые константы: "Minute and Second values must ...", "Hour values must be between 0 ...", "Day of month values must be be..." и еще 4
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.getSet, java.text.ParseException.<init>, java.lang.Integer.valueOf, java.util.TreeSet.add, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.NO_SPEC, org.apache.logging.log4j.core.util.CronExpression.ALL_SPEC, org.apache.logging.log4j.core.util.CronExpression.MAX_YEAR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.util.TreeSet getSet(int arg0) {
        // Байткод инструкций: 33
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.seconds, org.apache.logging.log4j.core.util.CronExpression.minutes, org.apache.logging.log4j.core.util.CronExpression.hours, org.apache.logging.log4j.core.util.CronExpression.daysOfMonth, org.apache.logging.log4j.core.util.CronExpression.months
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.core.util.CronExpression$ValueSet getValue(int arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.String.charAt, java.lang.String.valueOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.length и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression$ValueSet.pos, org.apache.logging.log4j.core.util.CronExpression$ValueSet.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int getNumericValue(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.findNextWhiteSpace, java.lang.String.substring, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getMonthNumber(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.get, java.lang.Integer.intValue
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.monthMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getDayOfWeekNumber(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Map.get, java.lang.Integer.intValue
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.dayMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Date getTimeAfter(java.util.Date arg0) {
        // Байткод инструкций: 1118
        // Строковые константы: "Support for specifying both a ..."
        // Числовые константы: 1000
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.getTimeZone, java.util.GregorianCalendar.<init>, java.util.Date.getTime, java.util.Date.<init>, java.util.Calendar.setTime и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.seconds, org.apache.logging.log4j.core.util.CronExpression.minutes, org.apache.logging.log4j.core.util.CronExpression.hours, org.apache.logging.log4j.core.util.CronExpression.daysOfMonth, org.apache.logging.log4j.core.util.CronExpression.NO_SPEC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setCalendarHour(java.util.Calendar arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.util.Calendar.set, java.util.Calendar.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Date getTimeBefore(java.util.Date arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.getTimeZone, java.util.Calendar.getInstance, org.apache.logging.log4j.core.util.CronExpression.findMinIncrement, java.util.Date.getTime, java.util.Date.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.MIN_DATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date getPrevFireTime(java.util.Date arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.getTimeBefore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long findMinIncrement() {
        // Байткод инструкций: 74
        // Числовые константы: 1000, 60000, 60000, 3600000, 3600000 и еще 1
        // Вызовы методов: java.util.TreeSet.size, org.apache.logging.log4j.core.util.CronExpression.minInSet, java.util.TreeSet.first, java.lang.Integer.intValue и другие...
        // Доступ к полям: org.apache.logging.log4j.core.util.CronExpression.seconds, org.apache.logging.log4j.core.util.CronExpression.minutes, org.apache.logging.log4j.core.util.CronExpression.hours
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int minInSet(java.util.TreeSet arg0) {
        // Байткод инструкций: 40
        // Числовые константы: 2147483647
        // Вызовы методов: java.util.TreeSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Date getFinalFireTime() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isLeapYear(int arg0) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int getLastDayOfMonth(int arg0, int arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "Illegal month number: "
        // Вызовы методов: org.apache.logging.log4j.core.util.CronExpression.isLeapYear, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

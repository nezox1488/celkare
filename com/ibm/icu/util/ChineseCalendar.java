package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/ChineseCalendar.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ChineseCalendar extends com.ibm.icu.util.Calendar {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 7312110751940929420;
    private int epochYear;
    private com.ibm.icu.util.TimeZone zoneAstro;
    private transient com.ibm.icu.impl.CalendarAstronomer astro;
    private transient com.ibm.icu.impl.CalendarCache winterSolsticeCache;
    private transient com.ibm.icu.impl.CalendarCache newYearCache;
    private transient boolean isLeapYear;
    private static final int[][] LIMITS;
    static final int[][][] CHINESE_DATE_PRECEDENCE;
    private static final int CHINESE_EPOCH_YEAR = -2636;
    private static final com.ibm.icu.util.TimeZone CHINA_ZONE;
    private static final int SYNODIC_GAP = 25;

    // ========== МЕТОДЫ ==========

    public ChineseCalendar() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ChineseCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.util.ChineseCalendar.CHINA_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChineseCalendar(java.util.Date arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ChineseCalendar.<init>, com.ibm.icu.util.ChineseCalendar.setTime
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.util.ChineseCalendar.CHINA_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChineseCalendar(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChineseCalendar(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ChineseCalendar.<init>, com.ibm.icu.util.ChineseCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.util.ChineseCalendar.CHINA_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChineseCalendar(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChineseCalendar(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 44
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ChineseCalendar.<init>, com.ibm.icu.util.ChineseCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.util.ChineseCalendar.CHINA_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChineseCalendar(java.util.Locale arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.ChineseCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.CHINA_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChineseCalendar(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.ChineseCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.util.ChineseCalendar.CHINA_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChineseCalendar(com.ibm.icu.util.TimeZone arg0, java.util.Locale arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.ChineseCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.CHINA_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChineseCalendar(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ChineseCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.CHINA_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ChineseCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.CHINA_ZONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected ChineseCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1, int arg2, com.ibm.icu.util.TimeZone arg3) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.util.Calendar.<init>, com.ibm.icu.impl.CalendarAstronomer.<init>, com.ibm.icu.impl.CalendarCache.<init>, java.lang.System.currentTimeMillis, com.ibm.icu.util.ChineseCalendar.setTimeInMillis
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.astro, com.ibm.icu.util.ChineseCalendar.winterSolsticeCache, com.ibm.icu.util.ChineseCalendar.newYearCache, com.ibm.icu.util.ChineseCalendar.epochYear, com.ibm.icu.util.ChineseCalendar.zoneAstro
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int handleGetLimit(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.LIMITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetExtendedYear() {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.newestStamp, com.ibm.icu.util.ChineseCalendar.getStamp, com.ibm.icu.util.ChineseCalendar.internalGet
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.epochYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetMonthLength(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Числовые константы: 2440588
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.handleComputeMonthStart, com.ibm.icu.util.ChineseCalendar.newMoonNear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected com.ibm.icu.text.DateFormat handleGetDateFormat(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.util.ULocale arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.Calendar.handleGetDateFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected int[][][] getFieldResolutionTable() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.CHINESE_DATE_PRECEDENCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void offsetMonth(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 51
        // Числовые константы: 29.530588853, 0.5, 2440588
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.newMoonNear, com.ibm.icu.util.ChineseCalendar.set, com.ibm.icu.util.ChineseCalendar.complete, com.ibm.icu.util.ChineseCalendar.getActualMaximum и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Числовые константы: 2440588
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.get, com.ibm.icu.util.ChineseCalendar.offsetMonth, com.ibm.icu.util.Calendar.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void roll(int arg0, int arg1) {
        // Байткод инструкций: 99
        // Числовые константы: 2440588, 29.530588853, 0.5
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.get, com.ibm.icu.util.ChineseCalendar.newMoonNear, com.ibm.icu.util.ChineseCalendar.isLeapMonthBetween, com.ibm.icu.util.ChineseCalendar.offsetMonth, com.ibm.icu.util.Calendar.roll и другие...
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.isLeapYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final long daysToMillis(int arg0) {
        // Байткод инструкций: 13
        // Числовые константы: 86400000
        // Вызовы методов: com.ibm.icu.util.TimeZone.getOffset
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.zoneAstro
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private final int millisToDays(long arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 86400000
        // Вызовы методов: com.ibm.icu.util.TimeZone.getOffset, com.ibm.icu.util.ChineseCalendar.floorDivide
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.zoneAstro
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int winterSolstice(int arg0) {
        // Байткод инструкций: 46
        // Числовые константы: 2440588
        // Вызовы методов: com.ibm.icu.impl.CalendarCache.get, com.ibm.icu.util.ChineseCalendar.computeGregorianMonthStart, com.ibm.icu.util.ChineseCalendar.daysToMillis, com.ibm.icu.impl.CalendarAstronomer.setTime, com.ibm.icu.impl.CalendarAstronomer.getSunTime
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.winterSolsticeCache, com.ibm.icu.impl.CalendarCache.EMPTY, com.ibm.icu.util.ChineseCalendar.astro, com.ibm.icu.impl.CalendarAstronomer.WINTER_SOLSTICE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int newMoonNear(int arg0, boolean arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.daysToMillis, com.ibm.icu.impl.CalendarAstronomer.setTime, com.ibm.icu.impl.CalendarAstronomer.getMoonTime, com.ibm.icu.util.ChineseCalendar.millisToDays
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.astro, com.ibm.icu.impl.CalendarAstronomer.NEW_MOON
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int synodicMonthsBetween(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Числовые константы: 29.530588853
        // Вызовы методов: java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int majorSolarTerm(int arg0) {
        // Байткод инструкций: 27
        // Числовые константы: 6.0, 3.141592653589793
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.daysToMillis, com.ibm.icu.impl.CalendarAstronomer.setTime, com.ibm.icu.impl.CalendarAstronomer.getSunLongitude, java.lang.Math.floor
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.astro
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean hasNoMajorSolarTerm(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.majorSolarTerm, com.ibm.icu.util.ChineseCalendar.newMoonNear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isLeapMonthBetween(int arg0, int arg1) {
        // Байткод инструкций: 49
        // Строковые константы: "isLeapMonthBetween(", ", ", "): Invalid parameters"
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.synodicMonthsBetween, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void handleComputeFields(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 2440588
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.getGregorianYear, com.ibm.icu.util.ChineseCalendar.getGregorianMonth, com.ibm.icu.util.ChineseCalendar.computeChineseFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void computeChineseFields(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 200
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.winterSolstice, com.ibm.icu.util.ChineseCalendar.newMoonNear, com.ibm.icu.util.ChineseCalendar.synodicMonthsBetween, com.ibm.icu.util.ChineseCalendar.isLeapMonthBetween, com.ibm.icu.util.ChineseCalendar.hasNoMajorSolarTerm и другие...
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.isLeapYear, com.ibm.icu.util.ChineseCalendar.epochYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int newYear(int arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: com.ibm.icu.impl.CalendarCache.get, com.ibm.icu.util.ChineseCalendar.winterSolstice, com.ibm.icu.util.ChineseCalendar.newMoonNear, com.ibm.icu.util.ChineseCalendar.synodicMonthsBetween, com.ibm.icu.util.ChineseCalendar.hasNoMajorSolarTerm и другие...
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.newYearCache, com.ibm.icu.impl.CalendarCache.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleComputeMonthStart(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 107
        // Числовые константы: 2440588, 2440588
        // Вызовы методов: com.ibm.icu.util.ChineseCalendar.floorDivide, com.ibm.icu.util.ChineseCalendar.newYear, com.ibm.icu.util.ChineseCalendar.newMoonNear, com.ibm.icu.util.ChineseCalendar.internalGet, com.ibm.icu.util.ChineseCalendar.computeGregorianFields и другие...
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.epochYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getType() {
        // Байткод инструкций: 2
        // Строковые константы: "chinese"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean haveDefaultCentury() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 24
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, com.ibm.icu.impl.CalendarAstronomer.<init>, com.ibm.icu.impl.CalendarCache.<init>
        // Доступ к полям: com.ibm.icu.util.ChineseCalendar.epochYear, com.ibm.icu.util.ChineseCalendar.CHINA_ZONE, com.ibm.icu.util.ChineseCalendar.zoneAstro, com.ibm.icu.util.ChineseCalendar.astro, com.ibm.icu.util.ChineseCalendar.winterSolsticeCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

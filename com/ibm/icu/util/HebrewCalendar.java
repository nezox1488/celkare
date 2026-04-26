package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/HebrewCalendar.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class HebrewCalendar extends com.ibm.icu.util.Calendar {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -1952524560588825816;
    public static final int TISHRI = 0;
    public static final int HESHVAN = 1;
    public static final int KISLEV = 2;
    public static final int TEVET = 3;
    public static final int SHEVAT = 4;
    public static final int ADAR_1 = 5;
    public static final int ADAR = 6;
    public static final int NISAN = 7;
    public static final int IYAR = 8;
    public static final int SIVAN = 9;
    public static final int TAMUZ = 10;
    public static final int AV = 11;
    public static final int ELUL = 12;
    private static final int[][] LIMITS;
    private static final int[][] MONTH_LENGTH;
    private static final int[][] MONTH_START;
    private static final int[][] LEAP_MONTH_START;
    private static com.ibm.icu.impl.CalendarCache cache;
    private static final long HOUR_PARTS = 1080;
    private static final long DAY_PARTS = 25920;
    private static final int MONTH_DAYS = 29;
    private static final long MONTH_FRACT = 13753;
    private static final long MONTH_PARTS = 765433;
    private static final long BAHARAD = 12084;

    // ========== МЕТОДЫ ==========

    public HebrewCalendar() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.HebrewCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HebrewCalendar(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.HebrewCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HebrewCalendar(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.HebrewCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HebrewCalendar(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.HebrewCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HebrewCalendar(com.ibm.icu.util.TimeZone arg0, java.util.Locale arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.Calendar.<init>, java.lang.System.currentTimeMillis, com.ibm.icu.util.HebrewCalendar.setTimeInMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HebrewCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.Calendar.<init>, java.lang.System.currentTimeMillis, com.ibm.icu.util.HebrewCalendar.setTimeInMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HebrewCalendar(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.HebrewCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HebrewCalendar(java.util.Date arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.HebrewCalendar.setTime
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HebrewCalendar(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.HebrewCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0, int arg1) {
        // Байткод инструкций: 101
        // Вызовы методов: com.ibm.icu.util.HebrewCalendar.get, com.ibm.icu.util.HebrewCalendar.isLeapYear, com.ibm.icu.util.HebrewCalendar.set, com.ibm.icu.util.HebrewCalendar.pinField, com.ibm.icu.util.Calendar.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void roll(int arg0, int arg1) {
        // Байткод инструкций: 64
        // Вызовы методов: com.ibm.icu.util.HebrewCalendar.get, com.ibm.icu.util.HebrewCalendar.isLeapYear, com.ibm.icu.util.HebrewCalendar.monthsInYear, com.ibm.icu.util.HebrewCalendar.set, com.ibm.icu.util.HebrewCalendar.pinField и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static long startOfYear(int arg0) {
        // Байткод инструкций: 102
        // Числовые константы: 13753, 12084, 25920, 25920, 7 и еще 4
        // Вызовы методов: com.ibm.icu.impl.CalendarCache.get, com.ibm.icu.util.HebrewCalendar.isLeapYear, com.ibm.icu.impl.CalendarCache.put и другие...
        // Доступ к полям: com.ibm.icu.util.HebrewCalendar.cache, com.ibm.icu.impl.CalendarCache.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private final int yearType(int arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Illegal year length ", " in year "
        // Вызовы методов: com.ibm.icu.util.HebrewCalendar.handleGetYearLength, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isLeapYear(int arg0) {
        // Байткод инструкций: 23
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int monthsInYear(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.HebrewCalendar.isLeapYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetLimit(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.util.HebrewCalendar.LIMITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetMonthLength(int arg0, int arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.util.HebrewCalendar.monthsInYear, com.ibm.icu.util.HebrewCalendar.yearType
        // Доступ к полям: com.ibm.icu.util.HebrewCalendar.MONTH_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetYearLength(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.HebrewCalendar.startOfYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void validateField(int arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "MONTH cannot be ADAR_1(5) exce..."
        // Вызовы методов: com.ibm.icu.util.HebrewCalendar.handleGetExtendedYear, com.ibm.icu.util.HebrewCalendar.isLeapYear, com.ibm.icu.util.HebrewCalendar.internalGet, java.lang.IllegalArgumentException.<init>, com.ibm.icu.util.Calendar.validateField
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleComputeFields(int arg0) {
        // Байткод инструкций: 105
        // Числовые константы: 347997, 25920, 765433, 19, 234 и еще 1
        // Вызовы методов: com.ibm.icu.util.HebrewCalendar.startOfYear, com.ibm.icu.util.HebrewCalendar.yearType, com.ibm.icu.util.HebrewCalendar.isLeapYear, com.ibm.icu.util.HebrewCalendar.internalSet и другие...
        // Доступ к полям: com.ibm.icu.util.HebrewCalendar.LEAP_MONTH_START, com.ibm.icu.util.HebrewCalendar.MONTH_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int handleGetExtendedYear() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.util.HebrewCalendar.newerField, com.ibm.icu.util.HebrewCalendar.internalGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleComputeMonthStart(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 60
        // Числовые константы: 347997
        // Вызовы методов: com.ibm.icu.util.HebrewCalendar.monthsInYear, com.ibm.icu.util.HebrewCalendar.startOfYear, com.ibm.icu.util.HebrewCalendar.isLeapYear, com.ibm.icu.util.HebrewCalendar.yearType и другие...
        // Доступ к полям: com.ibm.icu.util.HebrewCalendar.LEAP_MONTH_START, com.ibm.icu.util.HebrewCalendar.MONTH_START
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getType() {
        // Байткод инструкций: 2
        // Строковые константы: "hebrew"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

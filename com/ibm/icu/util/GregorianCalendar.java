package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/GregorianCalendar.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class GregorianCalendar extends com.ibm.icu.util.Calendar {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 9199388694351062137;
    public static final int BC = 0;
    public static final int AD = 1;
    private static final int EPOCH_YEAR = 1970;
    private static final int[][] MONTH_COUNT;
    private static final int[][] LIMITS;
    private long gregorianCutover;
    private transient int cutoverJulianDay;
    private transient int gregorianCutoverYear;
    protected transient boolean isGregorian;
    protected transient boolean invertGregorian;

    // ========== МЕТОДЫ ==========

    protected int handleGetLimit(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.LIMITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public GregorianCalendar() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.GregorianCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GregorianCalendar(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.GregorianCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GregorianCalendar(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GregorianCalendar(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.GregorianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GregorianCalendar(com.ibm.icu.util.TimeZone arg0, java.util.Locale arg1) {
        // Байткод инструкций: 17
        // Числовые константы: -12219292800000, 2299161
        // Вызовы методов: com.ibm.icu.util.Calendar.<init>, java.lang.System.currentTimeMillis, com.ibm.icu.util.GregorianCalendar.setTimeInMillis
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.gregorianCutover, com.ibm.icu.util.GregorianCalendar.cutoverJulianDay, com.ibm.icu.util.GregorianCalendar.gregorianCutoverYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GregorianCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 17
        // Числовые константы: -12219292800000, 2299161
        // Вызовы методов: com.ibm.icu.util.Calendar.<init>, java.lang.System.currentTimeMillis, com.ibm.icu.util.GregorianCalendar.setTimeInMillis
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.gregorianCutover, com.ibm.icu.util.GregorianCalendar.cutoverJulianDay, com.ibm.icu.util.GregorianCalendar.gregorianCutoverYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GregorianCalendar(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 31
        // Числовые константы: -12219292800000, 2299161
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.GregorianCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.util.GregorianCalendar.gregorianCutover, com.ibm.icu.util.GregorianCalendar.cutoverJulianDay, com.ibm.icu.util.GregorianCalendar.gregorianCutoverYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GregorianCalendar(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 39
        // Числовые константы: -12219292800000, 2299161
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.GregorianCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.util.GregorianCalendar.gregorianCutover, com.ibm.icu.util.GregorianCalendar.cutoverJulianDay, com.ibm.icu.util.GregorianCalendar.gregorianCutoverYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public GregorianCalendar(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 43
        // Числовые константы: -12219292800000, 2299161
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.GregorianCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT, com.ibm.icu.util.GregorianCalendar.gregorianCutover, com.ibm.icu.util.GregorianCalendar.cutoverJulianDay, com.ibm.icu.util.GregorianCalendar.gregorianCutoverYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setGregorianChange(java.util.Date arg0) {
        // Байткод инструкций: 53
        // Числовые константы: -184303902528000000, -2147483648, 183882168921600000, 2147483647, 86400000
        // Вызовы методов: java.util.Date.getTime, com.ibm.icu.util.GregorianCalendar.floorDivide, com.ibm.icu.util.GregorianCalendar.getTimeZone, com.ibm.icu.util.GregorianCalendar.<init>, com.ibm.icu.util.GregorianCalendar.setTime и другие...
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.gregorianCutover, com.ibm.icu.util.GregorianCalendar.cutoverJulianDay, com.ibm.icu.util.GregorianCalendar.gregorianCutoverYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.util.Date getGregorianChange() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Date.<init>
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.gregorianCutover
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLeapYear(int arg0) {
        // Байткод инструкций: 33
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.gregorianCutoverYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEquivalentTo(com.ibm.icu.util.Calendar arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.util.Calendar.isEquivalentTo
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.gregorianCutover
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.Calendar.hashCode
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.gregorianCutover
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void roll(int arg0, int arg1) {
        // Байткод инструкций: 115
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.get, com.ibm.icu.util.GregorianCalendar.internalGet, com.ibm.icu.util.GregorianCalendar.handleGetYearLength, com.ibm.icu.util.GregorianCalendar.getFirstDayOfWeek, com.ibm.icu.util.GregorianCalendar.getMinimalDaysInFirstWeek и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getActualMinimum(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.getMinimum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getActualMaximum(int arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.clone, com.ibm.icu.util.Calendar.setLenient, com.ibm.icu.util.Calendar.get, com.ibm.icu.util.Calendar.getTime, com.ibm.icu.util.Calendar.set и другие...
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.LIMITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean inDaylightTime() {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.getTimeZone, com.ibm.icu.util.TimeZone.useDaylightTime, com.ibm.icu.util.GregorianCalendar.complete, com.ibm.icu.util.GregorianCalendar.internalGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int handleGetMonthLength(int arg0, int arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.floorDivide, com.ibm.icu.util.GregorianCalendar.isLeapYear
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.MONTH_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetYearLength(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.isLeapYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void handleComputeFields(int arg0) {
        // Байткод инструкций: 148
        // Числовые константы: 1721424, 4, 1464, 1461, 365 и еще 1
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.getGregorianMonth, com.ibm.icu.util.GregorianCalendar.getGregorianDayOfMonth, com.ibm.icu.util.GregorianCalendar.getGregorianDayOfYear, com.ibm.icu.util.GregorianCalendar.getGregorianYear, com.ibm.icu.util.GregorianCalendar.floorDivide и другие...
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.cutoverJulianDay, com.ibm.icu.util.GregorianCalendar.MONTH_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int handleGetExtendedYear() {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.newerField, com.ibm.icu.util.GregorianCalendar.internalGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleComputeJulianDay(int arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.util.Calendar.handleComputeJulianDay
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.invertGregorian, com.ibm.icu.util.GregorianCalendar.isGregorian, com.ibm.icu.util.GregorianCalendar.cutoverJulianDay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleComputeMonthStart(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 122
        // Числовые константы: 1721423
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.floorDivide и другие...
        // Доступ к полям: com.ibm.icu.util.GregorianCalendar.gregorianCutoverYear, com.ibm.icu.util.GregorianCalendar.isGregorian, com.ibm.icu.util.GregorianCalendar.invertGregorian, com.ibm.icu.util.GregorianCalendar.MONTH_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getType() {
        // Байткод инструкций: 2
        // Строковые константы: "gregorian"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/Grego.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class Grego {

    // ========== ПОЛЯ ==========
    public static final long MIN_MILLIS = -184303902528000000;
    public static final long MAX_MILLIS = 183882168921600000;
    public static final int MILLIS_PER_SECOND = 1000;
    public static final int MILLIS_PER_MINUTE = 60000;
    public static final int MILLIS_PER_HOUR = 3600000;
    public static final int MILLIS_PER_DAY = 86400000;
    private static final int JULIAN_1_CE = 1721426;
    private static final int JULIAN_1970_CE = 2440588;
    private static final int[] MONTH_LENGTH;
    private static final int[] DAYS_BEFORE;

    // ========== МЕТОДЫ ==========

    public Grego() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static final boolean isLeapYear(int arg0) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static final int monthLength(int arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.Grego.isLeapYear
        // Доступ к полям: com.ibm.icu.impl.Grego.MONTH_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int previousMonthLength(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.Grego.monthLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long fieldsToDay(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 49
        // Числовые константы: 4, 1721423, 400, 100, 2 и еще 1
        // Вызовы методов: com.ibm.icu.impl.Grego.floorDivide, com.ibm.icu.impl.Grego.isLeapYear
        // Доступ к полям: com.ibm.icu.impl.Grego.DAYS_BEFORE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int dayOfWeek(long arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 5, 7
        // Вызовы методов: com.ibm.icu.impl.Grego.floorDivide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int[] dayToFields(long arg0, int[] arg1) {
        // Байткод инструкций: 165
        // Числовые константы: 719162, 146097, 36524, 1461, 365 и еще 7
        // Вызовы методов: com.ibm.icu.impl.Grego.floorDivide, com.ibm.icu.impl.Grego.isLeapYear и другие...
        // Доступ к полям: com.ibm.icu.impl.Grego.DAYS_BEFORE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] timeToFields(long arg0, int[] arg1) {
        // Байткод инструкций: 32
        // Числовые константы: 86400000
        // Вызовы методов: com.ibm.icu.impl.Grego.floorDivide, com.ibm.icu.impl.Grego.dayToFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long floorDivide(long arg0, long arg1) {
        // Байткод инструкций: 18
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long floorDivide(long arg0, long arg1, long[] arg2) {
        // Байткод инструкций: 33
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int getDayOfWeekInMonth(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.impl.Grego.monthLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String timeToString(long arg0) {
        // Байткод инструкций: 82
        // Строковые константы: "%04d-%02d-%02dT%02d:%02d:%02d...."
        // Числовые константы: 3600000, 3600000, 60000, 60000
        // Вызовы методов: com.ibm.icu.impl.Grego.timeToFields, java.lang.Integer.valueOf, java.lang.String.format и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/IndianCalendar.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class IndianCalendar extends com.ibm.icu.util.Calendar {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 3617859668165014834;
    public static final int CHAITRA = 0;
    public static final int VAISAKHA = 1;
    public static final int JYAISTHA = 2;
    public static final int ASADHA = 3;
    public static final int SRAVANA = 4;
    public static final int BHADRA = 5;
    public static final int ASVINA = 6;
    public static final int KARTIKA = 7;
    public static final int AGRAHAYANA = 8;
    public static final int PAUSA = 9;
    public static final int MAGHA = 10;
    public static final int PHALGUNA = 11;
    public static final int IE = 0;
    private static final int INDIAN_ERA_START = 78;
    private static final int INDIAN_YEAR_START = 80;
    private static final int[][] LIMITS;

    // ========== МЕТОДЫ ==========

    public IndianCalendar() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.IndianCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IndianCalendar(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.IndianCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IndianCalendar(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.IndianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IndianCalendar(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.IndianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IndianCalendar(com.ibm.icu.util.TimeZone arg0, java.util.Locale arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.Calendar.<init>, java.lang.System.currentTimeMillis, com.ibm.icu.util.IndianCalendar.setTimeInMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IndianCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.Calendar.<init>, java.lang.System.currentTimeMillis, com.ibm.icu.util.IndianCalendar.setTimeInMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IndianCalendar(java.util.Date arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.IndianCalendar.setTime
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IndianCalendar(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.IndianCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IndianCalendar(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.IndianCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int handleGetExtendedYear() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.util.IndianCalendar.newerField, com.ibm.icu.util.IndianCalendar.internalGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetYearLength(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.Calendar.handleGetYearLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetMonthLength(int arg0, int arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: com.ibm.icu.util.IndianCalendar.floorDivide, com.ibm.icu.util.IndianCalendar.isGregorianLeap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void handleComputeFields(int arg0) {
        // Байткод инструкций: 138
        // Вызовы методов: com.ibm.icu.util.IndianCalendar.jdToGregorian, com.ibm.icu.util.IndianCalendar.gregorianToJD, com.ibm.icu.util.IndianCalendar.isGregorianLeap, com.ibm.icu.util.IndianCalendar.internalSet и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int handleGetLimit(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.util.IndianCalendar.LIMITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleComputeMonthStart(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: com.ibm.icu.util.IndianCalendar.IndianToJD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static double IndianToJD(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 81
        // Вызовы методов: com.ibm.icu.util.IndianCalendar.isGregorianLeap, com.ibm.icu.util.IndianCalendar.gregorianToJD, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static double gregorianToJD(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 54
        // Числовые константы: 1721425.5
        // Вызовы методов: com.ibm.icu.util.IndianCalendar.isGregorianLeap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static int[] jdToGregorian(double arg0) {
        // Байткод инструкций: 136
        // Числовые константы: 1721425.5, 0.5, 0.5, 146097.0, 146097.0 и еще 13
        // Вызовы методов: java.lang.Math.floor, com.ibm.icu.util.IndianCalendar.gregorianToJD, com.ibm.icu.util.IndianCalendar.isGregorianLeap и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isGregorianLeap(int arg0) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getType() {
        // Байткод инструкций: 2
        // Строковые константы: "indian"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

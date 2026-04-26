package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/PersianCalendar.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PersianCalendar extends com.ibm.icu.util.Calendar {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6727306982975111643;
    private static final int[][] MONTH_COUNT;
    private static final int PERSIAN_EPOCH = 1948320;
    private static final int[][] LIMITS;

    // ========== МЕТОДЫ ==========

    public PersianCalendar() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.PersianCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PersianCalendar(com.ibm.icu.util.TimeZone arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.PersianCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PersianCalendar(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.PersianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PersianCalendar(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.PersianCalendar.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PersianCalendar(com.ibm.icu.util.TimeZone arg0, java.util.Locale arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.Calendar.<init>, java.lang.System.currentTimeMillis, com.ibm.icu.util.PersianCalendar.setTimeInMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PersianCalendar(com.ibm.icu.util.TimeZone arg0, com.ibm.icu.util.ULocale arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.util.Calendar.<init>, java.lang.System.currentTimeMillis, com.ibm.icu.util.PersianCalendar.setTimeInMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PersianCalendar(java.util.Date arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.PersianCalendar.setTime
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PersianCalendar(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.PersianCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PersianCalendar(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 30
        // Вызовы методов: com.ibm.icu.util.TimeZone.getDefault, com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Calendar.<init>, com.ibm.icu.util.PersianCalendar.set
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int handleGetLimit(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.util.PersianCalendar.LIMITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static final boolean isLeapYear(int arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.util.PersianCalendar.floorDivide
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int handleGetMonthLength(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.util.PersianCalendar.floorDivide, com.ibm.icu.util.PersianCalendar.isLeapYear
        // Доступ к полям: com.ibm.icu.util.PersianCalendar.MONTH_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetYearLength(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.util.PersianCalendar.isLeapYear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleComputeMonthStart(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 50
        // Числовые константы: 1948319
        // Вызовы методов: com.ibm.icu.util.PersianCalendar.floorDivide
        // Доступ к полям: com.ibm.icu.util.PersianCalendar.MONTH_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int handleGetExtendedYear() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.util.PersianCalendar.newerField, com.ibm.icu.util.PersianCalendar.internalGet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void handleComputeFields(int arg0) {
        // Байткод инструкций: 89
        // Числовые константы: 1948320, 33, 3, 12053, 365 и еще 3
        // Вызовы методов: com.ibm.icu.util.PersianCalendar.floorDivide, com.ibm.icu.util.PersianCalendar.internalSet и другие...
        // Доступ к полям: com.ibm.icu.util.PersianCalendar.MONTH_COUNT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getType() {
        // Байткод инструкций: 2
        // Строковые константы: "persian"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

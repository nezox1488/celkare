package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/SimpleDateRule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SimpleDateRule implements com.ibm.icu.util.DateRule {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.util.Calendar calendar;
    private int month;
    private int dayOfMonth;
    private int dayOfWeek;

    // ========== МЕТОДЫ ==========

    public SimpleDateRule(int arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.GregorianCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.SimpleDateRule.calendar, com.ibm.icu.util.SimpleDateRule.month, com.ibm.icu.util.SimpleDateRule.dayOfMonth, com.ibm.icu.util.SimpleDateRule.dayOfWeek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SimpleDateRule(int arg0, int arg1, com.ibm.icu.util.Calendar arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.GregorianCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.SimpleDateRule.calendar, com.ibm.icu.util.SimpleDateRule.month, com.ibm.icu.util.SimpleDateRule.dayOfMonth, com.ibm.icu.util.SimpleDateRule.dayOfWeek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleDateRule(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.GregorianCalendar.<init>
        // Доступ к полям: com.ibm.icu.util.SimpleDateRule.calendar, com.ibm.icu.util.SimpleDateRule.month, com.ibm.icu.util.SimpleDateRule.dayOfMonth, com.ibm.icu.util.SimpleDateRule.dayOfWeek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date firstAfter(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.SimpleDateRule.doFirstBetween
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date firstBetween(java.util.Date arg0, java.util.Date arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.SimpleDateRule.doFirstBetween
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOn(java.util.Date arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: com.ibm.icu.util.Calendar.setTime, com.ibm.icu.util.Calendar.get, com.ibm.icu.util.SimpleDateRule.computeInYear
        // Доступ к полям: com.ibm.icu.util.SimpleDateRule.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBetween(java.util.Date arg0, java.util.Date arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.SimpleDateRule.firstBetween
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.Date doFirstBetween(java.util.Date arg0, java.util.Date arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: com.ibm.icu.util.Calendar.setTime, com.ibm.icu.util.Calendar.get, com.ibm.icu.util.SimpleDateRule.computeInYear, java.util.Date.before, java.util.Date.after и другие...
        // Доступ к полям: com.ibm.icu.util.SimpleDateRule.calendar, com.ibm.icu.util.SimpleDateRule.month
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Date computeInYear(int arg0, com.ibm.icu.util.Calendar arg1) {
        // Байткод инструкций: 83
        // Вызовы методов: com.ibm.icu.util.Calendar.clear, com.ibm.icu.util.Calendar.getMaximum, com.ibm.icu.util.Calendar.set, com.ibm.icu.util.Calendar.getTime, com.ibm.icu.util.Calendar.setTime и другие...
        // Доступ к полям: com.ibm.icu.util.SimpleDateRule.month, com.ibm.icu.util.SimpleDateRule.dayOfMonth, com.ibm.icu.util.SimpleDateRule.dayOfWeek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

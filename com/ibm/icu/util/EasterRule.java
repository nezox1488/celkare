package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/EasterRule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class EasterRule implements com.ibm.icu.util.DateRule {

    // ========== ПОЛЯ ==========
    private int daysAfterEaster;
    private com.ibm.icu.util.GregorianCalendar calendar;

    // ========== МЕТОДЫ ==========

    public EasterRule(int arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Числовые константы: 9223372036854775807
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.GregorianCalendar.<init>, java.util.Date.<init>, com.ibm.icu.util.GregorianCalendar.setGregorianChange
        // Доступ к полям: com.ibm.icu.util.EasterRule.calendar, com.ibm.icu.util.EasterRule.daysAfterEaster
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date firstAfter(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.EasterRule.doFirstBetween
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date firstBetween(java.util.Date arg0, java.util.Date arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.EasterRule.doFirstBetween
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOn(java.util.Date arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.setTime, com.ibm.icu.util.GregorianCalendar.get, com.ibm.icu.util.GregorianCalendar.getTime, com.ibm.icu.util.EasterRule.computeInYear
        // Доступ к полям: com.ibm.icu.util.EasterRule.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBetween(java.util.Date arg0, java.util.Date arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.EasterRule.firstBetween
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.util.Date doFirstBetween(java.util.Date arg0, java.util.Date arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: com.ibm.icu.util.EasterRule.computeInYear, java.util.Date.before, com.ibm.icu.util.GregorianCalendar.setTime, com.ibm.icu.util.GregorianCalendar.get, com.ibm.icu.util.GregorianCalendar.add и другие...
        // Доступ к полям: com.ibm.icu.util.EasterRule.calendar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.Date computeInYear(java.util.Date arg0, com.ibm.icu.util.GregorianCalendar arg1) {
        // Байткод инструкций: 184
        // Вызовы методов: com.ibm.icu.util.GregorianCalendar.setTime, com.ibm.icu.util.GregorianCalendar.get, com.ibm.icu.util.GregorianCalendar.getTime, com.ibm.icu.util.GregorianCalendar.getGregorianChange, java.util.Date.after и другие...
        // Доступ к полям: com.ibm.icu.util.EasterRule.calendar, com.ibm.icu.util.EasterRule.daysAfterEaster
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

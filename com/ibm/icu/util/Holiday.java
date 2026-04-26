package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/Holiday.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class Holiday implements com.ibm.icu.util.DateRule {

    // ========== ПОЛЯ ==========
    private java.lang.String name;
    private com.ibm.icu.util.DateRule rule;
    private static com.ibm.icu.util.Holiday[] noHolidays;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.util.Holiday[] getHolidays() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Holiday.getHolidays
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.Holiday[] getHolidays(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Holiday.getHolidays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.Holiday[] getHolidays(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "com.ibm.icu.impl.data.HolidayB...", "holidays"
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, java.util.ResourceBundle.getObject
        // Доступ к полям: com.ibm.icu.util.Holiday.noHolidays
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date firstAfter(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.DateRule.firstAfter
        // Доступ к полям: com.ibm.icu.util.Holiday.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date firstBetween(java.util.Date arg0, java.util.Date arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.DateRule.firstBetween
        // Доступ к полям: com.ibm.icu.util.Holiday.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOn(java.util.Date arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.DateRule.isOn
        // Доступ к полям: com.ibm.icu.util.Holiday.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBetween(java.util.Date arg0, java.util.Date arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.DateRule.isBetween
        // Доступ к полям: com.ibm.icu.util.Holiday.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected Holiday(java.lang.String arg0, com.ibm.icu.util.DateRule arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.Holiday.name, com.ibm.icu.util.Holiday.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getDisplayName() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.util.Holiday.getDisplayName
        // Доступ к полям: com.ibm.icu.util.ULocale$Category.DISPLAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName(java.util.Locale arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.util.Holiday.getDisplayName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDisplayName(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "com.ibm.icu.impl.data.HolidayB..."
        // Вызовы методов: com.ibm.icu.util.UResourceBundle.getBundleInstance, java.util.ResourceBundle.getString
        // Доступ к полям: com.ibm.icu.util.Holiday.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.DateRule getRule() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.Holiday.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setRule(com.ibm.icu.util.DateRule arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.util.Holiday.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

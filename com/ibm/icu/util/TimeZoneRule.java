package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/TimeZoneRule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class TimeZoneRule implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 6374143828553768100;
    private final java.lang.String name;
    private final int rawOffset;
    private final int dstSavings;

    // ========== МЕТОДЫ ==========

    public TimeZoneRule(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.TimeZoneRule.name, com.ibm.icu.util.TimeZoneRule.rawOffset, com.ibm.icu.util.TimeZoneRule.dstSavings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.TimeZoneRule.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRawOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.TimeZoneRule.rawOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getDSTSavings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.util.TimeZoneRule.dstSavings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEquivalentTo(com.ibm.icu.util.TimeZoneRule arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: com.ibm.icu.util.TimeZoneRule.rawOffset, com.ibm.icu.util.TimeZoneRule.dstSavings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract java.util.Date getFirstStart(int arg0, int arg1);

    public abstract java.util.Date getFinalStart(int arg0, int arg1);

    public abstract java.util.Date getNextStart(long arg0, int arg1, int arg2, boolean arg3);

    public abstract java.util.Date getPreviousStart(long arg0, int arg1, int arg2, boolean arg3);

    public abstract boolean isTransitionRule();

    public java.lang.String toString() {
        // Байткод инструкций: 43
        // Строковые константы: "name=", ", stdOffset=", ", dstSaving="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.util.TimeZoneRule.name, com.ibm.icu.util.TimeZoneRule.rawOffset, com.ibm.icu.util.TimeZoneRule.dstSavings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

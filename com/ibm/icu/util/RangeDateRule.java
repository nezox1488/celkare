package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/RangeDateRule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RangeDateRule implements com.ibm.icu.util.DateRule {

    // ========== ПОЛЯ ==========
    java.util.List ranges;

    // ========== МЕТОДЫ ==========

    public RangeDateRule() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.util.RangeDateRule.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(com.ibm.icu.util.DateRule arg0) {
        // Байткод инструкций: 8
        // Числовые константы: -9223372036854775808
        // Вызовы методов: java.util.Date.<init>, com.ibm.icu.util.RangeDateRule.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.util.Date arg0, com.ibm.icu.util.DateRule arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.Range.<init>, java.util.List.add
        // Доступ к полям: com.ibm.icu.util.RangeDateRule.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Date firstAfter(java.util.Date arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: com.ibm.icu.util.RangeDateRule.startIndex, java.util.List.size, com.ibm.icu.util.RangeDateRule.rangeAt, com.ibm.icu.util.DateRule.firstBetween, com.ibm.icu.util.DateRule.firstAfter
        // Доступ к полям: com.ibm.icu.util.RangeDateRule.ranges, com.ibm.icu.util.Range.rule, com.ibm.icu.util.Range.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Date firstBetween(java.util.Date arg0, java.util.Date arg1) {
        // Байткод инструкций: 63
        // Вызовы методов: com.ibm.icu.util.RangeDateRule.firstAfter, com.ibm.icu.util.RangeDateRule.startIndex, com.ibm.icu.util.RangeDateRule.rangeAt, java.util.Date.after, com.ibm.icu.util.DateRule.firstBetween и другие...
        // Доступ к полям: com.ibm.icu.util.Range.start, com.ibm.icu.util.Range.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOn(java.util.Date arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.util.RangeDateRule.startIndex, com.ibm.icu.util.RangeDateRule.rangeAt, com.ibm.icu.util.DateRule.isOn
        // Доступ к полям: com.ibm.icu.util.Range.rule
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isBetween(java.util.Date arg0, java.util.Date arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.util.RangeDateRule.firstBetween
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int startIndex(java.util.Date arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.List.size, java.util.List.get, java.util.Date.before
        // Доступ к полям: com.ibm.icu.util.RangeDateRule.ranges, com.ibm.icu.util.Range.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private com.ibm.icu.util.Range rangeAt(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.List.size, java.util.List.get
        // Доступ к полям: com.ibm.icu.util.RangeDateRule.ranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

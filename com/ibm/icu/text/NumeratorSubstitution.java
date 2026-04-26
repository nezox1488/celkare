package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/NumeratorSubstitution.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class NumeratorSubstitution extends com.ibm.icu.text.NFSubstitution {

    // ========== ПОЛЯ ==========
    private final double denominator;
    private final boolean withZeros;

    // ========== МЕТОДЫ ==========

    NumeratorSubstitution(int arg0, double arg1, com.ibm.icu.text.NFRuleSet arg2, java.lang.String arg3) {
        // Байткод инструкций: 15
        // Строковые константы: "<<"
        // Вызовы методов: com.ibm.icu.text.NumeratorSubstitution.fixdesc, com.ibm.icu.text.NFSubstitution.<init>, java.lang.String.endsWith
        // Доступ к полям: com.ibm.icu.text.NumeratorSubstitution.denominator, com.ibm.icu.text.NumeratorSubstitution.withZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.String fixdesc(java.lang.String arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "<<"
        // Вызовы методов: java.lang.String.endsWith, java.lang.String.length, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.equals
        // Доступ к полям: com.ibm.icu.text.NumeratorSubstitution.denominator, com.ibm.icu.text.NumeratorSubstitution.withZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void doSubstitution(double arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 104
        // Числовые константы: 10
        // Вызовы методов: com.ibm.icu.text.NumeratorSubstitution.transformNumber, java.lang.StringBuilder.length, java.lang.StringBuilder.insert, com.ibm.icu.text.NFRuleSet.format, java.lang.Math.floor и другие...
        // Доступ к полям: com.ibm.icu.text.NumeratorSubstitution.withZeros, com.ibm.icu.text.NumeratorSubstitution.ruleSet, com.ibm.icu.text.NumeratorSubstitution.denominator, com.ibm.icu.text.NumeratorSubstitution.pos, com.ibm.icu.text.NumeratorSubstitution.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long transformNumber(long arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Math.round
        // Доступ к полям: com.ibm.icu.text.NumeratorSubstitution.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double transformNumber(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Math.round
        // Доступ к полям: com.ibm.icu.text.NumeratorSubstitution.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Number doParse(java.lang.String arg0, java.text.ParsePosition arg1, double arg2, double arg3, boolean arg4, int arg5) {
        // Байткод инструкций: 135
        // Числовые константы: 10, 10
        // Вызовы методов: java.text.ParsePosition.<init>, java.lang.String.length, java.text.ParsePosition.getIndex, java.text.ParsePosition.setIndex, com.ibm.icu.text.NFRuleSet.parse и другие...
        // Доступ к полям: com.ibm.icu.text.NumeratorSubstitution.withZeros, com.ibm.icu.text.NumeratorSubstitution.ruleSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double composeRuleValue(double arg0, double arg1) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double calcUpperBound(double arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NumeratorSubstitution.denominator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    char tokenChar() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

}

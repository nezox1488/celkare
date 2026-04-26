package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/FractionalPartSubstitution.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class FractionalPartSubstitution extends com.ibm.icu.text.NFSubstitution {

    // ========== ПОЛЯ ==========
    private final boolean byDigits;
    private final boolean useSpaces;

    // ========== МЕТОДЫ ==========

    FractionalPartSubstitution(int arg0, com.ibm.icu.text.NFRuleSet arg1, java.lang.String arg2) {
        // Байткод инструкций: 45
        // Строковые константы: ">>", ">>>", ">>>"
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.<init>, java.lang.String.equals, com.ibm.icu.text.NFRuleSet.makeIntoFractionRuleSet
        // Доступ к полям: com.ibm.icu.text.FractionalPartSubstitution.ruleSet, com.ibm.icu.text.FractionalPartSubstitution.byDigits, com.ibm.icu.text.FractionalPartSubstitution.useSpaces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void doSubstitution(double arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 61
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.doSubstitution, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.roundToInfinity, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.getLowerDisplayMagnitude, java.lang.StringBuilder.insert и другие...
        // Доступ к полям: com.ibm.icu.text.FractionalPartSubstitution.byDigits, com.ibm.icu.text.FractionalPartSubstitution.useSpaces, com.ibm.icu.text.FractionalPartSubstitution.pos, com.ibm.icu.text.FractionalPartSubstitution.ruleSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long transformNumber(long arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double transformNumber(double arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Math.floor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Number doParse(java.lang.String arg0, java.text.ParsePosition arg1, double arg2, double arg3, boolean arg4, int arg5) {
        // Байткод инструкций: 124
        // Числовые константы: 10.0
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.doParse, java.text.ParsePosition.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.<init>, java.lang.String.length, java.text.ParsePosition.getIndex и другие...
        // Доступ к полям: com.ibm.icu.text.FractionalPartSubstitution.byDigits, com.ibm.icu.text.FractionalPartSubstitution.ruleSet, com.ibm.icu.text.NFRuleSet.owner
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
        // Байткод инструкций: 2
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

package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/MultiplierSubstitution.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class MultiplierSubstitution extends com.ibm.icu.text.NFSubstitution {

    // ========== ПОЛЯ ==========
    long divisor;

    // ========== МЕТОДЫ ==========

    MultiplierSubstitution(int arg0, com.ibm.icu.text.NFRule arg1, com.ibm.icu.text.NFRuleSet arg2, java.lang.String arg3) {
        // Байткод инструкций: 37
        // Строковые константы: "Substitution with divisor 0 ", " | "
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.<init>, com.ibm.icu.text.NFRule.getDivisor, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.substring
        // Доступ к полям: com.ibm.icu.text.MultiplierSubstitution.divisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDivisor(int arg0, short arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "Substitution with divisor 0"
        // Вызовы методов: com.ibm.icu.text.NFRule.power, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.ibm.icu.text.MultiplierSubstitution.divisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.equals
        // Доступ к полям: com.ibm.icu.text.MultiplierSubstitution.divisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long transformNumber(long arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Math.floor
        // Доступ к полям: com.ibm.icu.text.MultiplierSubstitution.divisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double transformNumber(double arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Math.floor
        // Доступ к полям: com.ibm.icu.text.MultiplierSubstitution.ruleSet, com.ibm.icu.text.MultiplierSubstitution.divisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double composeRuleValue(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.text.MultiplierSubstitution.divisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double calcUpperBound(double arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.MultiplierSubstitution.divisor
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

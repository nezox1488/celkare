package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/ModulusSubstitution.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class ModulusSubstitution extends com.ibm.icu.text.NFSubstitution {

    // ========== ПОЛЯ ==========
    long divisor;
    private final com.ibm.icu.text.NFRule ruleToUse;

    // ========== МЕТОДЫ ==========

    ModulusSubstitution(int arg0, com.ibm.icu.text.NFRule arg1, com.ibm.icu.text.NFRule arg2, com.ibm.icu.text.NFRuleSet arg3, java.lang.String arg4) {
        // Байткод инструкций: 55
        // Строковые константы: "Substitution with bad divisor ...", ") ", " | " и еще 1
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.<init>, com.ibm.icu.text.NFRule.getDivisor, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.substring и другие...
        // Доступ к полям: com.ibm.icu.text.ModulusSubstitution.divisor, com.ibm.icu.text.ModulusSubstitution.ruleToUse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDivisor(int arg0, short arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "Substitution with bad divisor"
        // Вызовы методов: com.ibm.icu.text.NFRule.power, java.lang.IllegalStateException.<init>
        // Доступ к полям: com.ibm.icu.text.ModulusSubstitution.divisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.equals
        // Доступ к полям: com.ibm.icu.text.ModulusSubstitution.divisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void doSubstitution(long arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.doSubstitution, com.ibm.icu.text.ModulusSubstitution.transformNumber, com.ibm.icu.text.NFRule.doFormat
        // Доступ к полям: com.ibm.icu.text.ModulusSubstitution.ruleToUse, com.ibm.icu.text.ModulusSubstitution.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void doSubstitution(double arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.doSubstitution, com.ibm.icu.text.ModulusSubstitution.transformNumber, com.ibm.icu.text.NFRule.doFormat
        // Доступ к полям: com.ibm.icu.text.ModulusSubstitution.ruleToUse, com.ibm.icu.text.ModulusSubstitution.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long transformNumber(long arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.ModulusSubstitution.divisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public double transformNumber(double arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Math.floor
        // Доступ к полям: com.ibm.icu.text.ModulusSubstitution.divisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.Number doParse(java.lang.String arg0, java.text.ParsePosition arg1, double arg2, double arg3, boolean arg4, int arg5) {
        // Байткод инструкций: 52
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.doParse, com.ibm.icu.text.NFRule.doParse, java.text.ParsePosition.getIndex, java.lang.Number.doubleValue, com.ibm.icu.text.ModulusSubstitution.composeRuleValue и другие...
        // Доступ к полям: com.ibm.icu.text.ModulusSubstitution.ruleToUse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double composeRuleValue(double arg0, double arg1) {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.text.ModulusSubstitution.divisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double calcUpperBound(double arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.ModulusSubstitution.divisor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean isModulusSubstitution() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    char tokenChar() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

}

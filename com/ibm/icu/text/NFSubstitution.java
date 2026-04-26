package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/NFSubstitution.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class NFSubstitution {

    // ========== ПОЛЯ ==========
    final int pos;
    final com.ibm.icu.text.NFRuleSet ruleSet;
    final com.ibm.icu.text.DecimalFormat numberFormat;
    private static final long MAX_INT64_IN_DOUBLE = 9007199254740991;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.NFSubstitution makeSubstitution(int arg0, com.ibm.icu.text.NFRule arg1, com.ibm.icu.text.NFRule arg2, com.ibm.icu.text.NFRuleSet arg3, com.ibm.icu.text.RuleBasedNumberFormat arg4, java.lang.String arg5) {
        // Байткод инструкций: 139
        // Строковые константы: "<< not allowed in negative-num...", ">> not allowed in fraction rul...", "Illegal substitution character"
        // Числовые константы: -1, -2, -3, -4, -1 и еще 3
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.ibm.icu.text.NFRule.getBaseValue, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.IntegralPartSubstitution.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    NFSubstitution(int arg0, com.ibm.icu.text.NFRuleSet arg1, java.lang.String arg2) {
        // Байткод инструкций: 111
        // Строковые константы: "Illegal substitution syntax", "Illegal substitution syntax"
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.length, java.lang.String.charAt, java.lang.String.substring, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.NFSubstitution.pos, com.ibm.icu.text.NFSubstitution.ruleSet, com.ibm.icu.text.NFSubstitution.numberFormat, com.ibm.icu.text.NFRuleSet.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDivisor(int arg0, short arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.Object.getClass, com.ibm.icu.text.DecimalFormat.equals и другие...
        // Доступ к полям: com.ibm.icu.text.NFSubstitution.pos, com.ibm.icu.text.NFSubstitution.ruleSet, com.ibm.icu.text.NFSubstitution.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Строковые константы: "hashCode not designed"
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.NFSubstitution.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.NFSubstitution.tokenChar, java.lang.StringBuilder.append, com.ibm.icu.text.NFRuleSet.getName, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.NFSubstitution.ruleSet, com.ibm.icu.text.NFSubstitution.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void doSubstitution(long arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 66
        // Числовые константы: 9007199254740991
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.transformNumber, com.ibm.icu.text.NFRuleSet.format, com.ibm.icu.text.DecimalFormat.getMaximumFractionDigits, java.lang.Math.floor, com.ibm.icu.text.DecimalFormat.format и другие...
        // Доступ к полям: com.ibm.icu.text.NFSubstitution.ruleSet, com.ibm.icu.text.NFSubstitution.pos, com.ibm.icu.text.NFSubstitution.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void doSubstitution(double arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 72
        // Числовые константы: Infinity
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.transformNumber, java.lang.Double.isInfinite, com.ibm.icu.text.NFRuleSet.findRule, com.ibm.icu.text.NFRule.doFormat, java.lang.Math.floor и другие...
        // Доступ к полям: com.ibm.icu.text.NFSubstitution.ruleSet, com.ibm.icu.text.NFSubstitution.pos, com.ibm.icu.text.NFSubstitution.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract long transformNumber(long arg0);

    public abstract double transformNumber(double arg0);

    public java.lang.Number doParse(java.lang.String arg0, java.text.ParsePosition arg1, double arg2, double arg3, boolean arg4, int arg5) {
        // Байткод инструкций: 71
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.calcUpperBound, com.ibm.icu.text.NFRuleSet.parse, com.ibm.icu.text.NFRuleSet.isFractionSet, java.text.ParsePosition.getIndex, com.ibm.icu.text.RuleBasedNumberFormat.getDecimalFormat и другие...
        // Доступ к полям: com.ibm.icu.text.NFSubstitution.ruleSet, com.ibm.icu.text.NFRuleSet.owner, com.ibm.icu.text.NFSubstitution.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract double composeRuleValue(double arg0, double arg1);

    public abstract double calcUpperBound(double arg0);

    public final int getPos() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NFSubstitution.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    abstract char tokenChar();

    public boolean isModulusSubstitution() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDecimalFormatSymbols(com.ibm.icu.text.DecimalFormatSymbols arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.DecimalFormat.setDecimalFormatSymbols
        // Доступ к полям: com.ibm.icu.text.NFSubstitution.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

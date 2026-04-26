package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/PluralRules$RangeConstraint.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class PluralRules$RangeConstraint implements com.ibm.icu.text.PluralRules$Constraint, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private final int mod;
    private final boolean inRange;
    private final boolean integersOnly;
    private final double lowerBound;
    private final double upperBound;
    private final long[] range_list;
    private final com.ibm.icu.text.PluralRules$Operand operand;

    // ========== МЕТОДЫ ==========

    PluralRules$RangeConstraint(int arg0, boolean arg1, com.ibm.icu.text.PluralRules$Operand arg2, boolean arg3, double arg4, double arg5, long[] arg6) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.PluralRules$RangeConstraint.mod, com.ibm.icu.text.PluralRules$RangeConstraint.inRange, com.ibm.icu.text.PluralRules$RangeConstraint.integersOnly, com.ibm.icu.text.PluralRules$RangeConstraint.lowerBound, com.ibm.icu.text.PluralRules$RangeConstraint.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFulfilled(com.ibm.icu.text.PluralRules$IFixedDecimal arg0) {
        // Байткод инструкций: 118
        // Вызовы методов: com.ibm.icu.text.PluralRules$IFixedDecimal.getPluralOperand и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRules$RangeConstraint.operand, com.ibm.icu.text.PluralRules$RangeConstraint.integersOnly, com.ibm.icu.text.PluralRules$Operand.j, com.ibm.icu.text.PluralRules$Operand.v, com.ibm.icu.text.PluralRules$RangeConstraint.inRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLimited(com.ibm.icu.text.PluralRules$SampleType arg0) {
        // Байткод инструкций: 115
        // Вызовы методов: com.ibm.icu.text.PluralRules$SampleType.ordinal и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRules$RangeConstraint.lowerBound, com.ibm.icu.text.PluralRules$RangeConstraint.upperBound, com.ibm.icu.text.PluralRules$RangeConstraint.operand, com.ibm.icu.text.PluralRules$Operand.v, com.ibm.icu.text.PluralRules$Operand.w
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 114
        // Строковые константы: " % ", " = ", " != " и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.PluralRules.access$500, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.PluralRules$RangeConstraint.operand, com.ibm.icu.text.PluralRules$RangeConstraint.mod, com.ibm.icu.text.PluralRules$RangeConstraint.lowerBound, com.ibm.icu.text.PluralRules$RangeConstraint.upperBound, com.ibm.icu.text.PluralRules$RangeConstraint.inRange
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

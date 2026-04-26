package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/PluralRules$Rule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class PluralRules$Rule implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private final java.lang.String keyword;
    private final com.ibm.icu.text.PluralRules$Constraint constraint;
    private final com.ibm.icu.text.PluralRules$FixedDecimalSamples integerSamples;
    private final com.ibm.icu.text.PluralRules$FixedDecimalSamples decimalSamples;

    // ========== МЕТОДЫ ==========

    public PluralRules$Rule(java.lang.String arg0, com.ibm.icu.text.PluralRules$Constraint arg1, com.ibm.icu.text.PluralRules$FixedDecimalSamples arg2, com.ibm.icu.text.PluralRules$FixedDecimalSamples arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.PluralRules$Rule.keyword, com.ibm.icu.text.PluralRules$Rule.constraint, com.ibm.icu.text.PluralRules$Rule.integerSamples, com.ibm.icu.text.PluralRules$Rule.decimalSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.PluralRules$Rule and(com.ibm.icu.text.PluralRules$Constraint arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.PluralRules$AndConstraint.<init>, com.ibm.icu.text.PluralRules$Rule.<init>
        // Доступ к полям: com.ibm.icu.text.PluralRules$Rule.keyword, com.ibm.icu.text.PluralRules$Rule.constraint, com.ibm.icu.text.PluralRules$Rule.integerSamples, com.ibm.icu.text.PluralRules$Rule.decimalSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.PluralRules$Rule method4(com.ibm.icu.text.PluralRules$Constraint arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.PluralRules$OrConstraint.<init>, com.ibm.icu.text.PluralRules$Rule.<init>
        // Доступ к полям: com.ibm.icu.text.PluralRules$Rule.keyword, com.ibm.icu.text.PluralRules$Rule.constraint, com.ibm.icu.text.PluralRules$Rule.integerSamples, com.ibm.icu.text.PluralRules$Rule.decimalSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getKeyword() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$Rule.keyword
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean appliesTo(com.ibm.icu.text.PluralRules$IFixedDecimal arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules$Constraint.isFulfilled
        // Доступ к полям: com.ibm.icu.text.PluralRules$Rule.constraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLimited(com.ibm.icu.text.PluralRules$SampleType arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.PluralRules$Constraint.isLimited
        // Доступ к полям: com.ibm.icu.text.PluralRules$Rule.constraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 50
        // Строковые константы: ": ", "", " " и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.toString, com.ibm.icu.text.PluralRules$FixedDecimalSamples.toString, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.PluralRules$Rule.keyword, com.ibm.icu.text.PluralRules$Rule.constraint, com.ibm.icu.text.PluralRules$Rule.integerSamples, com.ibm.icu.text.PluralRules$Rule.decimalSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.hashCode, java.lang.Object.hashCode
        // Доступ к полям: com.ibm.icu.text.PluralRules$Rule.keyword, com.ibm.icu.text.PluralRules$Rule.constraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getConstraint() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: com.ibm.icu.text.PluralRules$Rule.constraint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.PluralRules$FixedDecimalSamples access$300(com.ibm.icu.text.PluralRules$Rule arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$Rule.integerSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.PluralRules$FixedDecimalSamples access$400(com.ibm.icu.text.PluralRules$Rule arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$Rule.decimalSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/PluralRules$RuleList.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class PluralRules$RuleList implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private boolean hasExplicitBoundingInfo;
    private static final long serialVersionUID = 1;
    private final java.util.List rules;

    // ========== МЕТОДЫ ==========

    private PluralRules$RuleList() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.hasExplicitBoundingInfo, com.ibm.icu.text.PluralRules$RuleList.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.PluralRules$RuleList addRule(com.ibm.icu.text.PluralRules$Rule arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Duplicate keyword: "
        // Вызовы методов: com.ibm.icu.text.PluralRules$Rule.getKeyword, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.PluralRules$RuleList finish() throws java.text.ParseException {
        // Байткод инструкций: 39
        // Строковые константы: "other", "other:"
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.PluralRules$Rule.getKeyword, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.PluralRules$Rule selectRule(com.ibm.icu.text.PluralRules$IFixedDecimal arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.PluralRules$Rule.appliesTo
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String select(com.ibm.icu.text.PluralRules$IFixedDecimal arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "other"
        // Вызовы методов: com.ibm.icu.text.PluralRules$IFixedDecimal.isInfinite, com.ibm.icu.text.PluralRules$IFixedDecimal.isNaN, com.ibm.icu.text.PluralRules$RuleList.selectRule, com.ibm.icu.text.PluralRules$Rule.getKeyword
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getKeywords() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.LinkedHashSet.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.PluralRules$Rule.getKeyword
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isLimited(java.lang.String arg0, com.ibm.icu.text.PluralRules$SampleType arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.PluralRules$RuleList.getDecimalSamples, com.ibm.icu.text.PluralRules$RuleList.computeLimited
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.hasExplicitBoundingInfo, com.ibm.icu.text.PluralRules$FixedDecimalSamples.bounded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean computeLimited(java.lang.String arg0, com.ibm.icu.text.PluralRules$SampleType arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.PluralRules$Rule.getKeyword, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 33
        // Строковые константы: ";  "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRules(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.PluralRules$Rule.getKeyword, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean select(com.ibm.icu.text.PluralRules$IFixedDecimal arg0, java.lang.String arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.PluralRules$Rule.getKeyword, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.text.PluralRules$FixedDecimalSamples getDecimalSamples(java.lang.String arg0, com.ibm.icu.text.PluralRules$SampleType arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.PluralRules$Rule.getKeyword, java.lang.String.equals
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.rules, com.ibm.icu.text.PluralRules$SampleType.INTEGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    PluralRules$RuleList(com.ibm.icu.text.PluralRules$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.PluralRules$RuleList.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$200(com.ibm.icu.text.PluralRules$RuleList arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.hasExplicitBoundingInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$202(com.ibm.icu.text.PluralRules$RuleList arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.PluralRules$RuleList.hasExplicitBoundingInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

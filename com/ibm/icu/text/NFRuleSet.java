package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/NFRuleSet.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class NFRuleSet {

    // ========== ПОЛЯ ==========
    private final java.lang.String name;
    private com.ibm.icu.text.NFRule[] rules;
    final com.ibm.icu.text.NFRule[] nonNumericalRules;
    java.util.LinkedList fractionRules;
    static final int NEGATIVE_RULE_INDEX = 0;
    static final int IMPROPER_FRACTION_RULE_INDEX = 1;
    static final int PROPER_FRACTION_RULE_INDEX = 2;
    static final int MASTER_RULE_INDEX = 3;
    static final int INFINITY_RULE_INDEX = 4;
    static final int NAN_RULE_INDEX = 5;
    final com.ibm.icu.text.RuleBasedNumberFormat owner;
    private boolean isFractionRuleSet;
    private final boolean isParseable;
    private static final int RECURSION_LIMIT = 64;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public NFRuleSet(com.ibm.icu.text.RuleBasedNumberFormat arg0, java.lang.String[] arg1, int arg2) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 114
        // Строковые константы: "Empty rule set description", "Rule set name doesn't end in c...", "@noparse" и еще 2
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.length, java.lang.IllegalArgumentException.<init>, java.lang.String.charAt, java.lang.String.indexOf и другие...
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.nonNumericalRules, com.ibm.icu.text.NFRuleSet.isFractionRuleSet, com.ibm.icu.text.NFRuleSet.owner, com.ibm.icu.text.NFRuleSet.isParseable, com.ibm.icu.text.NFRuleSet.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parseRules(java.lang.String arg0) {
        // Байткод инструкций: 121
        // Строковые константы: "Rules are not in order, base: ", " < "
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.String.length, java.lang.String.indexOf, java.lang.String.substring, com.ibm.icu.text.NFRule.makeRules и другие...
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.owner, com.ibm.icu.text.NFRuleSet.isFractionRuleSet, com.ibm.icu.text.NFRuleSet.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setNonNumericalRule(com.ibm.icu.text.NFRule arg0) {
        // Байткод инструкций: 69
        // Числовые константы: -1, -2, -3, -4, -5 и еще 1
        // Вызовы методов: com.ibm.icu.text.NFRule.getBaseValue, com.ibm.icu.text.NFRuleSet.setBestFractionRule и другие...
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.nonNumericalRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setBestFractionRule(int arg0, com.ibm.icu.text.NFRule arg1, boolean arg2) {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.LinkedList.<init>, java.util.LinkedList.add, com.ibm.icu.text.RuleBasedNumberFormat.getDecimalFormatSymbols, com.ibm.icu.text.DecimalFormatSymbols.getDecimalSeparator, com.ibm.icu.text.NFRule.getDecimalPoint
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.fractionRules, com.ibm.icu.text.NFRuleSet.nonNumericalRules, com.ibm.icu.text.NFRuleSet.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void makeIntoFractionRuleSet() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.isFractionRuleSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.String.equals, java.util.Objects.equals, com.ibm.icu.text.NFRule.equals и другие...
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.name, com.ibm.icu.text.NFRuleSet.rules, com.ibm.icu.text.NFRuleSet.isFractionRuleSet, com.ibm.icu.text.NFRuleSet.nonNumericalRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Строковые константы: "hashCode not designed"
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 115
        // Строковые константы: ":\n", "\n", "\n" и еще 1
        // Числовые константы: -2, -3, -4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.ibm.icu.text.NFRule.toString, com.ibm.icu.text.NFRule.getBaseValue, java.util.LinkedList.iterator и другие...
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.name, com.ibm.icu.text.NFRuleSet.rules, com.ibm.icu.text.NFRuleSet.nonNumericalRules, com.ibm.icu.text.NFRuleSet.fractionRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isFractionSet() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.isFractionRuleSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isPublic() {
        // Байткод инструкций: 11
        // Строковые константы: "%%"
        // Вызовы методов: java.lang.String.startsWith
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isParseable() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.isParseable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void format(long arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 29
        // Строковые константы: "Recursion limit exceeded when ..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>, com.ibm.icu.text.NFRuleSet.findNormalRule
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void format(double arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 29
        // Строковые константы: "Recursion limit exceeded when ..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>, com.ibm.icu.text.NFRuleSet.findRule
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.ibm.icu.text.NFRule findRule(double arg0) {
        // Байткод инструкций: 110
        // Вызовы методов: com.ibm.icu.text.NFRuleSet.findFractionRuleSetRule, java.lang.Double.isNaN, com.ibm.icu.text.RuleBasedNumberFormat.getDefaultNaNRule, java.lang.Double.isInfinite, com.ibm.icu.text.RuleBasedNumberFormat.getDefaultInfinityRule и другие...
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.isFractionRuleSet, com.ibm.icu.text.NFRuleSet.nonNumericalRules, com.ibm.icu.text.NFRuleSet.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.NFRule findNormalRule(long arg0) {
        // Байткод инструкций: 147
        // Строковые константы: "The rule set ", " cannot format the value ", "The rule set " и еще 2
        // Вызовы методов: com.ibm.icu.text.NFRuleSet.findFractionRuleSetRule, com.ibm.icu.text.NFRule.getBaseValue, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.isFractionRuleSet, com.ibm.icu.text.NFRuleSet.nonNumericalRules, com.ibm.icu.text.NFRuleSet.rules, com.ibm.icu.text.NFRuleSet.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.text.NFRule findFractionRuleSetRule(double arg0) {
        // Байткод инструкций: 134
        // Числовые константы: 9223372036854775807, 2
        // Вызовы методов: com.ibm.icu.text.NFRule.getBaseValue, com.ibm.icu.text.NFRuleSet.lcm, java.lang.Math.round и другие...
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.rules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long lcm(long arg0, long arg1) {
        // Байткод инструкций: 89
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.Number parse(java.lang.String arg0, java.text.ParsePosition arg1, double arg2, int arg3) {
        // Байткод инструкций: 132
        // Вызовы методов: java.text.ParsePosition.<init>, java.lang.String.length, com.ibm.icu.text.NFRule.doParse, java.text.ParsePosition.getIndex, java.text.ParsePosition.setIndex и другие...
        // Доступ к полям: com.ibm.icu.text.NFRule.ZERO, com.ibm.icu.text.NFRuleSet.nonNumericalRules, com.ibm.icu.text.NFRuleSet.rules, com.ibm.icu.text.NFRuleSet.isFractionRuleSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDecimalFormatSymbols(com.ibm.icu.text.DecimalFormatSymbols arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: com.ibm.icu.text.NFRule.setDecimalFormatSymbols, java.util.LinkedList.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.ibm.icu.text.NFRule.getBaseValue и другие...
        // Доступ к полям: com.ibm.icu.text.NFRuleSet.rules, com.ibm.icu.text.NFRuleSet.fractionRules, com.ibm.icu.text.NFRuleSet.nonNumericalRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

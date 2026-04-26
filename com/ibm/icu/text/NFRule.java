package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/NFRule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class NFRule {

    // ========== ПОЛЯ ==========
    static final int NEGATIVE_NUMBER_RULE = -1;
    static final int IMPROPER_FRACTION_RULE = -2;
    static final int PROPER_FRACTION_RULE = -3;
    static final int MASTER_RULE = -4;
    static final int INFINITY_RULE = -5;
    static final int NAN_RULE = -6;
    static final java.lang.Long ZERO;
    private long baseValue;
    private int radix;
    private short exponent;
    private char decimalPoint;
    private java.lang.String ruleText;
    private com.ibm.icu.text.PluralFormat rulePatternFormat;
    private com.ibm.icu.text.NFSubstitution sub1;
    private com.ibm.icu.text.NFSubstitution sub2;
    private final com.ibm.icu.text.RuleBasedNumberFormat formatter;
    private static final java.lang.String[] RULE_PREFIXES;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static void makeRules(java.lang.String arg0, com.ibm.icu.text.NFRuleSet arg1, com.ibm.icu.text.NFRule arg2, com.ibm.icu.text.RuleBasedNumberFormat arg3, java.util.List arg4) {
        // Байткод инструкций: 250
        // Числовые константы: -3, -1, -5, -6, -2 и еще 5
        // Вызовы методов: com.ibm.icu.text.NFRule.<init>, java.lang.String.indexOf, com.ibm.icu.text.NFRule.extractSubstitutions, java.lang.StringBuilder.<init>, com.ibm.icu.text.NFRule.power и другие...
        // Доступ к полям: com.ibm.icu.text.NFRule.ruleText, com.ibm.icu.text.NFRule.baseValue, com.ibm.icu.text.NFRule.radix, com.ibm.icu.text.NFRule.exponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NFRule(com.ibm.icu.text.RuleBasedNumberFormat arg0, java.lang.String arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.NFRule.parseRuleDescriptor
        // Доступ к полям: com.ibm.icu.text.NFRule.radix, com.ibm.icu.text.NFRule.exponent, com.ibm.icu.text.NFRule.decimalPoint, com.ibm.icu.text.NFRule.ruleText, com.ibm.icu.text.NFRule.rulePatternFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String parseRuleDescriptor(java.lang.String arg0) {
        // Байткод инструкций: 331
        // Строковые константы: ":", "Illegal character ", " in rule descriptor" и еще 7
        // Числовые константы: 10, 10, -1, -3, -2 и еще 3
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.substring, java.lang.String.length, java.lang.String.charAt, com.ibm.icu.impl.PatternProps.isWhiteSpace и другие...
        // Доступ к полям: com.ibm.icu.text.NFRule.radix, com.ibm.icu.text.NFRule.exponent, com.ibm.icu.text.NFRule.decimalPoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void extractSubstitutions(com.ibm.icu.text.NFRuleSet arg0, java.lang.String arg1, com.ibm.icu.text.NFRule arg2) {
        // Байткод инструкций: 117
        // Строковые константы: "$(", ")$", "Rule "" и еще 4
        // Вызовы методов: com.ibm.icu.text.NFRule.extractSubstitution, java.lang.String.indexOf, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.text.NFRule.ruleText, com.ibm.icu.text.NFRule.sub1, com.ibm.icu.text.NFRule.sub2, com.ibm.icu.text.PluralRules$PluralType.CARDINAL, com.ibm.icu.text.PluralRules$PluralType.ORDINAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.ibm.icu.text.NFSubstitution extractSubstitution(com.ibm.icu.text.NFRuleSet arg0, com.ibm.icu.text.NFRule arg1) {
        // Байткод инструкций: 100
        // Строковые константы: ">>>"
        // Вызовы методов: com.ibm.icu.text.NFRule.indexOfAnyRulePrefix, java.lang.String.startsWith, java.lang.String.charAt, java.lang.String.indexOf, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.text.NFRule.ruleText, com.ibm.icu.text.NFRule.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setBaseValue(long arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.ibm.icu.text.NFRule.expectedExponent, com.ibm.icu.text.NFSubstitution.setDivisor
        // Доступ к полям: com.ibm.icu.text.NFRule.baseValue, com.ibm.icu.text.NFRule.radix, com.ibm.icu.text.NFRule.exponent, com.ibm.icu.text.NFRule.sub1, com.ibm.icu.text.NFRule.sub2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private short expectedExponent() {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Math.log, com.ibm.icu.text.NFRule.power
        // Доступ к полям: com.ibm.icu.text.NFRule.radix, com.ibm.icu.text.NFRule.baseValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int indexOfAnyRulePrefix(java.lang.String arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.String.length, java.lang.String.indexOf
        // Доступ к полям: com.ibm.icu.text.NFRule.RULE_PREFIXES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.String.equals, java.util.Objects.equals
        // Доступ к полям: com.ibm.icu.text.NFRule.baseValue, com.ibm.icu.text.NFRule.radix, com.ibm.icu.text.NFRule.exponent, com.ibm.icu.text.NFRule.ruleText, com.ibm.icu.text.NFRule.sub1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Строковые константы: "hashCode not designed"
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.NFRule.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 210
        // Строковые константы: "-x: ", "x: ", "x: " и еще 5
        // Числовые константы: -1, -2, -3, -4, -5 и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.valueOf, com.ibm.icu.text.NFRule.expectedExponent, java.lang.String.startsWith и другие...
        // Доступ к полям: com.ibm.icu.text.NFRule.baseValue, com.ibm.icu.text.NFRule.decimalPoint, com.ibm.icu.text.NFRule.radix, com.ibm.icu.text.NFRule.exponent, com.ibm.icu.text.NFRule.ruleText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final char getDecimalPoint() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NFRule.decimalPoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public final long getBaseValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.NFRule.baseValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getDivisor() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.NFRule.power
        // Доступ к полям: com.ibm.icu.text.NFRule.radix, com.ibm.icu.text.NFRule.exponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void doFormat(long arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 132
        // Строковые константы: "$(", ")$"
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.insert, java.lang.String.indexOf, java.lang.StringBuilder.length, java.lang.String.substring и другие...
        // Доступ к полям: com.ibm.icu.text.NFRule.ruleText, com.ibm.icu.text.NFRule.rulePatternFormat, com.ibm.icu.text.NFRule.radix, com.ibm.icu.text.NFRule.exponent, com.ibm.icu.text.NFRule.sub2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void doFormat(double arg0, java.lang.StringBuilder arg1, int arg2, int arg3) {
        // Байткод инструкций: 161
        // Строковые константы: "$(", ")$"
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.insert, java.lang.String.indexOf, java.lang.StringBuilder.length, java.lang.String.substring и другие...
        // Доступ к полям: com.ibm.icu.text.NFRule.ruleText, com.ibm.icu.text.NFRule.rulePatternFormat, com.ibm.icu.text.NFRule.radix, com.ibm.icu.text.NFRule.exponent, com.ibm.icu.text.NFRule.sub2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long power(long arg0, short arg1) {
        // Байткод инструкций: 46
        // Строковые константы: "Exponent can not be negative", "Base can not be negative"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean shouldRollBack(long arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.isModulusSubstitution, com.ibm.icu.text.NFRule.power
        // Доступ к полям: com.ibm.icu.text.NFRule.sub1, com.ibm.icu.text.NFRule.sub2, com.ibm.icu.text.NFRule.radix, com.ibm.icu.text.NFRule.exponent, com.ibm.icu.text.NFRule.baseValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Number doParse(java.lang.String arg0, java.text.ParsePosition arg1, boolean arg2, double arg3, int arg4) {
        // Байткод инструкций: 228
        // Числовые константы: -5, Infinity, -6, NaN
        // Вызовы методов: java.text.ParsePosition.<init>, com.ibm.icu.text.NFSubstitution.getPos, java.lang.String.length, java.lang.String.substring, com.ibm.icu.text.NFRule.stripPrefix и другие...
        // Доступ к полям: com.ibm.icu.text.NFRule.sub1, com.ibm.icu.text.NFRule.ruleText, com.ibm.icu.text.NFRule.sub2, com.ibm.icu.text.NFRule.ZERO, com.ibm.icu.text.NFRule.baseValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String stripPrefix(java.lang.String arg0, java.lang.String arg1, java.text.ParsePosition arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.NFRule.prefixLength, java.text.ParsePosition.getIndex, java.text.ParsePosition.setIndex, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Number matchToDelimiter(java.lang.String arg0, int arg1, double arg2, java.lang.String arg3, com.ibm.icu.text.PluralFormat arg4, java.text.ParsePosition arg5, com.ibm.icu.text.NFSubstitution arg6, double arg7, int arg8) {
        // Байткод инструкций: 124
        // Вызовы методов: com.ibm.icu.text.NFRule.allIgnorable, java.text.ParsePosition.<init>, com.ibm.icu.text.NFRule.findText, java.lang.String.substring, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.text.NFRule.formatter, com.ibm.icu.text.NFRule.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int prefixLength(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.RuleBasedNumberFormat.getLenientScanner, com.ibm.icu.text.RbnfLenientScanner.prefixLength, java.lang.String.startsWith
        // Доступ к полям: com.ibm.icu.text.NFRule.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int[] findText(java.lang.String arg0, java.lang.String arg1, com.ibm.icu.text.PluralFormat arg2, int arg3) {
        // Байткод инструкций: 132
        // Строковые константы: "$(", ")$"
        // Вызовы методов: com.ibm.icu.text.RuleBasedNumberFormat.getLenientScanner, java.text.FieldPosition.<init>, java.text.FieldPosition.setBeginIndex, com.ibm.icu.text.PluralFormat.parseType, java.text.FieldPosition.getBeginIndex и другие...
        // Доступ к полям: com.ibm.icu.text.NFRule.formatter, com.ibm.icu.text.NFRule.ruleText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean allIgnorable(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.String.length, com.ibm.icu.text.RuleBasedNumberFormat.getLenientScanner, com.ibm.icu.text.RbnfLenientScanner.allIgnorable
        // Доступ к полям: com.ibm.icu.text.NFRule.formatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setDecimalFormatSymbols(com.ibm.icu.text.DecimalFormatSymbols arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.NFSubstitution.setDecimalFormatSymbols
        // Доступ к полям: com.ibm.icu.text.NFRule.sub1, com.ibm.icu.text.NFRule.sub2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

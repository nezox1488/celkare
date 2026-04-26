package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/PatternStringUtils.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PatternStringUtils {

    // ========== ПОЛЯ ==========
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public PatternStringUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean ignoreRoundingIncrement(java.math.BigDecimal arg0, int arg1) {
        // Байткод инструкций: 47
        // Числовые константы: 2.0, 10.0
        // Вызовы методов: java.math.BigDecimal.doubleValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String propertiesToPatternString(com.ibm.icu.impl.number.DecimalFormatProperties arg0) {
        // Байткод инструкций: 481
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.getGroupingSize, java.lang.Math.min, java.lang.Math.max, com.ibm.icu.impl.number.DecimalFormatProperties.getSecondaryGroupingSize и другие...
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringUtils$1.$SwitchMap$com$ibm$icu$impl$number$Padder$PadPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int escapePaddingString(java.lang.CharSequence arg0, java.lang.StringBuilder arg1, int arg2) {
        // Байткод инструкций: 90
        // Строковые константы: " ", "'", "''" и еще 1
        // Вызовы методов: java.lang.CharSequence.length, java.lang.StringBuilder.length, java.lang.Object.equals, java.lang.StringBuilder.insert, java.lang.CharSequence.charAt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static java.lang.String convertLocalized(java.lang.String arg0, com.ibm.icu.text.DecimalFormatSymbols arg1, boolean arg2) {
        // Байткод инструкций: 505
        // Строковые константы: "%", "‰", "." и еще 9
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.getPercentString, com.ibm.icu.text.DecimalFormatSymbols.getPerMillString, com.ibm.icu.text.DecimalFormatSymbols.getDecimalSeparatorString, com.ibm.icu.text.DecimalFormatSymbols.getGroupingSeparatorString, com.ibm.icu.text.DecimalFormatSymbols.getMinusSignString и другие...
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringUtils.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void patternInfoToStringBuilder(com.ibm.icu.impl.number.AffixPatternProvider arg0, boolean arg1, int arg2, com.ibm.icu.number.NumberFormatter$SignDisplay arg3, com.ibm.icu.impl.StandardPlural arg4, boolean arg5, java.lang.StringBuilder arg6) {
        // Байткод инструкций: 180
        // Вызовы методов: com.ibm.icu.impl.number.AffixPatternProvider.positiveHasPlusSign, com.ibm.icu.impl.number.AffixPatternProvider.hasNegativeSubpattern, com.ibm.icu.impl.number.AffixPatternProvider.negativeHasMinusSign, com.ibm.icu.impl.StandardPlural.ordinal, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.number.NumberFormatter$SignDisplay.ALWAYS, com.ibm.icu.number.NumberFormatter$SignDisplay.ACCOUNTING_ALWAYS, com.ibm.icu.number.NumberFormatter$SignDisplay.EXCEPT_ZERO, com.ibm.icu.number.NumberFormatter$SignDisplay.ACCOUNTING_EXCEPT_ZERO, com.ibm.icu.impl.number.PatternStringUtils.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

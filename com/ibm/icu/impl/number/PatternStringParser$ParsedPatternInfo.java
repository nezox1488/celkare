package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/PatternStringParser$ParsedPatternInfo.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PatternStringParser$ParsedPatternInfo implements com.ibm.icu.impl.number.AffixPatternProvider {

    // ========== ПОЛЯ ==========
    public java.lang.String pattern;
    public com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo positive;
    public com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo negative;

    // ========== МЕТОДЫ ==========

    private PatternStringParser$ParsedPatternInfo(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char charAt(int arg0, int arg1) {
        // Байткод инструкций: 34
        // Числовые константы: -1
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.getEndpoints, java.lang.IndexOutOfBoundsException.<init>, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int length(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.getEndpoints, com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.getLengthFromEndpoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getLengthFromEndpoints(long arg0) {
        // Байткод инструкций: 14
        // Числовые константы: -1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getString(int arg0) {
        // Байткод инструкций: 26
        // Строковые константы: ""
        // Числовые константы: -1
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.getEndpoints, java.lang.String.substring
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long getEndpoints(int arg0) {
        // Байткод инструкций: 73
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.negative, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.paddingEndpoints, com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.positive, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.prefixEndpoints, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.suffixEndpoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean positiveHasPlusSign() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.positive, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.hasPlusSign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasNegativeSubpattern() {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.negative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean negativeHasMinusSign() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.negative, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.hasMinusSign
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasCurrencySign() {
        // Байткод инструкций: 18
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.positive, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.hasCurrencySign, com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.negative
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsSymbolType(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.number.AffixUtils.containsType
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasBody() {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.positive, com.ibm.icu.impl.number.PatternStringParser$ParsedSubpatternInfo.integerTotal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    PatternStringParser$ParsedPatternInfo(java.lang.String arg0, com.ibm.icu.impl.number.PatternStringParser$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParsedPatternInfo.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

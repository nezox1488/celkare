package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/PropertiesAffixPatternProvider.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PropertiesAffixPatternProvider implements com.ibm.icu.impl.number.AffixPatternProvider {

    // ========== ПОЛЯ ==========
    private final java.lang.String posPrefix;
    private final java.lang.String posSuffix;
    private final java.lang.String negPrefix;
    private final java.lang.String negSuffix;
    private final boolean isCurrencyPattern;

    // ========== МЕТОДЫ ==========

    public PropertiesAffixPatternProvider(com.ibm.icu.impl.number.DecimalFormatProperties arg0) {
        // Байткод инструкций: 142
        // Строковые константы: "", "", "-" и еще 2
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.getPositivePrefix, com.ibm.icu.impl.number.AffixUtils.escape, com.ibm.icu.impl.number.DecimalFormatProperties.getPositiveSuffix, com.ibm.icu.impl.number.DecimalFormatProperties.getNegativePrefix и другие...
        // Доступ к полям: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.posPrefix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.posSuffix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negPrefix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negSuffix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.isCurrencyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char charAt(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.getString, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int length(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.getString, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getString(int arg0) {
        // Байткод инструкций: 43
        // Доступ к полям: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negPrefix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.posPrefix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negSuffix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.posSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean positiveHasPlusSign() {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.number.AffixUtils.containsType
        // Доступ к полям: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.posPrefix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.posSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasNegativeSubpattern() {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.String.length, java.lang.String.regionMatches, java.lang.String.charAt
        // Доступ к полям: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negSuffix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.posSuffix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negPrefix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.posPrefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean negativeHasMinusSign() {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.number.AffixUtils.containsType
        // Доступ к полям: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negPrefix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasCurrencySign() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.isCurrencyPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsSymbolType(int arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.impl.number.AffixUtils.containsType
        // Доступ к полям: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.posPrefix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.posSuffix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negPrefix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasBody() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 30
        // Строковые константы: " {", "#", ";" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Object.toString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.posPrefix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.posSuffix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negPrefix, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negSuffix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

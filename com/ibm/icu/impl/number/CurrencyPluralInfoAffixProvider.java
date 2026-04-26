package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/CurrencyPluralInfoAffixProvider.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CurrencyPluralInfoAffixProvider implements com.ibm.icu.impl.number.AffixPatternProvider {

    // ========== ПОЛЯ ==========
    private final com.ibm.icu.impl.number.PropertiesAffixPatternProvider[] affixesByPlural;

    // ========== МЕТОДЫ ==========

    public CurrencyPluralInfoAffixProvider(com.ibm.icu.text.CurrencyPluralInfo arg0, com.ibm.icu.impl.number.DecimalFormatProperties arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.copyFrom, java.util.List.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.COUNT, com.ibm.icu.impl.number.CurrencyPluralInfoAffixProvider.affixesByPlural, com.ibm.icu.impl.StandardPlural.VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char charAt(int arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.charAt
        // Доступ к полям: com.ibm.icu.impl.number.CurrencyPluralInfoAffixProvider.affixesByPlural
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int length(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.length
        // Доступ к полям: com.ibm.icu.impl.number.CurrencyPluralInfoAffixProvider.affixesByPlural
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getString(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.impl.number.PropertiesAffixPatternProvider.getString
        // Доступ к полям: com.ibm.icu.impl.number.CurrencyPluralInfoAffixProvider.affixesByPlural
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean positiveHasPlusSign() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.positiveHasPlusSign
        // Доступ к полям: com.ibm.icu.impl.number.CurrencyPluralInfoAffixProvider.affixesByPlural, com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasNegativeSubpattern() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.hasNegativeSubpattern
        // Доступ к полям: com.ibm.icu.impl.number.CurrencyPluralInfoAffixProvider.affixesByPlural, com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean negativeHasMinusSign() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.negativeHasMinusSign
        // Доступ к полям: com.ibm.icu.impl.number.CurrencyPluralInfoAffixProvider.affixesByPlural, com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasCurrencySign() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.hasCurrencySign
        // Доступ к полям: com.ibm.icu.impl.number.CurrencyPluralInfoAffixProvider.affixesByPlural, com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsSymbolType(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.containsSymbolType
        // Доступ к полям: com.ibm.icu.impl.number.CurrencyPluralInfoAffixProvider.affixesByPlural, com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasBody() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.hasBody
        // Доступ к полям: com.ibm.icu.impl.number.CurrencyPluralInfoAffixProvider.affixesByPlural, com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

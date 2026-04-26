package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/CurrencySpacingEnabledModifier.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CurrencySpacingEnabledModifier extends com.ibm.icu.impl.number.ConstantMultiFieldModifier {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.text.UnicodeSet UNISET_DIGIT;
    private static final com.ibm.icu.text.UnicodeSet UNISET_NOTS;
    static final byte PREFIX = 0;
    static final byte SUFFIX = 1;
    static final short IN_CURRENCY = 0;
    static final short IN_NUMBER = 1;
    private final com.ibm.icu.text.UnicodeSet afterPrefixUnicodeSet;
    private final java.lang.String afterPrefixInsert;
    private final com.ibm.icu.text.UnicodeSet beforeSuffixUnicodeSet;
    private final java.lang.String beforeSuffixInsert;

    // ========== МЕТОДЫ ==========

    public CurrencySpacingEnabledModifier(com.ibm.icu.impl.FormattedStringBuilder arg0, com.ibm.icu.impl.FormattedStringBuilder arg1, boolean arg2, boolean arg3, com.ibm.icu.text.DecimalFormatSymbols arg4) {
        // Байткод инструкций: 116
        // Вызовы методов: com.ibm.icu.impl.number.ConstantMultiFieldModifier.<init>, com.ibm.icu.impl.FormattedStringBuilder.length, com.ibm.icu.impl.FormattedStringBuilder.fieldAt, com.ibm.icu.impl.FormattedStringBuilder.getLastCodePoint, com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.getUnicodeSet и другие...
        // Доступ к полям: com.ibm.icu.text.NumberFormat$Field.CURRENCY, com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.afterPrefixUnicodeSet, com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.afterPrefixInsert, com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.beforeSuffixUnicodeSet, com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.beforeSuffixInsert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int apply(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1, int arg2) {
        // Байткод инструкций: 64
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.codePointAt, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.impl.FormattedStringBuilder.insert, com.ibm.icu.impl.FormattedStringBuilder.codePointBefore, com.ibm.icu.impl.number.ConstantMultiFieldModifier.apply и другие...
        // Доступ к полям: com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.afterPrefixUnicodeSet, com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.afterPrefixInsert, com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.beforeSuffixUnicodeSet, com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.beforeSuffixInsert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int applyCurrencySpacing(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1, int arg2, int arg3, int arg4, com.ibm.icu.text.DecimalFormatSymbols arg5) {
        // Байткод инструкций: 62
        // Вызовы методов: com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.applyCurrencySpacingAffix и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int applyCurrencySpacingAffix(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1, byte arg2, com.ibm.icu.text.DecimalFormatSymbols arg3) {
        // Байткод инструкций: 78
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.fieldAt, com.ibm.icu.impl.FormattedStringBuilder.codePointBefore, com.ibm.icu.impl.FormattedStringBuilder.codePointAt, com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.getUnicodeSet, com.ibm.icu.text.UnicodeSet.contains и другие...
        // Доступ к полям: com.ibm.icu.text.NumberFormat$Field.CURRENCY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static com.ibm.icu.text.UnicodeSet getUnicodeSet(com.ibm.icu.text.DecimalFormatSymbols arg0, short arg1, byte arg2) {
        // Байткод инструкций: 37
        // Строковые константы: "[:digit:]", "[:^S:]"
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.getPatternForCurrencySpacing, java.lang.String.equals, com.ibm.icu.text.UnicodeSet.<init>
        // Доступ к полям: com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.UNISET_DIGIT, com.ibm.icu.impl.number.CurrencySpacingEnabledModifier.UNISET_NOTS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String getInsertString(com.ibm.icu.text.DecimalFormatSymbols arg0, byte arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.getPatternForCurrencySpacing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package com.ibm.icu.number;

// Декомпилировано с демаппингом из: com/ibm/icu/number/NumberRangeFormatterImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class NumberRangeFormatterImpl {

    // ========== ПОЛЯ ==========
    final com.ibm.icu.number.NumberFormatterImpl formatterImpl1;
    final com.ibm.icu.number.NumberFormatterImpl formatterImpl2;
    final boolean fSameFormatters;
    final com.ibm.icu.number.NumberRangeFormatter$RangeCollapse fCollapse;
    final com.ibm.icu.number.NumberRangeFormatter$RangeIdentityFallback fIdentityFallback;
    java.lang.String fRangePattern;
    com.ibm.icu.impl.number.SimpleModifier fApproximatelyModifier;
    final com.ibm.icu.impl.number.range.StandardPluralRanges fPluralRanges;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    int identity2d(com.ibm.icu.number.NumberRangeFormatter$RangeIdentityFallback arg0, com.ibm.icu.number.NumberRangeFormatter$RangeIdentityResult arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.number.NumberRangeFormatter$RangeIdentityFallback.ordinal, com.ibm.icu.number.NumberRangeFormatter$RangeIdentityResult.ordinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void getNumberRangeData(com.ibm.icu.util.ULocale arg0, java.lang.String arg1, com.ibm.icu.number.NumberRangeFormatterImpl arg2) {
        // Байткод инструкций: 63
        // Строковые константы: "com/ibm/icu/impl/data/icudt66b", "NumberElements/", "/miscPatterns" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.<init>, com.ibm.icu.util.UResourceBundle.getBundleInstance, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.rangePattern, com.ibm.icu.number.NumberRangeFormatterImpl.fRangePattern, com.ibm.icu.number.NumberRangeFormatterImpl$NumberRangeDataSink.approximatelyPattern, com.ibm.icu.number.NumberRangeFormatterImpl.fApproximatelyModifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NumberRangeFormatterImpl(com.ibm.icu.impl.number.range.RangeMacroProps arg0) {
        // Байткод инструкций: 104
        // Строковые константы: "Both formatters must have same..."
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.number.UnlocalizedNumberFormatter.resolve, com.ibm.icu.number.NumberFormatter.withLocale, com.ibm.icu.number.LocalizedNumberFormatter.resolve, com.ibm.icu.number.NumberFormatterImpl.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.number.range.RangeMacroProps.formatter1, com.ibm.icu.impl.number.range.RangeMacroProps.loc, com.ibm.icu.number.NumberRangeFormatterImpl.formatterImpl1, com.ibm.icu.impl.number.range.RangeMacroProps.formatter2, com.ibm.icu.number.NumberRangeFormatterImpl.formatterImpl2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.number.FormattedNumberRange format(com.ibm.icu.impl.number.DecimalQuantity arg0, com.ibm.icu.impl.number.DecimalQuantity arg1, boolean arg2) {
        // Байткод инструкций: 126
        // Вызовы методов: com.ibm.icu.impl.FormattedStringBuilder.<init>, com.ibm.icu.number.NumberFormatterImpl.preProcess, com.ibm.icu.impl.number.Modifier.semanticallyEquivalent, com.ibm.icu.number.NumberRangeFormatterImpl.formatRange, com.ibm.icu.number.FormattedNumberRange.<init> и другие...
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterImpl.formatterImpl1, com.ibm.icu.number.NumberRangeFormatterImpl.fSameFormatters, com.ibm.icu.number.NumberRangeFormatterImpl.formatterImpl2, com.ibm.icu.impl.number.MicroProps.modInner, com.ibm.icu.impl.number.MicroProps.modMiddle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void formatSingleValue(com.ibm.icu.impl.number.DecimalQuantity arg0, com.ibm.icu.impl.number.DecimalQuantity arg1, com.ibm.icu.impl.FormattedStringBuilder arg2, com.ibm.icu.impl.number.MicroProps arg3, com.ibm.icu.impl.number.MicroProps arg4) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.number.NumberFormatterImpl.writeNumber, com.ibm.icu.number.NumberFormatterImpl.writeAffixes, com.ibm.icu.number.NumberRangeFormatterImpl.formatRange
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterImpl.fSameFormatters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatApproximately(com.ibm.icu.impl.number.DecimalQuantity arg0, com.ibm.icu.impl.number.DecimalQuantity arg1, com.ibm.icu.impl.FormattedStringBuilder arg2, com.ibm.icu.impl.number.MicroProps arg3, com.ibm.icu.impl.number.MicroProps arg4) {
        // Байткод инструкций: 54
        // Вызовы методов: com.ibm.icu.number.NumberFormatterImpl.writeNumber, com.ibm.icu.impl.number.Modifier.apply, com.ibm.icu.impl.number.SimpleModifier.apply, com.ibm.icu.number.NumberRangeFormatterImpl.formatRange и другие...
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterImpl.fSameFormatters, com.ibm.icu.impl.number.MicroProps.modInner, com.ibm.icu.impl.number.MicroProps.modMiddle, com.ibm.icu.number.NumberRangeFormatterImpl.fApproximatelyModifier, com.ibm.icu.impl.number.MicroProps.modOuter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void formatRange(com.ibm.icu.impl.number.DecimalQuantity arg0, com.ibm.icu.impl.number.DecimalQuantity arg1, com.ibm.icu.impl.FormattedStringBuilder arg2, com.ibm.icu.impl.number.MicroProps arg3, com.ibm.icu.impl.number.MicroProps arg4) {
        // Байткод инструкций: 364
        // Вызовы методов: com.ibm.icu.number.NumberRangeFormatter$RangeCollapse.ordinal, com.ibm.icu.impl.number.Modifier.semanticallyEquivalent, com.ibm.icu.impl.number.Modifier.containsField, com.ibm.icu.impl.number.Modifier.getCodePointCount, com.ibm.icu.impl.number.range.PrefixInfixSuffixLengthHelper.<init> и другие...
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterImpl$1.$SwitchMap$com$ibm$icu$number$NumberRangeFormatter$RangeCollapse, com.ibm.icu.number.NumberRangeFormatterImpl.fCollapse, com.ibm.icu.impl.number.MicroProps.modOuter, com.ibm.icu.impl.number.MicroProps.modMiddle, com.ibm.icu.number.NumberRangeFormatter$RangeCollapse.UNIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.ibm.icu.impl.number.Modifier resolveModifierPlurals(com.ibm.icu.impl.number.Modifier arg0, com.ibm.icu.impl.number.Modifier arg1) {
        // Байткод инструкций: 66
        // Вызовы методов: com.ibm.icu.impl.number.Modifier.getParameters, com.ibm.icu.impl.number.range.StandardPluralRanges.resolve, java.lang.AssertionError.<init>, com.ibm.icu.impl.number.ModifierStore.getModifier и другие...
        // Доступ к полям: com.ibm.icu.number.NumberRangeFormatterImpl.fPluralRanges, com.ibm.icu.impl.number.Modifier$Parameters.plural, com.ibm.icu.number.NumberRangeFormatterImpl.$assertionsDisabled, com.ibm.icu.impl.number.Modifier$Parameters.obj, com.ibm.icu.impl.number.Modifier$Parameters.signum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

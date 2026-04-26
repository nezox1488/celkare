package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RelativeDateTimeFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RelativeDateTimeFormatter {

    // ========== ПОЛЯ ==========
    private int[] styleToDateFormatSymbolsWidth;
    private final java.util.EnumMap qualitativeUnitMap;
    private final java.util.EnumMap patternMap;
    private final java.lang.String combinedDateAndTime;
    private final com.ibm.icu.text.PluralRules pluralRules;
    private final com.ibm.icu.text.NumberFormat numberFormat;
    private final com.ibm.icu.text.RelativeDateTimeFormatter$Style style;
    private final com.ibm.icu.text.DisplayContext capitalizationContext;
    private final com.ibm.icu.text.BreakIterator breakIterator;
    private final com.ibm.icu.util.ULocale locale;
    private final com.ibm.icu.text.DateFormatSymbols dateFormatSymbols;
    private static final com.ibm.icu.text.RelativeDateTimeFormatter$Style[] fallbackCache;
    private static final com.ibm.icu.text.RelativeDateTimeFormatter$Cache cache;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.text.RelativeDateTimeFormatter getInstance() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.ULocale.getDefault, com.ibm.icu.text.RelativeDateTimeFormatter.getInstance
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$Style.LONG, com.ibm.icu.text.DisplayContext.CAPITALIZATION_NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.RelativeDateTimeFormatter getInstance(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter.getInstance
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$Style.LONG, com.ibm.icu.text.DisplayContext.CAPITALIZATION_NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.RelativeDateTimeFormatter getInstance(java.util.Locale arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.RelativeDateTimeFormatter.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.RelativeDateTimeFormatter getInstance(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.NumberFormat arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter.getInstance
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$Style.LONG, com.ibm.icu.text.DisplayContext.CAPITALIZATION_NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.RelativeDateTimeFormatter getInstance(com.ibm.icu.util.ULocale arg0, com.ibm.icu.text.NumberFormat arg1, com.ibm.icu.text.RelativeDateTimeFormatter$Style arg2, com.ibm.icu.text.DisplayContext arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter$Cache.get, com.ibm.icu.text.NumberFormat.getInstance, com.ibm.icu.text.NumberFormat.clone, java.lang.StringBuilder.<init>, com.ibm.icu.impl.SimpleFormatterImpl.compileToStringMinMaxArguments
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter.cache, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeDateTimeFormatterData.qualitativeUnitMap, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeDateTimeFormatterData.relUnitPatternMap, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeDateTimeFormatterData.dateTimePattern, com.ibm.icu.text.DisplayContext.CAPITALIZATION_FOR_BEGINNING_OF_SENTENCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.text.RelativeDateTimeFormatter getInstance(java.util.Locale arg0, com.ibm.icu.text.NumberFormat arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.util.ULocale.forLocale, com.ibm.icu.text.RelativeDateTimeFormatter.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(double arg0, com.ibm.icu.text.RelativeDateTimeFormatter$Direction arg1, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeUnit arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter.formatImpl, com.ibm.icu.impl.FormattedStringBuilder.toString, com.ibm.icu.text.RelativeDateTimeFormatter.adjustForContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.RelativeDateTimeFormatter$FormattedRelativeDateTime formatToValue(double arg0, com.ibm.icu.text.RelativeDateTimeFormatter$Direction arg1, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeUnit arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter.checkNoAdjustForContext, com.ibm.icu.text.RelativeDateTimeFormatter.formatImpl, com.ibm.icu.text.RelativeDateTimeFormatter$FormattedRelativeDateTime.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.FormattedStringBuilder formatImpl(double arg0, com.ibm.icu.text.RelativeDateTimeFormatter$Direction arg1, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeUnit arg2) {
        // Байткод инструкций: 91
        // Строковые константы: "direction must be NEXT or LAST"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.FormattedStringBuilder.<init>, com.ibm.icu.impl.number.DecimalQuantity_DualStorageBCD.<init>, com.ibm.icu.text.DecimalFormat.toNumberFormatter, com.ibm.icu.number.LocalizedNumberFormatter.formatImpl и другие...
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$Direction.LAST, com.ibm.icu.text.RelativeDateTimeFormatter$Direction.NEXT, com.ibm.icu.text.RelativeDateTimeFormatter.numberFormat, com.ibm.icu.text.RelativeDateTimeFormatter.pluralRules, com.ibm.icu.text.RelativeDateTimeFormatter.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String formatNumeric(double arg0, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeDateTimeUnit arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter.formatNumericImpl, com.ibm.icu.impl.FormattedStringBuilder.toString, com.ibm.icu.text.RelativeDateTimeFormatter.adjustForContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.RelativeDateTimeFormatter$FormattedRelativeDateTime formatNumericToValue(double arg0, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeDateTimeUnit arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter.checkNoAdjustForContext, com.ibm.icu.text.RelativeDateTimeFormatter.formatNumericImpl, com.ibm.icu.text.RelativeDateTimeFormatter$FormattedRelativeDateTime.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.ibm.icu.impl.FormattedStringBuilder formatNumericImpl(double arg0, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeDateTimeUnit arg1) {
        // Байткод инструкций: 62
        // Строковые константы: "formatNumeric does not current..."
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter$RelativeDateTimeUnit.ordinal, java.lang.UnsupportedOperationException.<init>, java.lang.Double.compare, com.ibm.icu.text.RelativeDateTimeFormatter.formatImpl и другие...
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$RelativeUnit.SECONDS, com.ibm.icu.text.RelativeDateTimeFormatter$1.$SwitchMap$com$ibm$icu$text$RelativeDateTimeFormatter$RelativeDateTimeUnit, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeUnit.YEARS, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeUnit.QUARTERS, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeUnit.MONTHS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(com.ibm.icu.text.RelativeDateTimeFormatter$Direction arg0, com.ibm.icu.text.RelativeDateTimeFormatter$AbsoluteUnit arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter.formatAbsoluteImpl, com.ibm.icu.text.RelativeDateTimeFormatter.adjustForContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.RelativeDateTimeFormatter$FormattedRelativeDateTime formatToValue(com.ibm.icu.text.RelativeDateTimeFormatter$Direction arg0, com.ibm.icu.text.RelativeDateTimeFormatter$AbsoluteUnit arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter.checkNoAdjustForContext, com.ibm.icu.text.RelativeDateTimeFormatter.formatAbsoluteImpl, com.ibm.icu.impl.FormattedStringBuilder.<init>, com.ibm.icu.impl.FormattedStringBuilder.append, com.ibm.icu.text.RelativeDateTimeFormatter$FormattedRelativeDateTime.<init>
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$Field.LITERAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String formatAbsoluteImpl(com.ibm.icu.text.RelativeDateTimeFormatter$Direction arg0, com.ibm.icu.text.RelativeDateTimeFormatter$AbsoluteUnit arg1) {
        // Байткод инструкций: 60
        // Строковые константы: "NOW can only accept direction ..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.RelativeDateTimeFormatter$AbsoluteUnit.ordinal, com.ibm.icu.text.RelativeDateTimeFormatter$Style.ordinal, com.ibm.icu.text.DateFormatSymbols.getWeekdays, com.ibm.icu.text.RelativeDateTimeFormatter.getAbsoluteUnitString и другие...
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$AbsoluteUnit.NOW, com.ibm.icu.text.RelativeDateTimeFormatter$Direction.PLAIN, com.ibm.icu.text.RelativeDateTimeFormatter$AbsoluteUnit.SUNDAY, com.ibm.icu.text.RelativeDateTimeFormatter$AbsoluteUnit.SATURDAY, com.ibm.icu.text.RelativeDateTimeFormatter.dateFormatSymbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String format(double arg0, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeDateTimeUnit arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter.formatRelativeImpl, java.lang.CharSequence.toString, com.ibm.icu.text.RelativeDateTimeFormatter.adjustForContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.RelativeDateTimeFormatter$FormattedRelativeDateTime formatToValue(double arg0, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeDateTimeUnit arg1) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter.checkNoAdjustForContext, com.ibm.icu.text.RelativeDateTimeFormatter.formatRelativeImpl, com.ibm.icu.impl.FormattedStringBuilder.<init>, com.ibm.icu.impl.FormattedStringBuilder.append, com.ibm.icu.text.RelativeDateTimeFormatter$FormattedRelativeDateTime.<init>
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$Field.LITERAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.CharSequence formatRelativeImpl(double arg0, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeDateTimeUnit arg1) {
        // Байткод инструкций: 161
        // Числовые константы: -2.1, 2.1, 100.0, 0.5, 0.5
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter$RelativeDateTimeUnit.ordinal, com.ibm.icu.text.RelativeDateTimeFormatter.formatAbsoluteImpl, java.lang.String.length, com.ibm.icu.text.RelativeDateTimeFormatter.formatNumericImpl и другие...
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$Direction.THIS, com.ibm.icu.text.RelativeDateTimeFormatter$Direction.LAST_2, com.ibm.icu.text.RelativeDateTimeFormatter$Direction.LAST, com.ibm.icu.text.RelativeDateTimeFormatter$Direction.NEXT, com.ibm.icu.text.RelativeDateTimeFormatter$Direction.NEXT_2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getAbsoluteUnitString(com.ibm.icu.text.RelativeDateTimeFormatter$Style arg0, com.ibm.icu.text.RelativeDateTimeFormatter$AbsoluteUnit arg1, com.ibm.icu.text.RelativeDateTimeFormatter$Direction arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.EnumMap.get, com.ibm.icu.text.RelativeDateTimeFormatter$Style.ordinal
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter.qualitativeUnitMap, com.ibm.icu.text.RelativeDateTimeFormatter.fallbackCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String combineDateAndTime(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.impl.SimpleFormatterImpl.formatCompiledPattern
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter.combinedDateAndTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.NumberFormat getNumberFormat() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.NumberFormat.clone
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter.numberFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.DisplayContext getCapitalizationContext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter.capitalizationContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.RelativeDateTimeFormatter$Style getFormatStyle() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String adjustForContext(java.lang.String arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.String.length, com.ibm.icu.lang.UCharacter.codePointAt, com.ibm.icu.lang.UCharacter.isLowerCase, com.ibm.icu.lang.UCharacter.toTitleCase
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter.breakIterator, com.ibm.icu.text.RelativeDateTimeFormatter.locale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkNoAdjustForContext() {
        // Байткод инструкций: 10
        // Строковые константы: "Capitalization context is not ..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter.breakIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private RelativeDateTimeFormatter(java.util.EnumMap arg0, java.util.EnumMap arg1, java.lang.String arg2, com.ibm.icu.text.PluralRules arg3, com.ibm.icu.text.NumberFormat arg4, com.ibm.icu.text.RelativeDateTimeFormatter$Style arg5, com.ibm.icu.text.DisplayContext arg6, com.ibm.icu.text.BreakIterator arg7, com.ibm.icu.util.ULocale arg8) {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.DisplayContext.type, com.ibm.icu.text.DisplayContext.toString, java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.DateFormatSymbols.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter.styleToDateFormatSymbolsWidth, com.ibm.icu.text.RelativeDateTimeFormatter.qualitativeUnitMap, com.ibm.icu.text.RelativeDateTimeFormatter.patternMap, com.ibm.icu.text.RelativeDateTimeFormatter.combinedDateAndTime, com.ibm.icu.text.RelativeDateTimeFormatter.pluralRules
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String getRelativeUnitPluralPattern(com.ibm.icu.text.RelativeDateTimeFormatter$Style arg0, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeUnit arg1, int arg2, com.ibm.icu.impl.StandardPlural arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter.getRelativeUnitPattern
        // Доступ к полям: com.ibm.icu.impl.StandardPlural.OTHER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String getRelativeUnitPattern(com.ibm.icu.text.RelativeDateTimeFormatter$Style arg0, com.ibm.icu.text.RelativeDateTimeFormatter$RelativeUnit arg1, int arg2, com.ibm.icu.impl.StandardPlural arg3) {
        // Байткод инструкций: 41
        // Вызовы методов: com.ibm.icu.impl.StandardPlural.ordinal, java.util.EnumMap.get, com.ibm.icu.text.RelativeDateTimeFormatter$Style.ordinal
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter.patternMap, com.ibm.icu.text.RelativeDateTimeFormatter.fallbackCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.ibm.icu.text.RelativeDateTimeFormatter$Direction keyToDirection(com.ibm.icu.impl.UResource$Key arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "-2", "-1", "0" и еще 2
        // Вызовы методов: com.ibm.icu.impl.UResource$Key.contentEquals
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter$Direction.LAST_2, com.ibm.icu.text.RelativeDateTimeFormatter$Direction.LAST, com.ibm.icu.text.RelativeDateTimeFormatter$Direction.THIS, com.ibm.icu.text.RelativeDateTimeFormatter$Direction.NEXT, com.ibm.icu.text.RelativeDateTimeFormatter$Direction.NEXT_2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.RelativeDateTimeFormatter$Direction access$100(com.ibm.icu.impl.UResource$Key arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.RelativeDateTimeFormatter.keyToDirection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.ibm.icu.text.RelativeDateTimeFormatter$Style[] access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: com.ibm.icu.text.RelativeDateTimeFormatter.fallbackCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

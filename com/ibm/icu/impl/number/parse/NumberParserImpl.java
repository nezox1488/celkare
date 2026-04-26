package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/NumberParserImpl.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class NumberParserImpl {

    // ========== ПОЛЯ ==========
    private final int parseFlags;
    private final java.util.List matchers;
    private boolean frozen;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.number.parse.NumberParserImpl createSimpleParser(com.ibm.icu.util.ULocale arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 108
        // Строковые константы: "USD", "@"
        // Вызовы методов: com.ibm.icu.impl.number.parse.NumberParserImpl.<init>, com.ibm.icu.util.Currency.getInstance, com.ibm.icu.text.DecimalFormatSymbols.getInstance, com.ibm.icu.impl.number.parse.IgnorablesMatcher.getInstance, com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory.currency, com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory.symbols, com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory.ignorables, com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory.locale, com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory.parseFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Number parseStatic(java.lang.String arg0, java.text.ParsePosition arg1, com.ibm.icu.impl.number.DecimalFormatProperties arg2, com.ibm.icu.text.DecimalFormatSymbols arg3) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.impl.number.parse.NumberParserImpl.createParserFromProperties, com.ibm.icu.impl.number.parse.ParsedNumber.<init>, com.ibm.icu.impl.number.parse.NumberParserImpl.parse, com.ibm.icu.impl.number.parse.ParsedNumber.success, java.text.ParsePosition.setIndex
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.charEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.util.CurrencyAmount parseStaticCurrency(java.lang.String arg0, java.text.ParsePosition arg1, com.ibm.icu.impl.number.DecimalFormatProperties arg2, com.ibm.icu.text.DecimalFormatSymbols arg3) {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.impl.number.parse.NumberParserImpl.createParserFromProperties, com.ibm.icu.impl.number.parse.ParsedNumber.<init>, com.ibm.icu.impl.number.parse.NumberParserImpl.parse, com.ibm.icu.impl.number.parse.ParsedNumber.success, java.text.ParsePosition.setIndex
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.charEnd, com.ibm.icu.impl.number.parse.NumberParserImpl.$assertionsDisabled, com.ibm.icu.impl.number.parse.ParsedNumber.currencyCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.number.parse.NumberParserImpl createDefaultParserForLocale(com.ibm.icu.util.ULocale arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "0"
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.getInstance, com.ibm.icu.impl.number.PatternStringParser.parseToProperties, com.ibm.icu.impl.number.parse.NumberParserImpl.createParserFromProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.ibm.icu.impl.number.parse.NumberParserImpl createParserFromProperties(com.ibm.icu.impl.number.DecimalFormatProperties arg0, com.ibm.icu.text.DecimalFormatSymbols arg1, boolean arg2) {
        // Байткод инструкций: 338
        // Числовые константы: 65536, 32768
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.getULocale, com.ibm.icu.impl.number.DecimalFormatProperties.getCurrencyPluralInfo, com.ibm.icu.impl.number.PropertiesAffixPatternProvider.<init>, com.ibm.icu.impl.number.CurrencyPluralInfoAffixProvider.<init>, com.ibm.icu.impl.number.DecimalFormatProperties.getCurrency и другие...
        // Доступ к полям: com.ibm.icu.impl.number.DecimalFormatProperties$ParseMode.LENIENT, com.ibm.icu.impl.number.DecimalFormatProperties$ParseMode.JAVA_COMPATIBILITY, com.ibm.icu.impl.number.DecimalFormatProperties$ParseMode.STRICT, com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory.currency, com.ibm.icu.impl.number.parse.AffixTokenMatcherFactory.symbols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public NumberParserImpl(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.NumberParserImpl.matchers, com.ibm.icu.impl.number.parse.NumberParserImpl.parseFlags, com.ibm.icu.impl.number.parse.NumberParserImpl.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addMatcher(com.ibm.icu.impl.number.parse.NumberParseMatcher arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.List.add
        // Доступ к полям: com.ibm.icu.impl.number.parse.NumberParserImpl.$assertionsDisabled, com.ibm.icu.impl.number.parse.NumberParserImpl.frozen, com.ibm.icu.impl.number.parse.NumberParserImpl.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addMatchers(java.util.Collection arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.AssertionError.<init>, java.util.List.addAll
        // Доступ к полям: com.ibm.icu.impl.number.parse.NumberParserImpl.$assertionsDisabled, com.ibm.icu.impl.number.parse.NumberParserImpl.frozen, com.ibm.icu.impl.number.parse.NumberParserImpl.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void freeze() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.number.parse.NumberParserImpl.frozen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getParseFlags() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.number.parse.NumberParserImpl.parseFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void parse(java.lang.String arg0, boolean arg1, com.ibm.icu.impl.number.parse.ParsedNumber arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.number.parse.NumberParserImpl.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void parse(java.lang.String arg0, int arg1, boolean arg2, com.ibm.icu.impl.number.parse.ParsedNumber arg3) {
        // Байткод инструкций: 90
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.String.length, com.ibm.icu.impl.StringSegment.<init>, com.ibm.icu.impl.StringSegment.adjustOffset, com.ibm.icu.impl.number.parse.NumberParserImpl.parseGreedy и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.NumberParserImpl.$assertionsDisabled, com.ibm.icu.impl.number.parse.NumberParserImpl.frozen, com.ibm.icu.impl.number.parse.NumberParserImpl.parseFlags, com.ibm.icu.impl.number.parse.NumberParserImpl.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parseGreedy(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: java.util.List.size, com.ibm.icu.impl.StringSegment.length, java.util.List.get, com.ibm.icu.impl.number.parse.NumberParseMatcher.smokeTest, com.ibm.icu.impl.StringSegment.getOffset
        // Доступ к полям: com.ibm.icu.impl.number.parse.NumberParserImpl.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parseLongestRecursive(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1, int arg2) {
        // Байткод инструкций: 104
        // Вызовы методов: com.ibm.icu.impl.StringSegment.length, com.ibm.icu.impl.number.parse.ParsedNumber.<init>, com.ibm.icu.impl.number.parse.ParsedNumber.copyFrom, com.ibm.icu.impl.StringSegment.getOffset, java.util.List.size и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.NumberParserImpl.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "<NumberParserImpl matchers=", ">"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.toString, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.number.parse.NumberParserImpl.matchers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

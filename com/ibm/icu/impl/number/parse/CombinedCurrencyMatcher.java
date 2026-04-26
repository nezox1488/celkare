package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/CombinedCurrencyMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CombinedCurrencyMatcher implements com.ibm.icu.impl.number.parse.NumberParseMatcher {

    // ========== ПОЛЯ ==========
    private final java.lang.String isoCode;
    private final java.lang.String currency1;
    private final java.lang.String currency2;
    private final java.lang.String[] localLongNames;
    private final java.lang.String afterPrefixInsert;
    private final java.lang.String beforeSuffixInsert;
    private final com.ibm.icu.impl.TextTrieMap longNameTrie;
    private final com.ibm.icu.impl.TextTrieMap symbolTrie;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher getInstance(com.ibm.icu.util.Currency arg0, com.ibm.icu.text.DecimalFormatSymbols arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CombinedCurrencyMatcher(com.ibm.icu.util.Currency arg0, com.ibm.icu.text.DecimalFormatSymbols arg1, int arg2) {
        // Байткод инструкций: 87
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.util.Currency.getSubtype, com.ibm.icu.text.DecimalFormatSymbols.getULocale, com.ibm.icu.util.Currency.getSymbol, com.ibm.icu.util.Currency.getCurrencyCode и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.isoCode, com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.currency1, com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.currency2, com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.afterPrefixInsert, com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.beforeSuffixInsert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1) {
        // Байткод инструкций: 106
        // Вызовы методов: com.ibm.icu.impl.StringSegment.getOffset, com.ibm.icu.impl.number.parse.ParsedNumber.seenNumber, java.lang.String.isEmpty, com.ibm.icu.impl.StringSegment.getCommonPrefixLength, java.lang.String.length и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.currencyCode, com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.beforeSuffixInsert, com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.afterPrefixInsert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean matchCurrency(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1) {
        // Байткод инструкций: 226
        // Вызовы методов: java.lang.String.isEmpty, com.ibm.icu.impl.StringSegment.getCaseSensitivePrefixLength, com.ibm.icu.impl.StringSegment.length, java.lang.String.length, com.ibm.icu.impl.StringSegment.adjustOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.currency1, com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.isoCode, com.ibm.icu.impl.number.parse.ParsedNumber.currencyCode, com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.currency2, com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.longNameTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean smokeTest(com.ibm.icu.impl.StringSegment arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void postProcess(com.ibm.icu.impl.number.parse.ParsedNumber arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "<CombinedCurrencyMatcher ", ">"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.number.parse.CombinedCurrencyMatcher.isoCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

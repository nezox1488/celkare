package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/PercentMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PercentMatcher extends com.ibm.icu.impl.number.parse.SymbolMatcher {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.impl.number.parse.PercentMatcher DEFAULT;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.number.parse.PercentMatcher getInstance(com.ibm.icu.text.DecimalFormatSymbols arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.getPercentString, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.impl.number.parse.PercentMatcher.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.PercentMatcher.DEFAULT, com.ibm.icu.impl.number.parse.PercentMatcher.uniSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PercentMatcher(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.number.parse.SymbolMatcher.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.PercentMatcher.DEFAULT, com.ibm.icu.impl.number.parse.PercentMatcher.uniSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private PercentMatcher() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.parse.SymbolMatcher.<init>
        // Доступ к полям: com.ibm.icu.impl.StaticUnicodeSets$Key.PERCENT_SIGN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isDisabled(com.ibm.icu.impl.number.parse.ParsedNumber arg0) {
        // Байткод инструкций: 12
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void accept(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.number.parse.ParsedNumber.setCharsConsumed
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "<PercentMatcher>"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

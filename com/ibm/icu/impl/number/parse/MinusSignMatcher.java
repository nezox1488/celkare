package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/MinusSignMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MinusSignMatcher extends com.ibm.icu.impl.number.parse.SymbolMatcher {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.impl.number.parse.MinusSignMatcher DEFAULT;
    private static final com.ibm.icu.impl.number.parse.MinusSignMatcher DEFAULT_ALLOW_TRAILING;
    private final boolean allowTrailing;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.number.parse.MinusSignMatcher getInstance(com.ibm.icu.text.DecimalFormatSymbols arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.getMinusSignString, com.ibm.icu.impl.number.parse.ParsingUtils.safeContains, com.ibm.icu.impl.number.parse.MinusSignMatcher.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.MinusSignMatcher.DEFAULT, com.ibm.icu.impl.number.parse.MinusSignMatcher.uniSet, com.ibm.icu.impl.number.parse.MinusSignMatcher.DEFAULT_ALLOW_TRAILING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private MinusSignMatcher(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.number.parse.SymbolMatcher.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.MinusSignMatcher.DEFAULT, com.ibm.icu.impl.number.parse.MinusSignMatcher.uniSet, com.ibm.icu.impl.number.parse.MinusSignMatcher.allowTrailing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private MinusSignMatcher(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.number.parse.SymbolMatcher.<init>
        // Доступ к полям: com.ibm.icu.impl.StaticUnicodeSets$Key.MINUS_SIGN, com.ibm.icu.impl.number.parse.MinusSignMatcher.allowTrailing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isDisabled(com.ibm.icu.impl.number.parse.ParsedNumber arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.number.parse.ParsedNumber.seenNumber
        // Доступ к полям: com.ibm.icu.impl.number.parse.MinusSignMatcher.allowTrailing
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
        // Строковые константы: "<MinusSignMatcher>"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

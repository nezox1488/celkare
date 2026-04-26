package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/PlusSignMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class PlusSignMatcher extends com.ibm.icu.impl.number.parse.SymbolMatcher {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.impl.number.parse.PlusSignMatcher DEFAULT;
    private static final com.ibm.icu.impl.number.parse.PlusSignMatcher DEFAULT_ALLOW_TRAILING;
    private final boolean allowTrailing;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.number.parse.PlusSignMatcher getInstance(com.ibm.icu.text.DecimalFormatSymbols arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.getPlusSignString, com.ibm.icu.impl.number.parse.ParsingUtils.safeContains, com.ibm.icu.impl.number.parse.PlusSignMatcher.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.PlusSignMatcher.DEFAULT, com.ibm.icu.impl.number.parse.PlusSignMatcher.uniSet, com.ibm.icu.impl.number.parse.PlusSignMatcher.DEFAULT_ALLOW_TRAILING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PlusSignMatcher(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.number.parse.SymbolMatcher.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.PlusSignMatcher.DEFAULT, com.ibm.icu.impl.number.parse.PlusSignMatcher.uniSet, com.ibm.icu.impl.number.parse.PlusSignMatcher.allowTrailing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private PlusSignMatcher(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.number.parse.SymbolMatcher.<init>
        // Доступ к полям: com.ibm.icu.impl.StaticUnicodeSets$Key.PLUS_SIGN, com.ibm.icu.impl.number.parse.PlusSignMatcher.allowTrailing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isDisabled(com.ibm.icu.impl.number.parse.ParsedNumber arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.number.parse.ParsedNumber.seenNumber
        // Доступ к полям: com.ibm.icu.impl.number.parse.PlusSignMatcher.allowTrailing
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void accept(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.number.parse.ParsedNumber.setCharsConsumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "<PlusSignMatcher>"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

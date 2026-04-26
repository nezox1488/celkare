package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/NanMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class NanMatcher extends com.ibm.icu.impl.number.parse.SymbolMatcher {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.impl.number.parse.NanMatcher DEFAULT;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.number.parse.NanMatcher getInstance(com.ibm.icu.text.DecimalFormatSymbols arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.DecimalFormatSymbols.getNaN, java.lang.String.equals, com.ibm.icu.impl.number.parse.NanMatcher.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.NanMatcher.DEFAULT, com.ibm.icu.impl.number.parse.NanMatcher.string
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private NanMatcher(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.number.parse.SymbolMatcher.<init>
        // Доступ к полям: com.ibm.icu.text.UnicodeSet.EMPTY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isDisabled(com.ibm.icu.impl.number.parse.ParsedNumber arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.number.parse.ParsedNumber.seenNumber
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
        // Строковые константы: "<NanMatcher>"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

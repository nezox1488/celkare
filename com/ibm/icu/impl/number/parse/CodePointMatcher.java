package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/CodePointMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CodePointMatcher implements com.ibm.icu.impl.number.parse.NumberParseMatcher {

    // ========== ПОЛЯ ==========
    private final int field59;

    // ========== МЕТОДЫ ==========

    public static com.ibm.icu.impl.number.parse.CodePointMatcher getInstance(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.number.parse.CodePointMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CodePointMatcher(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.CodePointMatcher.cp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(com.ibm.icu.impl.StringSegment arg0, com.ibm.icu.impl.number.parse.ParsedNumber arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.impl.StringSegment.startsWith, com.ibm.icu.impl.StringSegment.adjustOffsetByCodePoint, com.ibm.icu.impl.number.parse.ParsedNumber.setCharsConsumed
        // Доступ к полям: com.ibm.icu.impl.number.parse.CodePointMatcher.cp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean smokeTest(com.ibm.icu.impl.StringSegment arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.StringSegment.startsWith
        // Доступ к полям: com.ibm.icu.impl.number.parse.CodePointMatcher.cp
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
        // Байткод инструкций: 13
        // Строковые константы: "<CodePointMatcher U+", ">"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toHexString, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.number.parse.CodePointMatcher.cp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

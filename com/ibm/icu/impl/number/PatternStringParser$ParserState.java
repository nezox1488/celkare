package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/PatternStringParser$ParserState.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class PatternStringParser$ParserState {

    // ========== ПОЛЯ ==========
    final java.lang.String pattern;
    int offset;

    // ========== МЕТОДЫ ==========

    PatternStringParser$ParserState(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParserState.pattern, com.ibm.icu.impl.number.PatternStringParser$ParserState.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int peek() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.length, java.lang.String.codePointAt
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParserState.offset, com.ibm.icu.impl.number.PatternStringParser$ParserState.pattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int next() {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.impl.number.PatternStringParser$ParserState.peek, java.lang.Character.charCount
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParserState.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    java.lang.IllegalArgumentException toParseException(java.lang.String arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Malformed pattern for ICU Deci...", "": ", " at position "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.impl.number.PatternStringParser$ParserState.pattern, com.ibm.icu.impl.number.PatternStringParser$ParserState.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

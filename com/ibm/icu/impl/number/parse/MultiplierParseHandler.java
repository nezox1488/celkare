package com.ibm.icu.impl.number.parse;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/parse/MultiplierParseHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MultiplierParseHandler extends com.ibm.icu.impl.number.parse.ValidationMatcher {

    // ========== ПОЛЯ ==========
    private final com.ibm.icu.number.Scale multiplier;

    // ========== МЕТОДЫ ==========

    public MultiplierParseHandler(com.ibm.icu.number.Scale arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.impl.number.parse.ValidationMatcher.<init>
        // Доступ к полям: com.ibm.icu.impl.number.parse.MultiplierParseHandler.multiplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void postProcess(com.ibm.icu.impl.number.parse.ParsedNumber arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.number.Scale.applyReciprocalTo
        // Доступ к полям: com.ibm.icu.impl.number.parse.ParsedNumber.quantity, com.ibm.icu.impl.number.parse.MultiplierParseHandler.multiplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Строковые константы: "<MultiplierHandler ", ">"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.impl.number.parse.MultiplierParseHandler.multiplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

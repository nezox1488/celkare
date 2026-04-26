package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/CharMatcher$Digit.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharMatcher$Digit extends com.google.common.base.CharMatcher$RangesMatcher {

    // ========== ПОЛЯ ==========
    private static final java.lang.String ZEROES = "0??????????????????????????????";
    static final com.google.common.base.CharMatcher$Digit INSTANCE;

    // ========== МЕТОДЫ ==========

    private static char[] zeroes() {
        // Байткод инструкций: 3
        // Строковые константы: "0?????????????????????????????..."
        // Вызовы методов: java.lang.String.toCharArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static char[] nines() {
        // Байткод инструкций: 25
        // Строковые константы: "0?????????????????????????????...", "0?????????????????????????????...", "0?????????????????????????????..."
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private CharMatcher$Digit() {
        // Байткод инструкций: 6
        // Строковые константы: "CharMatcher.digit()"
        // Вызовы методов: com.google.common.base.CharMatcher$Digit.zeroes, com.google.common.base.CharMatcher$Digit.nines, com.google.common.base.CharMatcher$RangesMatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

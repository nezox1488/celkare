package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/ScientificNumberFormatter$SuperscriptStyle.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class ScientificNumberFormatter$SuperscriptStyle extends com.ibm.icu.text.ScientificNumberFormatter$Style {

    // ========== ПОЛЯ ==========
    private static final char[] SUPERSCRIPT_DIGITS;
    private static final char SUPERSCRIPT_PLUS_SIGN = 8314;
    private static final char SUPERSCRIPT_MINUS_SIGN = 8315;

    // ========== МЕТОДЫ ==========

    private ScientificNumberFormatter$SuperscriptStyle() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.ScientificNumberFormatter$Style.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.String format(java.text.AttributedCharacterIterator arg0, java.lang.String arg1) {
        // Байткод инструкций: 147
        // Числовые константы: 65535
        // Вызовы методов: java.lang.StringBuilder.<init>, java.text.AttributedCharacterIterator.first, java.text.AttributedCharacterIterator.current, java.text.AttributedCharacterIterator.getAttributes, java.util.Map.containsKey и другие...
        // Доступ к полям: com.ibm.icu.text.NumberFormat$Field.EXPONENT_SYMBOL, com.ibm.icu.text.NumberFormat$Field.EXPONENT_SIGN, com.ibm.icu.impl.StaticUnicodeSets$Key.MINUS_SIGN, com.ibm.icu.impl.StaticUnicodeSets$Key.PLUS_SIGN, com.ibm.icu.text.NumberFormat$Field.EXPONENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void copyAsSuperscript(java.text.AttributedCharacterIterator arg0, int arg1, int arg2, java.lang.StringBuilder arg3) {
        // Байткод инструкций: 38
        // Вызовы методов: java.text.AttributedCharacterIterator.getIndex, java.text.AttributedCharacterIterator.setIndex, com.ibm.icu.text.ScientificNumberFormatter$SuperscriptStyle.char32AtAndAdvance, com.ibm.icu.lang.UCharacter.digit, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.ibm.icu.text.ScientificNumberFormatter$SuperscriptStyle.SUPERSCRIPT_DIGITS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int char32AtAndAdvance(java.text.AttributedCharacterIterator arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.text.AttributedCharacterIterator.current, java.text.AttributedCharacterIterator.next, com.ibm.icu.lang.UCharacter.isHighSurrogate, com.ibm.icu.lang.UCharacter.isLowSurrogate, com.ibm.icu.lang.UCharacter.toCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    ScientificNumberFormatter$SuperscriptStyle(com.ibm.icu.text.ScientificNumberFormatter$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.text.ScientificNumberFormatter$SuperscriptStyle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

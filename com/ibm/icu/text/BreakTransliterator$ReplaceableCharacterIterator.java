package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/BreakTransliterator$ReplaceableCharacterIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class BreakTransliterator$ReplaceableCharacterIterator implements java.text.CharacterIterator {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.Replaceable text;
    private int begin;
    private int end;
    private int pos;

    // ========== МЕТОДЫ ==========

    public BreakTransliterator$ReplaceableCharacterIterator(com.ibm.icu.text.Replaceable arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 51
        // Строковые константы: "Invalid substring range", "Invalid position"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, com.ibm.icu.text.Replaceable.length, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.text, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.begin, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.end, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setText(com.ibm.icu.text.Replaceable arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.text.Replaceable.length
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.text, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.begin, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.end, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char first() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.current
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.begin, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char last() {
        // Байткод инструкций: 21
        // Вызовы методов: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.current
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.end, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.begin, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char setIndex(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Invalid index"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.current
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.begin, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.end, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char current() {
        // Байткод инструкций: 19
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.text.Replaceable.charAt
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.pos, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.begin, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.end, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char next() {
        // Байткод инструкций: 26
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.text.Replaceable.charAt
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.pos, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.end, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char previous() {
        // Байткод инструкций: 20
        // Числовые константы: 65535
        // Вызовы методов: com.ibm.icu.text.Replaceable.charAt
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.pos, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.begin, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int getBeginIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.begin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getEndIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.hashCode, java.lang.Object.equals и другие...
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.text, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.pos, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.begin, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.text, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.pos, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.begin, com.ibm.icu.text.BreakTransliterator$ReplaceableCharacterIterator.end
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

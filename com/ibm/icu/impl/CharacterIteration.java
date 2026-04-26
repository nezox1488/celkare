package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/CharacterIteration.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CharacterIteration {

    // ========== ПОЛЯ ==========
    public static final int DONE32 = 2147483647;

    // ========== МЕТОДЫ ==========

    private CharacterIteration() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int next32(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 46
        // Числовые константы: 55296, 56319, 56320, 57343, 55296 и еще 2
        // Вызовы методов: java.text.CharacterIterator.current, java.text.CharacterIterator.next, java.text.CharacterIterator.previous, com.ibm.icu.impl.CharacterIteration.nextTrail32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int nextTrail32(java.text.CharacterIterator arg0, int arg1) {
        // Байткод инструкций: 42
        // Числовые константы: 65535, 2147483647, 56319, 55296, 56320 и еще 1
        // Вызовы методов: java.text.CharacterIterator.getIndex, java.text.CharacterIterator.getEndIndex, java.text.CharacterIterator.next, com.ibm.icu.text.UTF16.isTrailSurrogate, java.text.CharacterIterator.previous
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int previous32(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 47
        // Числовые константы: 2147483647, 55296, 56320, 65536
        // Вызовы методов: java.text.CharacterIterator.getIndex, java.text.CharacterIterator.getBeginIndex, java.text.CharacterIterator.previous, com.ibm.icu.text.UTF16.isTrailSurrogate, com.ibm.icu.text.UTF16.isLeadSurrogate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int current32(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 52
        // Числовые константы: 55296, 55296, 56320, 65536, 65535 и еще 1
        // Вызовы методов: java.text.CharacterIterator.current, com.ibm.icu.text.UTF16.isLeadSurrogate, java.text.CharacterIterator.next, java.text.CharacterIterator.previous, com.ibm.icu.text.UTF16.isTrailSurrogate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

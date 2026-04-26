package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/BytesDictionaryMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class BytesDictionaryMatcher extends com.ibm.icu.text.DictionaryMatcher {

    // ========== ПОЛЯ ==========
    private final byte[] characters;
    private final int transform;

    // ========== МЕТОДЫ ==========

    public BytesDictionaryMatcher(byte[] arg0, int arg1) {
        // Байткод инструкций: 20
        // Числовые константы: 2130706432, 16777216
        // Вызовы методов: com.ibm.icu.text.DictionaryMatcher.<init>, com.ibm.icu.impl.Assert.assrt
        // Доступ к полям: com.ibm.icu.text.BytesDictionaryMatcher.characters, com.ibm.icu.text.BytesDictionaryMatcher.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int transform(int arg0) {
        // Байткод инструкций: 30
        // Числовые константы: 2097151
        // Доступ к полям: com.ibm.icu.text.BytesDictionaryMatcher.transform
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int matches(java.text.CharacterIterator arg0, int arg1, int[] arg2, int[] arg3, int arg4, int[] arg5) {
        // Байткод инструкций: 88
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getInstance, com.ibm.icu.util.BytesTrie.<init>, com.ibm.icu.text.UCharacterIterator.nextCodePoint, com.ibm.icu.text.BytesDictionaryMatcher.transform, com.ibm.icu.util.BytesTrie.first и другие...
        // Доступ к полям: com.ibm.icu.text.BytesDictionaryMatcher.characters, com.ibm.icu.util.BytesTrie$Result.FINAL_VALUE, com.ibm.icu.util.BytesTrie$Result.NO_MATCH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getType() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

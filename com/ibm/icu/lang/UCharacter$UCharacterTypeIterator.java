package com.ibm.icu.lang;

// Декомпилировано с демаппингом из: com/ibm/icu/lang/UCharacter$UCharacterTypeIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class UCharacter$UCharacterTypeIterator implements com.ibm.icu.util.RangeValueIterator {

    // ========== ПОЛЯ ==========
    private java.util.Iterator trieIterator;
    private com.ibm.icu.impl.Trie2$Range range;
    private static final com.ibm.icu.lang.UCharacter$UCharacterTypeIterator$MaskType MASK_TYPE;

    // ========== МЕТОДЫ ==========

    UCharacter$UCharacterTypeIterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.lang.UCharacter$UCharacterTypeIterator.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean next(com.ibm.icu.util.RangeValueIterator$Element arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.ibm.icu.lang.UCharacter$UCharacterTypeIterator.trieIterator, com.ibm.icu.lang.UCharacter$UCharacterTypeIterator.range, com.ibm.icu.impl.Trie2$Range.leadSurrogate, com.ibm.icu.impl.Trie2$Range.startCodePoint, com.ibm.icu.util.RangeValueIterator$Element.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void reset() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.Trie2_16.iterator
        // Доступ к полям: com.ibm.icu.impl.UCharacterProperty.INSTANCE, com.ibm.icu.impl.UCharacterProperty.m_trie_, com.ibm.icu.lang.UCharacter$UCharacterTypeIterator.MASK_TYPE, com.ibm.icu.lang.UCharacter$UCharacterTypeIterator.trieIterator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/MutableCodePointTrie$AllSameBlocks.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class MutableCodePointTrie$AllSameBlocks {

    // ========== ПОЛЯ ==========
    static final int NEW_UNIQUE = -1;
    static final int OVERFLOW = -2;
    private static final int CAPACITY = 32;
    private int length;
    private int mostRecent;
    private int[] indexes;
    private int[] values;
    private int[] refCounts;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    MutableCodePointTrie$AllSameBlocks() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.indexes, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.values, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.refCounts, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.mostRecent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int findOrAdd(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 95
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.mostRecent, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.values, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.refCounts, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.indexes, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void add(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 80
        // Числовые константы: 69632
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.$assertionsDisabled, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.length, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.values, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.refCounts, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.mostRecent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int findMostUsed() {
        // Байткод инструкций: 39
        // Доступ к полям: com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.length, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.refCounts, com.ibm.icu.util.MutableCodePointTrie$AllSameBlocks.indexes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

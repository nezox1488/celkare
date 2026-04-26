package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TrieIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TrieIterator implements com.ibm.icu.util.RangeValueIterator {

    // ========== ПОЛЯ ==========
    private static final int BMP_INDEX_LENGTH_ = 2048;
    private static final int LEAD_SURROGATE_MIN_VALUE_ = 55296;
    private static final int TRAIL_SURROGATE_MIN_VALUE_ = 56320;
    private static final int TRAIL_SURROGATE_COUNT_ = 1024;
    private static final int TRAIL_SURROGATE_INDEX_BLOCK_LENGTH_ = 32;
    private static final int DATA_BLOCK_LENGTH_ = 32;
    private com.ibm.icu.impl.Trie m_trie_;
    private int m_initialValue_;
    private int m_currentCodepoint_;
    private int m_nextCodepoint_;
    private int m_nextValue_;
    private int m_nextIndex_;
    private int m_nextBlock_;
    private int m_nextBlockIndex_;
    private int m_nextTrailIndexOffset_;

    // ========== МЕТОДЫ ==========

    public TrieIterator(com.ibm.icu.impl.Trie arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "Argument trie cannot be null"
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.Trie.getInitialValue, com.ibm.icu.impl.TrieIterator.extract, com.ibm.icu.impl.TrieIterator.reset
        // Доступ к полям: com.ibm.icu.impl.TrieIterator.m_trie_, com.ibm.icu.impl.TrieIterator.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean next(com.ibm.icu.util.RangeValueIterator$Element arg0) {
        // Байткод инструкций: 23
        // Числовые константы: 1114111, 65536
        // Вызовы методов: com.ibm.icu.impl.TrieIterator.calculateNextBMPElement, com.ibm.icu.impl.TrieIterator.calculateNextSupplementaryElement
        // Доступ к полям: com.ibm.icu.impl.TrieIterator.m_nextCodepoint_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void reset() {
        // Байткод инструкций: 47
        // Вызовы методов: com.ibm.icu.impl.Trie.getValue, com.ibm.icu.impl.TrieIterator.extract
        // Доступ к полям: com.ibm.icu.impl.TrieIterator.m_currentCodepoint_, com.ibm.icu.impl.TrieIterator.m_nextCodepoint_, com.ibm.icu.impl.TrieIterator.m_nextIndex_, com.ibm.icu.impl.TrieIterator.m_trie_, com.ibm.icu.impl.Trie.m_index_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int extract(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void setResult(com.ibm.icu.util.RangeValueIterator$Element arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.util.RangeValueIterator$Element.start, com.ibm.icu.util.RangeValueIterator$Element.limit, com.ibm.icu.util.RangeValueIterator$Element.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final boolean calculateNextBMPElement(com.ibm.icu.util.RangeValueIterator$Element arg0) {
        // Байткод инструкций: 98
        // Числовые константы: 65536, 55296, 56320
        // Вызовы методов: com.ibm.icu.impl.TrieIterator.checkBlockDetail, com.ibm.icu.impl.TrieIterator.setResult, com.ibm.icu.impl.TrieIterator.checkBlock и другие...
        // Доступ к полям: com.ibm.icu.impl.TrieIterator.m_nextValue_, com.ibm.icu.impl.TrieIterator.m_nextCodepoint_, com.ibm.icu.impl.TrieIterator.m_currentCodepoint_, com.ibm.icu.impl.TrieIterator.m_nextBlockIndex_, com.ibm.icu.impl.TrieIterator.m_nextIndex_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final void calculateNextSupplementaryElement(com.ibm.icu.util.RangeValueIterator$Element arg0) {
        // Байткод инструкций: 228
        // Строковые константы: "The field DataManipulate in th..."
        // Числовые константы: 56320, 56320, 56320, 1114112
        // Вызовы методов: com.ibm.icu.text.UTF16.getTrailSurrogate, com.ibm.icu.impl.TrieIterator.checkNullNextTrailIndex, com.ibm.icu.impl.TrieIterator.checkBlockDetail, com.ibm.icu.impl.TrieIterator.setResult, com.ibm.icu.impl.TrieIterator.checkTrailBlock и другие...
        // Доступ к полям: com.ibm.icu.impl.TrieIterator.m_nextValue_, com.ibm.icu.impl.TrieIterator.m_nextCodepoint_, com.ibm.icu.impl.TrieIterator.m_nextBlockIndex_, com.ibm.icu.impl.TrieIterator.m_currentCodepoint_, com.ibm.icu.impl.TrieIterator.m_nextIndex_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final boolean checkBlockDetail(int arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: com.ibm.icu.impl.Trie.getValue, com.ibm.icu.impl.TrieIterator.extract
        // Доступ к полям: com.ibm.icu.impl.TrieIterator.m_nextBlockIndex_, com.ibm.icu.impl.TrieIterator.m_trie_, com.ibm.icu.impl.TrieIterator.m_nextBlock_, com.ibm.icu.impl.TrieIterator.m_nextValue_, com.ibm.icu.impl.TrieIterator.m_nextCodepoint_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final boolean checkBlock(int arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: com.ibm.icu.impl.TrieIterator.checkBlockDetail и другие...
        // Доступ к полям: com.ibm.icu.impl.TrieIterator.m_nextBlock_, com.ibm.icu.impl.TrieIterator.m_trie_, com.ibm.icu.impl.Trie.m_index_, com.ibm.icu.impl.TrieIterator.m_nextIndex_, com.ibm.icu.impl.TrieIterator.m_nextCodepoint_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final boolean checkTrailBlock(int arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: com.ibm.icu.impl.TrieIterator.checkBlock
        // Доступ к полям: com.ibm.icu.impl.TrieIterator.m_nextTrailIndexOffset_, com.ibm.icu.impl.TrieIterator.m_nextBlockIndex_, com.ibm.icu.impl.TrieIterator.m_nextIndex_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final boolean checkNullNextTrailIndex() {
        // Байткод инструкций: 61
        // Строковые константы: "The field DataManipulate in th..."
        // Вызовы методов: com.ibm.icu.text.UTF16.getLeadSurrogate, java.lang.NullPointerException.<init>, com.ibm.icu.impl.Trie.getValue, com.ibm.icu.impl.Trie$DataManipulate.getFoldingOffset и другие...
        // Доступ к полям: com.ibm.icu.impl.TrieIterator.m_nextIndex_, com.ibm.icu.impl.TrieIterator.m_nextCodepoint_, com.ibm.icu.impl.TrieIterator.m_trie_, com.ibm.icu.impl.Trie.m_index_, com.ibm.icu.impl.Trie.m_dataManipulate_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

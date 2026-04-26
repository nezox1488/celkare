package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/TrieBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TrieBuilder {

    // ========== ПОЛЯ ==========
    public static final int DATA_BLOCK_LENGTH = 32;
    protected int[] m_index_;
    protected int m_indexLength_;
    protected int m_dataCapacity_;
    protected int m_dataLength_;
    protected boolean m_isLatin1Linear_;
    protected boolean m_isCompacted_;
    protected int[] m_map_;
    protected static final int SHIFT_ = 5;
    protected static final int MAX_INDEX_LENGTH_ = 34816;
    protected static final int BMP_INDEX_LENGTH_ = 2048;
    protected static final int SURROGATE_BLOCK_COUNT_ = 32;
    protected static final int MASK_ = 31;
    protected static final int INDEX_SHIFT_ = 2;
    protected static final int MAX_DATA_LENGTH_ = 262144;
    protected static final int OPTIONS_INDEX_SHIFT_ = 4;
    protected static final int OPTIONS_DATA_IS_32_BIT_ = 256;
    protected static final int OPTIONS_LATIN1_IS_LINEAR_ = 512;
    protected static final int DATA_GRANULARITY_ = 4;
    private static final int MAX_BUILD_TIME_DATA_LENGTH_ = 1115168;

    // ========== МЕТОДЫ ==========

    public boolean isInZeroBlock(int arg0) {
        // Байткод инструкций: 25
        // Числовые константы: 1114111
        // Доступ к полям: com.ibm.icu.impl.TrieBuilder.m_isCompacted_, com.ibm.icu.impl.TrieBuilder.m_index_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected TrieBuilder() {
        // Байткод инструкций: 20
        // Числовые константы: 34816, 34849, 34816
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.TrieBuilder.m_index_, com.ibm.icu.impl.TrieBuilder.m_map_, com.ibm.icu.impl.TrieBuilder.m_isLatin1Linear_, com.ibm.icu.impl.TrieBuilder.m_isCompacted_, com.ibm.icu.impl.TrieBuilder.m_indexLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected TrieBuilder(com.ibm.icu.impl.TrieBuilder arg0) {
        // Байткод инструкций: 52
        // Числовые константы: 34816
        // Вызовы методов: java.lang.Object.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.impl.TrieBuilder.m_index_, com.ibm.icu.impl.TrieBuilder.m_indexLength_, com.ibm.icu.impl.TrieBuilder.m_dataCapacity_, com.ibm.icu.impl.TrieBuilder.m_dataLength_, com.ibm.icu.impl.TrieBuilder.m_map_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static final boolean equal_int(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 23
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void findUnusedBlocks() {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Arrays.fill, java.lang.Math.abs
        // Доступ к полям: com.ibm.icu.impl.TrieBuilder.m_map_, com.ibm.icu.impl.TrieBuilder.m_indexLength_, com.ibm.icu.impl.TrieBuilder.m_index_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected static final int findSameIndexBlock(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: com.ibm.icu.impl.TrieBuilder.equal_int
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/Trie.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class Trie {

    // ========== ПОЛЯ ==========
    protected static final int LEAD_INDEX_OFFSET_ = 320;
    protected static final int INDEX_STAGE_1_SHIFT_ = 5;
    protected static final int INDEX_STAGE_2_SHIFT_ = 2;
    protected static final int DATA_BLOCK_LENGTH = 32;
    protected static final int INDEX_STAGE_3_MASK_ = 31;
    protected static final int SURROGATE_BLOCK_BITS = 5;
    protected static final int SURROGATE_BLOCK_COUNT = 32;
    protected static final int BMP_INDEX_LENGTH = 2048;
    protected static final int SURROGATE_MASK_ = 1023;
    protected char[] m_index_;
    protected com.ibm.icu.impl.Trie$DataManipulate m_dataManipulate_;
    protected int m_dataOffset_;
    protected int m_dataLength_;
    protected static final int HEADER_LENGTH_ = 16;
    protected static final int HEADER_OPTIONS_LATIN1_IS_LINEAR_MASK_ = 512;
    protected static final int HEADER_SIGNATURE_ = 1416784229;
    private static final int HEADER_OPTIONS_SHIFT_MASK_ = 15;
    protected static final int HEADER_OPTIONS_INDEX_SHIFT_ = 4;
    protected static final int HEADER_OPTIONS_DATA_IS_32_BIT_ = 256;
    private boolean m_isLatin1Linear_;
    private int m_options_;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public final boolean isLatin1Linear() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.Trie.m_isLatin1Linear_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.Arrays.equals
        // Доступ к полям: com.ibm.icu.impl.Trie.m_isLatin1Linear_, com.ibm.icu.impl.Trie.m_options_, com.ibm.icu.impl.Trie.m_dataLength_, com.ibm.icu.impl.Trie.m_index_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Строковые константы: "hashCode not designed"
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.Trie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getSerializedDataSize() {
        // Байткод инструкций: 34
        // Вызовы методов: com.ibm.icu.impl.Trie.isCharTrie, com.ibm.icu.impl.Trie.isIntTrie
        // Доступ к полям: com.ibm.icu.impl.Trie.m_dataOffset_, com.ibm.icu.impl.Trie.m_dataLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected Trie(java.nio.ByteBuffer arg0, com.ibm.icu.impl.Trie$DataManipulate arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "ICU data file error: Trie head..."
        // Вызовы методов: java.lang.Object.<init>, java.nio.ByteBuffer.getInt, com.ibm.icu.impl.Trie.checkHeader, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.Trie$DefaultGetFoldingOffset.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.Trie.m_options_, com.ibm.icu.impl.Trie.m_dataManipulate_, com.ibm.icu.impl.Trie.m_isLatin1Linear_, com.ibm.icu.impl.Trie.m_dataOffset_, com.ibm.icu.impl.Trie.m_dataLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Trie(char[] arg0, int arg1, com.ibm.icu.impl.Trie$DataManipulate arg2) {
        // Байткод инструкций: 40
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.impl.Trie$DefaultGetFoldingOffset.<init>
        // Доступ к полям: com.ibm.icu.impl.Trie.m_options_, com.ibm.icu.impl.Trie.m_dataManipulate_, com.ibm.icu.impl.Trie.m_isLatin1Linear_, com.ibm.icu.impl.Trie.m_index_, com.ibm.icu.impl.Trie.m_dataOffset_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int getSurrogateOffset(char arg0, char arg1);

    protected abstract int getValue(int arg0);

    protected abstract int getInitialValue();

    protected final int getRawOffset(int arg0, char arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: com.ibm.icu.impl.Trie.m_index_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int getBMPOffset(char arg0) {
        // Байткод инструкций: 18
        // Числовые константы: 55296, 56319
        // Вызовы методов: com.ibm.icu.impl.Trie.getRawOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int getLeadOffset(char arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.Trie.getRawOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int getCodePointOffset(int arg0) {
        // Байткод инструкций: 39
        // Числовые константы: 55296, 65536, 1114111
        // Вызовы методов: com.ibm.icu.impl.Trie.getRawOffset, com.ibm.icu.impl.Trie.getBMPOffset, com.ibm.icu.text.UTF16.getLeadSurrogate, com.ibm.icu.impl.Trie.getSurrogateOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void unserialize(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getChars
        // Доступ к полям: com.ibm.icu.impl.Trie.m_dataOffset_, com.ibm.icu.impl.Trie.m_index_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final boolean isIntTrie() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.Trie.m_options_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final boolean isCharTrie() {
        // Байткод инструкций: 11
        // Доступ к полям: com.ibm.icu.impl.Trie.m_options_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final boolean checkHeader(int arg0) {
        // Байткод инструкций: 26
        // Числовые константы: 1416784229
        // Доступ к полям: com.ibm.icu.impl.Trie.m_options_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/IntTrieBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class IntTrieBuilder extends com.ibm.icu.impl.TrieBuilder {

    // ========== ПОЛЯ ==========
    protected int[] m_data_;
    protected int m_initialValue_;
    private int m_leadUnitValue_;

    // ========== МЕТОДЫ ==========

    public IntTrieBuilder(com.ibm.icu.impl.IntTrieBuilder arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.impl.TrieBuilder.<init>, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_dataCapacity_, com.ibm.icu.impl.IntTrieBuilder.m_data_, com.ibm.icu.impl.IntTrieBuilder.m_dataLength_, com.ibm.icu.impl.IntTrieBuilder.m_initialValue_, com.ibm.icu.impl.IntTrieBuilder.m_leadUnitValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntTrieBuilder(int[] arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 73
        // Строковые константы: "Argument maxdatalength is too ..."
        // Вызовы методов: com.ibm.icu.impl.TrieBuilder.<init>, java.lang.IllegalArgumentException.<init>, java.util.Arrays.fill и другие...
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_data_, com.ibm.icu.impl.IntTrieBuilder.m_index_, com.ibm.icu.impl.IntTrieBuilder.m_dataLength_, com.ibm.icu.impl.IntTrieBuilder.m_initialValue_, com.ibm.icu.impl.IntTrieBuilder.m_leadUnitValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getValue(int arg0) {
        // Байткод инструкций: 29
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.Math.abs
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_isCompacted_, com.ibm.icu.impl.IntTrieBuilder.m_index_, com.ibm.icu.impl.IntTrieBuilder.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getValue(int arg0, boolean[] arg1) {
        // Байткод инструкций: 49
        // Числовые константы: 1114111
        // Вызовы методов: java.lang.Math.abs
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_isCompacted_, com.ibm.icu.impl.IntTrieBuilder.m_index_, com.ibm.icu.impl.IntTrieBuilder.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean setValue(int arg0, int arg1) {
        // Байткод инструкций: 32
        // Числовые константы: 1114111
        // Вызовы методов: com.ibm.icu.impl.IntTrieBuilder.getDataBlock
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_isCompacted_, com.ibm.icu.impl.IntTrieBuilder.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.ibm.icu.impl.IntTrie serialize(com.ibm.icu.impl.TrieBuilder$DataManipulate arg0, com.ibm.icu.impl.Trie$DataManipulate arg1) {
        // Байткод инструкций: 94
        // Строковые константы: "Parameters can not be null", "Data length too small"
        // Числовые константы: 262144
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.IntTrieBuilder.compact, com.ibm.icu.impl.IntTrieBuilder.fold, java.lang.ArrayIndexOutOfBoundsException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_isCompacted_, com.ibm.icu.impl.IntTrieBuilder.m_dataLength_, com.ibm.icu.impl.IntTrieBuilder.m_indexLength_, com.ibm.icu.impl.IntTrieBuilder.m_index_, com.ibm.icu.impl.IntTrieBuilder.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int serialize(java.io.OutputStream arg0, boolean arg1, com.ibm.icu.impl.TrieBuilder$DataManipulate arg2) throws java.io.IOException {
        // Байткод инструкций: 199
        // Строковые константы: "Parameters can not be null", "Data length too small"
        // Числовые константы: 262144, 1416784229, 65535
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.IntTrieBuilder.compact, com.ibm.icu.impl.IntTrieBuilder.fold, java.lang.ArrayIndexOutOfBoundsException.<init>, java.io.DataOutputStream.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_isCompacted_, com.ibm.icu.impl.IntTrieBuilder.m_dataLength_, com.ibm.icu.impl.IntTrieBuilder.m_indexLength_, com.ibm.icu.impl.IntTrieBuilder.m_isLatin1Linear_, com.ibm.icu.impl.IntTrieBuilder.m_index_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean setRange(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 188
        // Числовые константы: 1114111, 1114112
        // Вызовы методов: com.ibm.icu.impl.IntTrieBuilder.getDataBlock, com.ibm.icu.impl.IntTrieBuilder.fillBlock и другие...
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_isCompacted_, com.ibm.icu.impl.IntTrieBuilder.m_initialValue_, com.ibm.icu.impl.IntTrieBuilder.m_index_, com.ibm.icu.impl.IntTrieBuilder.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int allocDataBlock() {
        // Байткод инструкций: 19
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_dataLength_, com.ibm.icu.impl.IntTrieBuilder.m_dataCapacity_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getDataBlock(int arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.impl.IntTrieBuilder.allocDataBlock, java.lang.Math.abs, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_index_, com.ibm.icu.impl.IntTrieBuilder.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void compact(boolean arg0) {
        // Байткод инструкций: 189
        // Вызовы методов: com.ibm.icu.impl.IntTrieBuilder.findUnusedBlocks, com.ibm.icu.impl.IntTrieBuilder.findSameDataBlock, com.ibm.icu.impl.IntTrieBuilder.equal_int, java.lang.Math.abs и другие...
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_isCompacted_, com.ibm.icu.impl.IntTrieBuilder.m_isLatin1Linear_, com.ibm.icu.impl.IntTrieBuilder.m_dataLength_, com.ibm.icu.impl.IntTrieBuilder.m_map_, com.ibm.icu.impl.IntTrieBuilder.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static final int findSameDataBlock(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.IntTrieBuilder.equal_int
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void fold(com.ibm.icu.impl.TrieBuilder$DataManipulate arg0) {
        // Байткод инструкций: 155
        // Строковые константы: "Internal error: Out of memory ...", "Data table overflow", "Index table overflow"
        // Числовые константы: 65536, 1114112, 34816
        // Вызовы методов: java.lang.System.arraycopy, com.ibm.icu.impl.IntTrieBuilder.allocDataBlock, java.lang.IllegalStateException.<init>, com.ibm.icu.impl.IntTrieBuilder.fillBlock, com.ibm.icu.impl.IntTrieBuilder.findSameIndexBlock и другие...
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_index_, com.ibm.icu.impl.IntTrieBuilder.m_leadUnitValue_, com.ibm.icu.impl.IntTrieBuilder.m_initialValue_, com.ibm.icu.impl.IntTrieBuilder.m_indexLength_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fillBlock(int arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 42
        // Доступ к полям: com.ibm.icu.impl.IntTrieBuilder.m_data_, com.ibm.icu.impl.IntTrieBuilder.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

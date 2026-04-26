package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/IntTrie.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class IntTrie extends com.ibm.icu.impl.Trie {

    // ========== ПОЛЯ ==========
    private int m_initialValue_;
    private int[] m_data_;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public IntTrie(java.nio.ByteBuffer arg0, com.ibm.icu.impl.Trie$DataManipulate arg1) throws java.io.IOException {
        // Байткод инструкций: 14
        // Строковые константы: "Data given does not belong to ..."
        // Вызовы методов: com.ibm.icu.impl.Trie.<init>, com.ibm.icu.impl.IntTrie.isIntTrie, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntTrie(int arg0, int arg1, com.ibm.icu.impl.Trie$DataManipulate arg2) {
        // Байткод инструкций: 82
        // Вызовы методов: com.ibm.icu.impl.Trie.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_data_, com.ibm.icu.impl.IntTrie.m_dataLength_, com.ibm.icu.impl.IntTrie.m_initialValue_, com.ibm.icu.impl.IntTrie.m_index_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getCodePointValue(int arg0) {
        // Байткод инструкций: 41
        // Числовые константы: 55296
        // Вызовы методов: com.ibm.icu.impl.IntTrie.getCodePointOffset
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_index_, com.ibm.icu.impl.IntTrie.m_data_, com.ibm.icu.impl.IntTrie.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getLeadValue(char arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.IntTrie.getLeadOffset
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getBMPValue(char arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.IntTrie.getBMPOffset
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getSurrogateValue(char arg0, char arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Argument characters do not for..."
        // Вызовы методов: com.ibm.icu.text.UTF16.isLeadSurrogate, com.ibm.icu.text.UTF16.isTrailSurrogate, java.lang.IllegalArgumentException.<init>, com.ibm.icu.impl.IntTrie.getSurrogateOffset
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_data_, com.ibm.icu.impl.IntTrie.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getTrailValue(int arg0, char arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "The field DataManipulate in th..."
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.Trie$DataManipulate.getFoldingOffset, com.ibm.icu.impl.IntTrie.getRawOffset
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_dataManipulate_, com.ibm.icu.impl.IntTrie.m_data_, com.ibm.icu.impl.IntTrie.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getLatin1LinearValue(char arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: com.ibm.icu.impl.Trie.equals, java.util.Arrays.equals
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_initialValue_, com.ibm.icu.impl.IntTrie.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Строковые константы: "hashCode not designed"
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.IntTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void unserialize(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.Trie.unserialize, com.ibm.icu.impl.ICUBinary.getInts
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_dataLength_, com.ibm.icu.impl.IntTrie.m_data_, com.ibm.icu.impl.IntTrie.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final int getSurrogateOffset(char arg0, char arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "The field DataManipulate in th..."
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.IntTrie.getLeadValue, com.ibm.icu.impl.Trie$DataManipulate.getFoldingOffset, com.ibm.icu.impl.IntTrie.getRawOffset
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_dataManipulate_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int getValue(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int getInitialValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    IntTrie(char[] arg0, int[] arg1, int arg2, int arg3, com.ibm.icu.impl.Trie$DataManipulate arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.Trie.<init>
        // Доступ к полям: com.ibm.icu.impl.IntTrie.m_data_, com.ibm.icu.impl.IntTrie.m_dataLength_, com.ibm.icu.impl.IntTrie.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

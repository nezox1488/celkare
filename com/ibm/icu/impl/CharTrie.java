package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/CharTrie.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CharTrie extends com.ibm.icu.impl.Trie {

    // ========== ПОЛЯ ==========
    private char m_initialValue_;
    private char[] m_data_;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CharTrie(java.nio.ByteBuffer arg0, com.ibm.icu.impl.Trie$DataManipulate arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Data given does not belong to ..."
        // Вызовы методов: com.ibm.icu.impl.Trie.<init>, com.ibm.icu.impl.CharTrie.isCharTrie, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharTrie(int arg0, int arg1, com.ibm.icu.impl.Trie$DataManipulate arg2) {
        // Байткод инструкций: 85
        // Вызовы методов: com.ibm.icu.impl.Trie.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.CharTrie.m_data_, com.ibm.icu.impl.CharTrie.m_dataLength_, com.ibm.icu.impl.CharTrie.m_initialValue_, com.ibm.icu.impl.CharTrie.m_index_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final char getCodePointValue(int arg0) {
        // Байткод инструкций: 41
        // Числовые константы: 55296
        // Вызовы методов: com.ibm.icu.impl.CharTrie.getCodePointOffset
        // Доступ к полям: com.ibm.icu.impl.CharTrie.m_index_, com.ibm.icu.impl.CharTrie.m_data_, com.ibm.icu.impl.CharTrie.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public final char getLeadValue(char arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.CharTrie.getLeadOffset
        // Доступ к полям: com.ibm.icu.impl.CharTrie.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public final char getBMPValue(char arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.CharTrie.getBMPOffset
        // Доступ к полям: com.ibm.icu.impl.CharTrie.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public final char getSurrogateValue(char arg0, char arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.CharTrie.getSurrogateOffset
        // Доступ к полям: com.ibm.icu.impl.CharTrie.m_data_, com.ibm.icu.impl.CharTrie.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public final char getTrailValue(int arg0, char arg1) {
        // Байткод инструкций: 31
        // Строковые константы: "The field DataManipulate in th..."
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.Trie$DataManipulate.getFoldingOffset, com.ibm.icu.impl.CharTrie.getRawOffset
        // Доступ к полям: com.ibm.icu.impl.CharTrie.m_dataManipulate_, com.ibm.icu.impl.CharTrie.m_data_, com.ibm.icu.impl.CharTrie.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public final char getLatin1LinearValue(char arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: com.ibm.icu.impl.CharTrie.m_data_, com.ibm.icu.impl.CharTrie.m_dataOffset_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.impl.Trie.equals
        // Доступ к полям: com.ibm.icu.impl.CharTrie.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Строковые константы: "hashCode not designed"
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.CharTrie.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final void unserialize(java.nio.ByteBuffer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.ICUBinary.getChars
        // Доступ к полям: com.ibm.icu.impl.CharTrie.m_dataOffset_, com.ibm.icu.impl.CharTrie.m_dataLength_, com.ibm.icu.impl.CharTrie.m_index_, com.ibm.icu.impl.CharTrie.m_data_, com.ibm.icu.impl.CharTrie.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final int getSurrogateOffset(char arg0, char arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "The field DataManipulate in th..."
        // Вызовы методов: java.lang.NullPointerException.<init>, com.ibm.icu.impl.CharTrie.getLeadValue, com.ibm.icu.impl.Trie$DataManipulate.getFoldingOffset, com.ibm.icu.impl.CharTrie.getRawOffset
        // Доступ к полям: com.ibm.icu.impl.CharTrie.m_dataManipulate_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int getValue(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.impl.CharTrie.m_data_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int getInitialValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.impl.CharTrie.m_initialValue_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

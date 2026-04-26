package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CollationKey.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class CollationKey implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private byte[] m_key_;
    private java.lang.String m_source_;
    private int m_hashCode_;
    private int m_length_;
    private static final int MERGE_SEPERATOR_ = 2;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CollationKey(java.lang.String arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.CollationKey.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private CollationKey(java.lang.String arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.CollationKey.m_source_, com.ibm.icu.text.CollationKey.m_key_, com.ibm.icu.text.CollationKey.m_hashCode_, com.ibm.icu.text.CollationKey.m_length_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CollationKey(java.lang.String arg0, com.ibm.icu.text.RawCollationKey arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.RawCollationKey.releaseBytes, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.text.CollationKey.m_source_, com.ibm.icu.text.RawCollationKey.size, com.ibm.icu.text.CollationKey.m_length_, com.ibm.icu.text.CollationKey.m_key_, com.ibm.icu.text.CollationKey.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getSourceString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.CollationKey.m_source_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] toByteArray() {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.CollationKey.getLength, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.text.CollationKey.m_key_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.ibm.icu.text.CollationKey arg0) {
        // Байткод инструкций: 36
        // Доступ к полям: com.ibm.icu.text.CollationKey.m_key_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.CollationKey.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean equals(com.ibm.icu.text.CollationKey arg0) {
        // Байткод инструкций: 40
        // Доступ к полям: com.ibm.icu.text.CollationKey.m_key_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 84
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.String.hashCode и другие...
        // Доступ к полям: com.ibm.icu.text.CollationKey.m_hashCode_, com.ibm.icu.text.CollationKey.m_key_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.CollationKey getBound(int arg0, int arg1) {
        // Байткод инструкций: 116
        // Строковые константы: "Source collation key has only ", " strength level. Call getBound...", "Illegal boundType argument"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.ibm.icu.text.CollationKey.m_key_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.CollationKey merge(com.ibm.icu.text.CollationKey arg0) {
        // Байткод инструкций: 164
        // Строковые константы: "CollationKey argument can not ..."
        // Вызовы методов: com.ibm.icu.text.CollationKey.getLength, java.lang.IllegalArgumentException.<init>, java.lang.System.arraycopy, java.lang.AssertionError.<init>, com.ibm.icu.text.CollationKey.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.CollationKey.m_key_, com.ibm.icu.text.CollationKey.m_length_, com.ibm.icu.text.CollationKey.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getLength() {
        // Байткод инструкций: 35
        // Доступ к полям: com.ibm.icu.text.CollationKey.m_length_, com.ibm.icu.text.CollationKey.m_key_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.CollationKey.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

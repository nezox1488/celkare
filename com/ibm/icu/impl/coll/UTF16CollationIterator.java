package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/UTF16CollationIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class UTF16CollationIterator extends com.ibm.icu.impl.coll.CollationIterator {

    // ========== ПОЛЯ ==========
    protected java.lang.CharSequence seq;
    protected int start;
    protected int pos;
    protected int limit;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public UTF16CollationIterator(com.ibm.icu.impl.coll.CollationData arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public UTF16CollationIterator(com.ibm.icu.impl.coll.CollationData arg0, boolean arg1, java.lang.CharSequence arg2, int arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator.<init>, java.lang.CharSequence.length
        // Доступ к полям: com.ibm.icu.impl.coll.UTF16CollationIterator.seq, com.ibm.icu.impl.coll.UTF16CollationIterator.start, com.ibm.icu.impl.coll.UTF16CollationIterator.pos, com.ibm.icu.impl.coll.UTF16CollationIterator.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator.equals
        // Доступ к полям: com.ibm.icu.impl.coll.UTF16CollationIterator.pos, com.ibm.icu.impl.coll.UTF16CollationIterator.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Строковые константы: "hashCode not designed"
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.UTF16CollationIterator.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void resetToOffset(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.impl.coll.UTF16CollationIterator.reset
        // Доступ к полям: com.ibm.icu.impl.coll.UTF16CollationIterator.start, com.ibm.icu.impl.coll.UTF16CollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffset() {
        // Байткод инструкций: 6
        // Доступ к полям: com.ibm.icu.impl.coll.UTF16CollationIterator.pos, com.ibm.icu.impl.coll.UTF16CollationIterator.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setText(boolean arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.coll.UTF16CollationIterator.reset, java.lang.CharSequence.length
        // Доступ к полям: com.ibm.icu.impl.coll.UTF16CollationIterator.seq, com.ibm.icu.impl.coll.UTF16CollationIterator.start, com.ibm.icu.impl.coll.UTF16CollationIterator.pos, com.ibm.icu.impl.coll.UTF16CollationIterator.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextCodePoint() {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.CharSequence.charAt, java.lang.Character.isHighSurrogate, java.lang.Character.isLowSurrogate, java.lang.Character.toCodePoint
        // Доступ к полям: com.ibm.icu.impl.coll.UTF16CollationIterator.pos, com.ibm.icu.impl.coll.UTF16CollationIterator.limit, com.ibm.icu.impl.coll.UTF16CollationIterator.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousCodePoint() {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.CharSequence.charAt, java.lang.Character.isLowSurrogate, java.lang.Character.isHighSurrogate, java.lang.Character.toCodePoint и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.UTF16CollationIterator.pos, com.ibm.icu.impl.coll.UTF16CollationIterator.start, com.ibm.icu.impl.coll.UTF16CollationIterator.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long handleNextCE32() {
        // Байткод инструкций: 27
        // Числовые константы: -4294967104
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.impl.Trie2_32.getFromU16SingleLead, com.ibm.icu.impl.coll.UTF16CollationIterator.makeCodePointAndCE32Pair
        // Доступ к полям: com.ibm.icu.impl.coll.UTF16CollationIterator.pos, com.ibm.icu.impl.coll.UTF16CollationIterator.limit, com.ibm.icu.impl.coll.UTF16CollationIterator.seq, com.ibm.icu.impl.coll.UTF16CollationIterator.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected char handleGetTrailSurrogate() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.CharSequence.charAt, java.lang.Character.isLowSurrogate
        // Доступ к полям: com.ibm.icu.impl.coll.UTF16CollationIterator.pos, com.ibm.icu.impl.coll.UTF16CollationIterator.limit, com.ibm.icu.impl.coll.UTF16CollationIterator.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    protected void forwardNumCodePoints(int arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.CharSequence.charAt, java.lang.Character.isHighSurrogate, java.lang.Character.isLowSurrogate
        // Доступ к полям: com.ibm.icu.impl.coll.UTF16CollationIterator.pos, com.ibm.icu.impl.coll.UTF16CollationIterator.limit, com.ibm.icu.impl.coll.UTF16CollationIterator.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void backwardNumCodePoints(int arg0) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.CharSequence.charAt, java.lang.Character.isLowSurrogate, java.lang.Character.isHighSurrogate
        // Доступ к полям: com.ibm.icu.impl.coll.UTF16CollationIterator.pos, com.ibm.icu.impl.coll.UTF16CollationIterator.start, com.ibm.icu.impl.coll.UTF16CollationIterator.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/IterCollationIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class IterCollationIterator extends com.ibm.icu.impl.coll.CollationIterator {

    // ========== ПОЛЯ ==========
    protected com.ibm.icu.text.UCharacterIterator iter;

    // ========== МЕТОДЫ ==========

    public IterCollationIterator(com.ibm.icu.impl.coll.CollationData arg0, boolean arg1, com.ibm.icu.text.UCharacterIterator arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.IterCollationIterator.iter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resetToOffset(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.impl.coll.IterCollationIterator.reset, com.ibm.icu.text.UCharacterIterator.setIndex
        // Доступ к полям: com.ibm.icu.impl.coll.IterCollationIterator.iter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffset() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.getIndex
        // Доступ к полям: com.ibm.icu.impl.coll.IterCollationIterator.iter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextCodePoint() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.nextCodePoint
        // Доступ к полям: com.ibm.icu.impl.coll.IterCollationIterator.iter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousCodePoint() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.previousCodePoint
        // Доступ к полям: com.ibm.icu.impl.coll.IterCollationIterator.iter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long handleNextCE32() {
        // Байткод инструкций: 18
        // Числовые константы: -4294967104
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.next, com.ibm.icu.impl.Trie2_32.getFromU16SingleLead, com.ibm.icu.impl.coll.IterCollationIterator.makeCodePointAndCE32Pair
        // Доступ к полям: com.ibm.icu.impl.coll.IterCollationIterator.iter, com.ibm.icu.impl.coll.IterCollationIterator.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected char handleGetTrailSurrogate() {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.next, com.ibm.icu.impl.coll.IterCollationIterator.isTrailSurrogate, com.ibm.icu.text.UCharacterIterator.previous
        // Доступ к полям: com.ibm.icu.impl.coll.IterCollationIterator.iter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    protected void forwardNumCodePoints(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.moveCodePointIndex
        // Доступ к полям: com.ibm.icu.impl.coll.IterCollationIterator.iter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void backwardNumCodePoints(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.moveCodePointIndex
        // Доступ к полям: com.ibm.icu.impl.coll.IterCollationIterator.iter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

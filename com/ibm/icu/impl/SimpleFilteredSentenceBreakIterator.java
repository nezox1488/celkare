package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/SimpleFilteredSentenceBreakIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SimpleFilteredSentenceBreakIterator extends com.ibm.icu.text.BreakIterator {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.text.BreakIterator delegate;
    private com.ibm.icu.text.UCharacterIterator text;
    private com.ibm.icu.util.CharsTrie backwardsTrie;
    private com.ibm.icu.util.CharsTrie forwardsPartialTrie;

    // ========== МЕТОДЫ ==========

    public SimpleFilteredSentenceBreakIterator(com.ibm.icu.text.BreakIterator arg0, com.ibm.icu.util.CharsTrie arg1, com.ibm.icu.util.CharsTrie arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.text.BreakIterator.<init>
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.forwardsPartialTrie, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.backwardsTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final void resetState() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.BreakIterator.getText, java.text.CharacterIterator.clone, com.ibm.icu.text.UCharacterIterator.getInstance
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final boolean breakExceptionAt(int arg0) {
        // Байткод инструкций: 119
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.setIndex, com.ibm.icu.util.CharsTrie.reset, com.ibm.icu.text.UCharacterIterator.previousCodePoint, com.ibm.icu.text.UCharacterIterator.nextCodePoint, com.ibm.icu.util.CharsTrie.nextForCodePoint и другие...
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.text, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.backwardsTrie, com.ibm.icu.util.BytesTrie$Result.INTERMEDIATE_VALUE, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.forwardsPartialTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private final int internalNext(int arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.resetState, com.ibm.icu.text.UCharacterIterator.getLength, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.breakExceptionAt, com.ibm.icu.text.BreakIterator.next
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.backwardsTrie, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.text, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final int internalPrev(int arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.resetState, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.breakExceptionAt, com.ibm.icu.text.BreakIterator.previous
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.backwardsTrie, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.equals и другие...
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.text, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.backwardsTrie, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.forwardsPartialTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.forwardsPartialTrie, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.backwardsTrie, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object clone() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.BreakIterator.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int first() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.BreakIterator.first
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int preceding(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.BreakIterator.preceding, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.internalPrev
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previous() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.BreakIterator.previous, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.internalPrev
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int current() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.BreakIterator.current
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isBoundary(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.BreakIterator.isBoundary, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.resetState, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.breakExceptionAt
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.backwardsTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int next() {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.text.BreakIterator.next, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.internalNext
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int next(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.BreakIterator.next, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.internalNext
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int following(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.BreakIterator.following, com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.internalNext
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int last() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.BreakIterator.last
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.text.CharacterIterator getText() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.BreakIterator.getText
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setText(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.BreakIterator.setText
        // Доступ к полям: com.ibm.icu.impl.SimpleFilteredSentenceBreakIterator.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/CollationIterator$SkippedState.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class CollationIterator$SkippedState {

    // ========== ПОЛЯ ==========
    private final java.lang.StringBuilder oldBuffer;
    private final java.lang.StringBuilder newBuffer;
    private int pos;
    private int skipLengthAtMatch;
    private com.ibm.icu.util.CharsTrie$State state;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    CollationIterator$SkippedState() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, com.ibm.icu.util.CharsTrie$State.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.oldBuffer, com.ibm.icu.impl.coll.CollationIterator$SkippedState.newBuffer, com.ibm.icu.impl.coll.CollationIterator$SkippedState.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void clear() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.StringBuilder.setLength
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.oldBuffer, com.ibm.icu.impl.coll.CollationIterator$SkippedState.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isEmpty() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.oldBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean hasNext() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.pos, com.ibm.icu.impl.coll.CollationIterator$SkippedState.oldBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    int next() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.StringBuilder.codePointAt, java.lang.Character.charCount
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.oldBuffer, com.ibm.icu.impl.coll.CollationIterator$SkippedState.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void incBeyond() {
        // Байткод инструкций: 17
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator$SkippedState.hasNext, java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.$assertionsDisabled, com.ibm.icu.impl.coll.CollationIterator$SkippedState.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int backwardNumCodePoints(int arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.offsetByCodePoints
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.oldBuffer, com.ibm.icu.impl.coll.CollationIterator$SkippedState.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void setFirstSkipped(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.StringBuilder.setLength, java.lang.StringBuilder.appendCodePoint
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.skipLengthAtMatch, com.ibm.icu.impl.coll.CollationIterator$SkippedState.newBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void skip(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StringBuilder.appendCodePoint
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.newBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void recordMatch() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.newBuffer, com.ibm.icu.impl.coll.CollationIterator$SkippedState.skipLengthAtMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void replaceMatch() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.delete, java.lang.StringBuilder.insert
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.oldBuffer, com.ibm.icu.impl.coll.CollationIterator$SkippedState.pos, com.ibm.icu.impl.coll.CollationIterator$SkippedState.newBuffer, com.ibm.icu.impl.coll.CollationIterator$SkippedState.skipLengthAtMatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void saveTrieState(com.ibm.icu.util.CharsTrie arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.CharsTrie.saveState
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void resetToTrieState(com.ibm.icu.util.CharsTrie arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.ibm.icu.util.CharsTrie.resetToState
        // Доступ к полям: com.ibm.icu.impl.coll.CollationIterator$SkippedState.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

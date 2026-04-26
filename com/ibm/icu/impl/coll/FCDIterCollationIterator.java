package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/FCDIterCollationIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class FCDIterCollationIterator extends com.ibm.icu.impl.coll.IterCollationIterator {

    // ========== ПОЛЯ ==========
    private com.ibm.icu.impl.coll.FCDIterCollationIterator$State state;
    private int start;
    private int pos;
    private int limit;
    private final com.ibm.icu.impl.Normalizer2Impl nfcImpl;
    private java.lang.StringBuilder s;
    private java.lang.StringBuilder normalized;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public FCDIterCollationIterator(com.ibm.icu.impl.coll.CollationData arg0, boolean arg1, com.ibm.icu.text.UCharacterIterator arg2, int arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.impl.coll.IterCollationIterator.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_CHECK_FWD, com.ibm.icu.impl.coll.FCDIterCollationIterator.state, com.ibm.icu.impl.coll.FCDIterCollationIterator.start, com.ibm.icu.impl.coll.CollationData.nfcImpl, com.ibm.icu.impl.coll.FCDIterCollationIterator.nfcImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resetToOffset(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.coll.IterCollationIterator.resetToOffset
        // Доступ к полям: com.ibm.icu.impl.coll.FCDIterCollationIterator.start, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_CHECK_FWD, com.ibm.icu.impl.coll.FCDIterCollationIterator.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffset() {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.impl.coll.FCDIterCollationIterator$State.compareTo, com.ibm.icu.text.UCharacterIterator.getIndex
        // Доступ к полям: com.ibm.icu.impl.coll.FCDIterCollationIterator.state, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_CHECK_BWD, com.ibm.icu.impl.coll.FCDIterCollationIterator.iter, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_IN_FCD_SEGMENT, com.ibm.icu.impl.coll.FCDIterCollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextCodePoint() {
        // Байткод инструкций: 125
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.next, com.ibm.icu.impl.coll.CollationFCD.hasTccc, com.ibm.icu.impl.coll.CollationFCD.maybeTibetanCompositeVowel, com.ibm.icu.text.UCharacterIterator.current, com.ibm.icu.impl.coll.CollationFCD.hasLccc и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDIterCollationIterator.state, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_CHECK_FWD, com.ibm.icu.impl.coll.FCDIterCollationIterator.iter, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_IN_FCD_SEGMENT, com.ibm.icu.impl.coll.FCDIterCollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousCodePoint() {
        // Байткод инструкций: 145
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.previous, com.ibm.icu.impl.coll.CollationFCD.hasLccc, com.ibm.icu.impl.coll.CollationFCD.maybeTibetanCompositeVowel, com.ibm.icu.impl.coll.CollationFCD.hasTccc, com.ibm.icu.text.UCharacterIterator.next и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDIterCollationIterator.state, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_CHECK_BWD, com.ibm.icu.impl.coll.FCDIterCollationIterator.iter, com.ibm.icu.impl.coll.FCDIterCollationIterator.pos, com.ibm.icu.impl.coll.FCDIterCollationIterator.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long handleNextCE32() {
        // Байткод инструкций: 103
        // Числовые константы: -4294967104, 192
        // Вызовы методов: com.ibm.icu.text.UCharacterIterator.next, com.ibm.icu.impl.coll.CollationFCD.hasTccc, com.ibm.icu.impl.coll.CollationFCD.maybeTibetanCompositeVowel, com.ibm.icu.text.UCharacterIterator.current, com.ibm.icu.impl.coll.CollationFCD.hasLccc и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDIterCollationIterator.state, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_CHECK_FWD, com.ibm.icu.impl.coll.FCDIterCollationIterator.iter, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_IN_FCD_SEGMENT, com.ibm.icu.impl.coll.FCDIterCollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected char handleGetTrailSurrogate() {
        // Байткод инструкций: 66
        // Вызовы методов: com.ibm.icu.impl.coll.FCDIterCollationIterator$State.compareTo, com.ibm.icu.text.UCharacterIterator.next, com.ibm.icu.impl.coll.FCDIterCollationIterator.isTrailSurrogate, com.ibm.icu.text.UCharacterIterator.previous, java.lang.StringBuilder.length и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDIterCollationIterator.state, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_IN_FCD_SEGMENT, com.ibm.icu.impl.coll.FCDIterCollationIterator.iter, com.ibm.icu.impl.coll.FCDIterCollationIterator.pos, com.ibm.icu.impl.coll.FCDIterCollationIterator.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    protected void forwardNumCodePoints(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.coll.FCDIterCollationIterator.nextCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void backwardNumCodePoints(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.coll.FCDIterCollationIterator.previousCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void switchToForward() {
        // Байткод инструкций: 90
        // Вызовы методов: com.ibm.icu.impl.coll.FCDIterCollationIterator$State.compareTo, java.lang.StringBuilder.length, java.lang.AssertionError.<init>, com.ibm.icu.text.UCharacterIterator.getIndex, com.ibm.icu.text.UCharacterIterator.moveIndex и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDIterCollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.FCDIterCollationIterator.state, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_CHECK_BWD, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_IN_FCD_SEGMENT, com.ibm.icu.impl.coll.FCDIterCollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean nextSegment() {
        // Байткод инструкций: 172
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.text.UCharacterIterator.getIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.setLength, com.ibm.icu.text.UCharacterIterator.nextCodePoint и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDIterCollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.FCDIterCollationIterator.state, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_CHECK_FWD, com.ibm.icu.impl.coll.FCDIterCollationIterator.iter, com.ibm.icu.impl.coll.FCDIterCollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void switchToBackward() {
        // Байткод инструкций: 87
        // Вызовы методов: com.ibm.icu.impl.coll.FCDIterCollationIterator$State.compareTo, java.lang.AssertionError.<init>, com.ibm.icu.text.UCharacterIterator.getIndex, com.ibm.icu.text.UCharacterIterator.moveIndex и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDIterCollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.FCDIterCollationIterator.state, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_CHECK_FWD, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_IN_FCD_SEGMENT, com.ibm.icu.impl.coll.FCDIterCollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean previousSegment() {
        // Байткод инструкций: 184
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.text.UCharacterIterator.getIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.setLength, com.ibm.icu.text.UCharacterIterator.previousCodePoint и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDIterCollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.FCDIterCollationIterator.state, com.ibm.icu.impl.coll.FCDIterCollationIterator$State.ITER_CHECK_BWD, com.ibm.icu.impl.coll.FCDIterCollationIterator.iter, com.ibm.icu.impl.coll.FCDIterCollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void normalize(java.lang.CharSequence arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.Normalizer2Impl.decompose
        // Доступ к полям: com.ibm.icu.impl.coll.FCDIterCollationIterator.normalized, com.ibm.icu.impl.coll.FCDIterCollationIterator.nfcImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

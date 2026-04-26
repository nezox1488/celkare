package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/FCDUTF16CollationIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class FCDUTF16CollationIterator extends com.ibm.icu.impl.coll.UTF16CollationIterator {

    // ========== ПОЛЯ ==========
    private java.lang.CharSequence rawSeq;
    private static final int rawStart = 0;
    private int segmentStart;
    private int segmentLimit;
    private int rawLimit;
    private final com.ibm.icu.impl.Normalizer2Impl nfcImpl;
    private java.lang.StringBuilder normalized;
    private int checkDir;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public FCDUTF16CollationIterator(com.ibm.icu.impl.coll.CollationData arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.coll.UTF16CollationIterator.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.CollationData.nfcImpl, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.nfcImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FCDUTF16CollationIterator(com.ibm.icu.impl.coll.CollationData arg0, boolean arg1, java.lang.CharSequence arg2, int arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: com.ibm.icu.impl.coll.UTF16CollationIterator.<init>, java.lang.CharSequence.length
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.rawSeq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.segmentStart, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.rawLimit, com.ibm.icu.impl.coll.CollationData.nfcImpl, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.nfcImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 103
        // Вызовы методов: com.ibm.icu.impl.coll.CollationIterator.equals и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.checkDir, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.seq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.rawSeq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.pos, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.segmentStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 10
        // Строковые константы: "hashCode not designed"
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void resetToOffset(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.reset
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.rawSeq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.seq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.pos, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.segmentStart, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOffset() {
        // Байткод инструкций: 31
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.checkDir, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.seq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.rawSeq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.pos, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setText(boolean arg0, java.lang.CharSequence arg1, int arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.impl.coll.UTF16CollationIterator.setText, java.lang.CharSequence.length
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.rawSeq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.segmentStart, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.limit, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.rawLimit, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.checkDir
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int nextCodePoint() {
        // Байткод инструкций: 118
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.impl.coll.CollationFCD.hasTccc, com.ibm.icu.impl.coll.CollationFCD.maybeTibetanCompositeVowel, com.ibm.icu.impl.coll.CollationFCD.hasLccc, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.nextSegment и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.checkDir, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.pos, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.limit, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousCodePoint() {
        // Байткод инструкций: 122
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.impl.coll.CollationFCD.hasLccc, com.ibm.icu.impl.coll.CollationFCD.maybeTibetanCompositeVowel, com.ibm.icu.impl.coll.CollationFCD.hasTccc, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.previousSegment и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.checkDir, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.pos, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.start, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.seq
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long handleNextCE32() {
        // Байткод инструкций: 96
        // Числовые константы: -4294967104
        // Вызовы методов: java.lang.CharSequence.charAt, com.ibm.icu.impl.coll.CollationFCD.hasTccc, com.ibm.icu.impl.coll.CollationFCD.maybeTibetanCompositeVowel, com.ibm.icu.impl.coll.CollationFCD.hasLccc, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.nextSegment и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.checkDir, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.pos, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.limit, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.seq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.trie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void forwardNumCodePoints(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.nextCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void backwardNumCodePoints(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.previousCodePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void switchToForward() {
        // Байткод инструкций: 85
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.checkDir, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.seq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.rawSeq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void nextSegment() {
        // Байткод инструкций: 144
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.Character.codePointAt, java.lang.Character.charCount, com.ibm.icu.impl.Normalizer2Impl.getFCD16, com.ibm.icu.impl.coll.CollationFCD.isFCD16OfTibetanCompositeVowel и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.checkDir, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.seq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.rawSeq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void switchToBackward() {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.checkDir, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.seq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.rawSeq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void previousSegment() {
        // Байткод инструкций: 147
        // Вызовы методов: java.lang.AssertionError.<init>, java.lang.Character.codePointBefore, java.lang.Character.charCount, com.ibm.icu.impl.Normalizer2Impl.getFCD16, com.ibm.icu.impl.coll.CollationFCD.isFCD16OfTibetanCompositeVowel и другие...
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.$assertionsDisabled, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.checkDir, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.seq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.rawSeq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void normalize(int arg0, int arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.impl.Normalizer2Impl.decompose, java.lang.StringBuilder.length
        // Доступ к полям: com.ibm.icu.impl.coll.FCDUTF16CollationIterator.normalized, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.nfcImpl, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.rawSeq, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.segmentStart, com.ibm.icu.impl.coll.FCDUTF16CollationIterator.segmentLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

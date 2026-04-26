package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RuleBasedBreakIterator$BreakCache.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class RuleBasedBreakIterator$BreakCache {

    // ========== ПОЛЯ ==========
    static final boolean RetainCachePosition = 0;
    static final boolean UpdateCachePosition = 1;
    static final int CACHE_SIZE = 128;
    int fStartBufIdx;
    int fEndBufIdx;
    int fTextIdx;
    int fBufIdx;
    int[] fBoundaries;
    short[] fStatuses;
    com.ibm.icu.text.DictionaryBreakEngine$DequeI fSideBuffer;
    static final boolean $assertionsDisabled;
    final com.ibm.icu.text.RuleBasedBreakIterator this$0;

    // ========== МЕТОДЫ ==========

    RuleBasedBreakIterator$BreakCache(com.ibm.icu.text.RuleBasedBreakIterator arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.DictionaryBreakEngine$DequeI.<init>, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.reset
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.this$0, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBoundaries, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStatuses, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fSideBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reset(int arg0, int arg1) {
        // Байткод инструкций: 24
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStartBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fEndBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fTextIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBoundaries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reset() {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void next() {
        // Байткод инструкций: 63
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.populateFollowing, com.ibm.icu.text.RuleBasedBreakIterator.access$202, com.ibm.icu.text.RuleBasedBreakIterator.access$302, com.ibm.icu.text.RuleBasedBreakIterator.access$402, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.modChunkSize и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fEndBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.this$0, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fTextIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStatuses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void previous() {
        // Байткод инструкций: 58
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.populatePreceding, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.modChunkSize, com.ibm.icu.text.RuleBasedBreakIterator.access$202, com.ibm.icu.text.RuleBasedBreakIterator.access$302, com.ibm.icu.text.RuleBasedBreakIterator.access$402 и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStartBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBoundaries, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fTextIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void following(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.seek, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.populateNear, com.ibm.icu.text.RuleBasedBreakIterator.access$202, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.next
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fTextIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void preceding(int arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.seek, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.populateNear, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.previous, java.lang.AssertionError.<init>, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.current
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fTextIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int current() {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator.access$302, com.ibm.icu.text.RuleBasedBreakIterator.access$402, com.ibm.icu.text.RuleBasedBreakIterator.access$202
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.this$0, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fTextIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStatuses, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBufIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean populateNear(int arg0) {
        // Байткод инструкций: 222
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.text.RuleBasedBreakIterator.access$000, java.text.CharacterIterator.getBeginIndex, com.ibm.icu.text.RuleBasedBreakIterator.access$500, com.ibm.icu.text.RuleBasedBreakIterator.access$302 и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.$assertionsDisabled, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBoundaries, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStartBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fEndBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean populateFollowing() {
        // Байткод инструкций: 123
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator.access$700, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.following, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.addFollowing, com.ibm.icu.text.RuleBasedBreakIterator.access$302, com.ibm.icu.text.RuleBasedBreakIterator.access$600 и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBoundaries, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fEndBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStatuses, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.this$0, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fBoundary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean populatePreceding() {
        // Байткод инструкций: 301
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator.access$000, java.text.CharacterIterator.getBeginIndex, com.ibm.icu.text.RuleBasedBreakIterator.access$700, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.preceding, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.addPreceding и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.this$0, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBoundaries, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStartBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fBoundary, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fStatusIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void addFollowing(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.modChunkSize и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.$assertionsDisabled, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBoundaries, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fEndBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStartBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStatuses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean addPreceding(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 80
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.modChunkSize и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.$assertionsDisabled, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBoundaries, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStartBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fEndBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBufIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean seek(int arg0) {
        // Байткод инструкций: 148
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.modChunkSize, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBoundaries, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStartBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fEndBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fTextIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    RuleBasedBreakIterator$BreakCache(com.ibm.icu.text.RuleBasedBreakIterator arg0, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache arg1) {
        // Байткод инструкций: 52
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.DictionaryBreakEngine$DequeI.<init>, [I.clone, [S.clone и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.this$0, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBoundaries, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStatuses, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fSideBuffer, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStartBufIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void dumpCache() {
        // Байткод инструкций: 56
        // Строковые константы: "fTextIdx:%d   fBufIdx:%d%n", "%d  %d%n"
        // Вызовы методов: java.lang.Integer.valueOf, java.io.PrintStream.printf, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.modChunkSize и другие...
        // Доступ к полям: java.lang.System.out, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fTextIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fStartBufIdx, com.ibm.icu.text.RuleBasedBreakIterator$BreakCache.fBoundaries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private final int modChunkSize(int arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

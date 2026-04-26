package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RuleBasedBreakIterator$DictionaryCache.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class RuleBasedBreakIterator$DictionaryCache {

    // ========== ПОЛЯ ==========
    com.ibm.icu.text.DictionaryBreakEngine$DequeI fBreaks;
    int fPositionInCache;
    int fStart;
    int fLimit;
    int fFirstRuleStatusIndex;
    int fOtherRuleStatusIndex;
    int fBoundary;
    int fStatusIndex;
    static final boolean $assertionsDisabled;
    final com.ibm.icu.text.RuleBasedBreakIterator this$0;

    // ========== МЕТОДЫ ==========

    void reset() {
        // Байткод инструкций: 19
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine$DequeI.removeAllElements
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fPositionInCache, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fStart, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fLimit, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fFirstRuleStatusIndex, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fOtherRuleStatusIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean following(int arg0) {
        // Байткод инструкций: 126
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine$DequeI.size, com.ibm.icu.text.DictionaryBreakEngine$DequeI.elementAt, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fLimit, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fStart, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fPositionInCache, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fBreaks, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    boolean preceding(int arg0) {
        // Байткод инструкций: 168
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine$DequeI.size, com.ibm.icu.text.DictionaryBreakEngine$DequeI.elementAt, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fStart, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fLimit, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fPositionInCache, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fBreaks, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void populateDictionary(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 159
        // Вызовы методов: com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.reset, com.ibm.icu.text.RuleBasedBreakIterator.access$000, java.text.CharacterIterator.setIndex, com.ibm.icu.impl.CharacterIteration.current32, com.ibm.icu.impl.Trie2.get и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fFirstRuleStatusIndex, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fOtherRuleStatusIndex, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.this$0, com.ibm.icu.text.RuleBasedBreakIterator.fRData, com.ibm.icu.impl.RBBIDataWrapper.fTrie
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    RuleBasedBreakIterator$DictionaryCache(com.ibm.icu.text.RuleBasedBreakIterator arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.DictionaryBreakEngine$DequeI.<init>
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.this$0, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fPositionInCache, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fBreaks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    RuleBasedBreakIterator$DictionaryCache(com.ibm.icu.text.RuleBasedBreakIterator arg0, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.DictionaryBreakEngine$DequeI.clone, java.lang.RuntimeException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.this$0, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fBreaks, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fPositionInCache, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fStart, com.ibm.icu.text.RuleBasedBreakIterator$DictionaryCache.fLimit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/SearchIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class SearchIterator {

    // ========== ПОЛЯ ==========
    protected com.ibm.icu.text.BreakIterator breakIterator;
    protected java.text.CharacterIterator targetText;
    protected int matchLength;
    com.ibm.icu.text.SearchIterator$Search search_;
    public static final int DONE = -1;

    // ========== МЕТОДЫ ==========

    public void setIndex(int arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "setIndex(int) expected positio...", " and "
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.beginIndex, com.ibm.icu.text.SearchIterator$Search.endIndex, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.reset_, com.ibm.icu.text.SearchIterator$Search.matchedIndex_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setOverlapping(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.isOverlap_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBreakIterator(com.ibm.icu.text.BreakIterator arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.setBreakIter, com.ibm.icu.text.SearchIterator$Search.breakIter, com.ibm.icu.text.SearchIterator$Search.text, java.text.CharacterIterator.clone, com.ibm.icu.text.BreakIterator.setText
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTarget(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 64
        // Строковые константы: "Illegal null or empty text"
        // Вызовы методов: java.text.CharacterIterator.getEndIndex, java.text.CharacterIterator.getIndex, java.lang.IllegalArgumentException.<init>, java.text.CharacterIterator.getBeginIndex, java.text.CharacterIterator.setIndex и другие...
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.matchedIndex_, com.ibm.icu.text.SearchIterator$Search.reset_, com.ibm.icu.text.SearchIterator$Search.isForwardSearching_, com.ibm.icu.text.SearchIterator$Search.internalBreakIter_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMatchStart() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.matchedIndex_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int getIndex();

    public int getMatchLength() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.matchedLength
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.ibm.icu.text.BreakIterator getBreakIterator() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.breakIter
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.text.CharacterIterator getTarget() {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.text
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getMatchedText() {
        // Байткод инструкций: 56
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.matchedLength, java.lang.StringBuilder.<init>, com.ibm.icu.text.SearchIterator$Search.text, java.text.CharacterIterator.setIndex, java.text.CharacterIterator.getIndex и другие...
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.matchedIndex_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int next() {
        // Байткод инструкций: 75
        // Вызовы методов: com.ibm.icu.text.SearchIterator.getIndex, com.ibm.icu.text.SearchIterator$Search.matchedLength, com.ibm.icu.text.SearchIterator$Search.endIndex, com.ibm.icu.text.SearchIterator.setMatchNotFound, com.ibm.icu.text.SearchIterator.handleNext и другие...
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.matchedIndex_, com.ibm.icu.text.SearchIterator$Search.reset_, com.ibm.icu.text.SearchIterator$Search.isForwardSearching_, com.ibm.icu.text.SearchIterator$Search.isOverlap_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previous() {
        // Байткод инструкций: 84
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.endIndex, com.ibm.icu.text.SearchIterator.setIndex, com.ibm.icu.text.SearchIterator.getIndex, com.ibm.icu.text.SearchIterator$Search.beginIndex, com.ibm.icu.text.SearchIterator.setMatchNotFound и другие...
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.reset_, com.ibm.icu.text.SearchIterator$Search.isForwardSearching_, com.ibm.icu.text.SearchIterator$Search.matchedIndex_, com.ibm.icu.text.SearchIterator$Search.isOverlap_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isOverlapping() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.isOverlap_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void reset() {
        // Байткод инструкций: 28
        // Вызовы методов: com.ibm.icu.text.SearchIterator.setMatchNotFound, com.ibm.icu.text.SearchIterator$Search.beginIndex, com.ibm.icu.text.SearchIterator.setIndex
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.isOverlap_, com.ibm.icu.text.SearchIterator$Search.isCanonicalMatch_, com.ibm.icu.text.SearchIterator$ElementComparisonType.STANDARD_ELEMENT_COMPARISON, com.ibm.icu.text.SearchIterator$Search.elementComparisonType_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int first() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.beginIndex, com.ibm.icu.text.SearchIterator.setIndex, com.ibm.icu.text.SearchIterator.handleNext
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int following(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.SearchIterator.setIndex, com.ibm.icu.text.SearchIterator.handleNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int last() {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.endIndex, com.ibm.icu.text.SearchIterator.setIndex, com.ibm.icu.text.SearchIterator.handlePrevious
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int preceding(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.text.SearchIterator.setIndex, com.ibm.icu.text.SearchIterator.handlePrevious
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected SearchIterator(java.text.CharacterIterator arg0, com.ibm.icu.text.BreakIterator arg1) {
        // Байткод инструкций: 72
        // Строковые константы: "Illegal argument target.  Argu..."
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.SearchIterator$Search.<init>, java.text.CharacterIterator.getEndIndex, java.text.CharacterIterator.getBeginIndex, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.isOverlap_, com.ibm.icu.text.SearchIterator$Search.isCanonicalMatch_, com.ibm.icu.text.SearchIterator$ElementComparisonType.STANDARD_ELEMENT_COMPARISON, com.ibm.icu.text.SearchIterator$Search.elementComparisonType_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setMatchLength(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.setMatchedLength
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract int handleNext(int arg0);

    protected abstract int handlePrevious(int arg0);

    protected void setMatchNotFound() {
        // Байткод инструкций: 9
        // Вызовы методов: com.ibm.icu.text.SearchIterator$Search.setMatchedLength
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.matchedIndex_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setElementComparisonType(com.ibm.icu.text.SearchIterator$ElementComparisonType arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.elementComparisonType_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.SearchIterator$ElementComparisonType getElementComparisonType() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.text.SearchIterator.search_, com.ibm.icu.text.SearchIterator$Search.elementComparisonType_
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

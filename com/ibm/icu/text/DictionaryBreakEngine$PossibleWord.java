package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DictionaryBreakEngine$PossibleWord.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class DictionaryBreakEngine$PossibleWord {

    // ========== ПОЛЯ ==========
    private static final int POSSIBLE_WORD_LIST_MAX = 20;
    private int[] lengths;
    private int[] count;
    private int prefix;
    private int offset;
    private int mark;
    private int current;

    // ========== МЕТОДЫ ==========

    public DictionaryBreakEngine$PossibleWord() {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.lengths, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.count, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int candidates(java.text.CharacterIterator arg0, com.ibm.icu.text.DictionaryMatcher arg1, int arg2) {
        // Байткод инструкций: 72
        // Вызовы методов: java.text.CharacterIterator.getIndex, com.ibm.icu.text.DictionaryMatcher.matches, java.text.CharacterIterator.setIndex и другие...
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.offset, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.lengths, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.count, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.prefix, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.current
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int acceptMarked(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.text.CharacterIterator.setIndex
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.offset, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.lengths, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean backUp(java.text.CharacterIterator arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.text.CharacterIterator.setIndex
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.current, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.offset, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.lengths
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int longestPrefix() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.prefix
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void markCurrent() {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.current, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.mark
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

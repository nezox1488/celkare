package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/LaoBreakEngine.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class LaoBreakEngine extends com.ibm.icu.text.DictionaryBreakEngine {

    // ========== ПОЛЯ ==========
    private static final byte LAO_LOOKAHEAD = 3;
    private static final byte LAO_ROOT_COMBINE_THRESHOLD = 3;
    private static final byte LAO_PREFIX_COMBINE_THRESHOLD = 3;
    private static final byte LAO_MIN_WORD = 2;
    private com.ibm.icu.text.DictionaryMatcher fDictionary;
    private static com.ibm.icu.text.UnicodeSet fLaoWordSet;
    private static com.ibm.icu.text.UnicodeSet fEndWordSet;
    private static com.ibm.icu.text.UnicodeSet fBeginWordSet;
    private static com.ibm.icu.text.UnicodeSet fMarkSet;

    // ========== МЕТОДЫ ==========

    public LaoBreakEngine() throws java.io.IOException {
        // Байткод инструкций: 10
        // Строковые константы: "Laoo"
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine.<init>, com.ibm.icu.text.LaoBreakEngine.setCharacters, com.ibm.icu.text.DictionaryData.loadDictionaryFor
        // Доступ к полям: com.ibm.icu.text.LaoBreakEngine.fLaoWordSet, com.ibm.icu.text.LaoBreakEngine.fDictionary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean handles(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.ibm.icu.lang.UCharacter.getIntPropertyValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int divideUpDictionaryRange(java.text.CharacterIterator arg0, int arg1, int arg2, com.ibm.icu.text.DictionaryBreakEngine$DequeI arg3) {
        // Байткод инструкций: 317
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.<init>, java.text.CharacterIterator.setIndex, java.text.CharacterIterator.getIndex, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.candidates, com.ibm.icu.text.DictionaryBreakEngine$PossibleWord.acceptMarked и другие...
        // Доступ к полям: com.ibm.icu.text.LaoBreakEngine.fDictionary, com.ibm.icu.text.LaoBreakEngine.fEndWordSet, com.ibm.icu.text.LaoBreakEngine.fBeginWordSet, com.ibm.icu.text.LaoBreakEngine.fMarkSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

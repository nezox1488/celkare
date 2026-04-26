package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/BurmeseBreakEngine.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class BurmeseBreakEngine extends com.ibm.icu.text.DictionaryBreakEngine {

    // ========== ПОЛЯ ==========
    private static final byte BURMESE_LOOKAHEAD = 3;
    private static final byte BURMESE_ROOT_COMBINE_THRESHOLD = 3;
    private static final byte BURMESE_PREFIX_COMBINE_THRESHOLD = 3;
    private static final byte BURMESE_MIN_WORD = 2;
    private com.ibm.icu.text.DictionaryMatcher fDictionary;
    private static com.ibm.icu.text.UnicodeSet fBurmeseWordSet;
    private static com.ibm.icu.text.UnicodeSet fEndWordSet;
    private static com.ibm.icu.text.UnicodeSet fBeginWordSet;
    private static com.ibm.icu.text.UnicodeSet fMarkSet;

    // ========== МЕТОДЫ ==========

    public BurmeseBreakEngine() throws java.io.IOException {
        // Байткод инструкций: 10
        // Строковые константы: "Mymr"
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine.<init>, com.ibm.icu.text.BurmeseBreakEngine.setCharacters, com.ibm.icu.text.DictionaryData.loadDictionaryFor
        // Доступ к полям: com.ibm.icu.text.BurmeseBreakEngine.fBurmeseWordSet, com.ibm.icu.text.BurmeseBreakEngine.fDictionary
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
        // Доступ к полям: com.ibm.icu.text.BurmeseBreakEngine.fDictionary, com.ibm.icu.text.BurmeseBreakEngine.fEndWordSet, com.ibm.icu.text.BurmeseBreakEngine.fBeginWordSet, com.ibm.icu.text.BurmeseBreakEngine.fMarkSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CjkBreakEngine.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class CjkBreakEngine extends com.ibm.icu.text.DictionaryBreakEngine {

    // ========== ПОЛЯ ==========
    private static final com.ibm.icu.text.UnicodeSet fHangulWordSet;
    private static final com.ibm.icu.text.UnicodeSet fHanWordSet;
    private static final com.ibm.icu.text.UnicodeSet fKatakanaWordSet;
    private static final com.ibm.icu.text.UnicodeSet fHiraganaWordSet;
    private com.ibm.icu.text.DictionaryMatcher fDictionary;
    private static final int kMaxKatakanaLength = 8;
    private static final int kMaxKatakanaGroupLength = 20;
    private static final int maxSnlp = 255;
    private static final int kint32max = 2147483647;

    // ========== МЕТОДЫ ==========

    public CjkBreakEngine(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 45
        // Строковые константы: "Hira"
        // Числовые константы: 65392
        // Вызовы методов: com.ibm.icu.text.DictionaryBreakEngine.<init>, com.ibm.icu.text.DictionaryData.loadDictionaryFor, com.ibm.icu.text.CjkBreakEngine.setCharacters, com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.addAll
        // Доступ к полям: com.ibm.icu.text.CjkBreakEngine.fDictionary, com.ibm.icu.text.CjkBreakEngine.fHangulWordSet, com.ibm.icu.text.CjkBreakEngine.fHanWordSet, com.ibm.icu.text.CjkBreakEngine.fKatakanaWordSet, com.ibm.icu.text.CjkBreakEngine.fHiraganaWordSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.equals
        // Доступ к полям: com.ibm.icu.text.CjkBreakEngine.fSet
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

    private static int getKatakanaCost(int arg0) {
        // Байткод инструкций: 50
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static boolean isKatakana(int arg0) {
        // Байткод инструкций: 23
        // Числовые константы: 65382, 65439
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int divideUpDictionaryRange(java.text.CharacterIterator arg0, int arg1, int arg2, com.ibm.icu.text.DictionaryBreakEngine$DequeI arg3) {
        // Байткод инструкций: 523
        // Строковые константы: ""
        // Числовые константы: 2147483647, 2147483647, 2147483647, 2147483647
        // Вызовы методов: java.text.CharacterIterator.setIndex, java.lang.StringBuffer.<init>, java.text.CharacterIterator.getIndex, java.text.CharacterIterator.current, java.lang.StringBuffer.append и другие...
        // Доступ к полям: com.ibm.icu.text.Normalizer.NFKC, com.ibm.icu.text.Normalizer.YES, com.ibm.icu.text.CjkBreakEngine.fDictionary, com.ibm.icu.text.CjkBreakEngine.fHangulWordSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

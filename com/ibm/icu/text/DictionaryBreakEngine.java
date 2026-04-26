package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/DictionaryBreakEngine.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class DictionaryBreakEngine implements com.ibm.icu.text.LanguageBreakEngine {

    // ========== ПОЛЯ ==========
    com.ibm.icu.text.UnicodeSet fSet;

    // ========== МЕТОДЫ ==========

    public DictionaryBreakEngine() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.UnicodeSet.<init>
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine.fSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean handles(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.contains
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine.fSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int findBreaks(java.text.CharacterIterator arg0, int arg1, int arg2, com.ibm.icu.text.DictionaryBreakEngine$DequeI arg3) {
        // Байткод инструкций: 45
        // Вызовы методов: java.text.CharacterIterator.getIndex, com.ibm.icu.impl.CharacterIteration.current32, com.ibm.icu.text.UnicodeSet.contains, com.ibm.icu.impl.CharacterIteration.next32, com.ibm.icu.text.DictionaryBreakEngine.divideUpDictionaryRange
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine.fSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void setCharacters(com.ibm.icu.text.UnicodeSet arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.ibm.icu.text.UnicodeSet.<init>, com.ibm.icu.text.UnicodeSet.compact
        // Доступ к полям: com.ibm.icu.text.DictionaryBreakEngine.fSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract int divideUpDictionaryRange(java.text.CharacterIterator arg0, int arg1, int arg2, com.ibm.icu.text.DictionaryBreakEngine$DequeI arg3);

}

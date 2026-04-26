package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/LanguageBreakEngine.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract interface LanguageBreakEngine {

    // ========== МЕТОДЫ ==========

    public abstract boolean handles(int arg0);

    public abstract int findBreaks(java.text.CharacterIterator arg0, int arg1, int arg2, com.ibm.icu.text.DictionaryBreakEngine$DequeI arg3);

}

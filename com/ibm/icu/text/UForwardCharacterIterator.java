package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UForwardCharacterIterator.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface UForwardCharacterIterator {

    // ========== ПОЛЯ ==========
    public static final int DONE = -1;

    // ========== МЕТОДЫ ==========

    public abstract int next();

    public abstract int nextCodePoint();

}

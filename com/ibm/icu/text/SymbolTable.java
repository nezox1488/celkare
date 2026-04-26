package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/SymbolTable.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface SymbolTable {

    // ========== ПОЛЯ ==========
    public static final char SYMBOL_REF = 36;

    // ========== МЕТОДЫ ==========

    public abstract char[] lookup(java.lang.String arg0);

    public abstract com.ibm.icu.text.UnicodeMatcher lookupMatcher(int arg0);

    public abstract java.lang.String parseReference(java.lang.String arg0, java.text.ParsePosition arg1, int arg2);

}

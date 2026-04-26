package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/RbnfLenientScanner.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface RbnfLenientScanner {

    // ========== МЕТОДЫ ==========

    public abstract boolean allIgnorable(java.lang.String arg0);

    public abstract int prefixLength(java.lang.String arg0, java.lang.String arg1);

    public abstract int[] findText(java.lang.String arg0, java.lang.String arg1, int arg2);

}

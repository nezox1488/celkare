package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UnicodeMatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface UnicodeMatcher {

    // ========== ПОЛЯ ==========
    public static final int U_MISMATCH = 0;
    public static final int U_PARTIAL_MATCH = 1;
    public static final int U_MATCH = 2;
    public static final char ETHER = 65535;

    // ========== МЕТОДЫ ==========

    public abstract int matches(com.ibm.icu.text.Replaceable arg0, int[] arg1, int arg2, boolean arg3);

    public abstract java.lang.String toPattern(boolean arg0);

    public abstract boolean matchesIndexValue(int arg0);

    public abstract void addMatchSetTo(com.ibm.icu.text.UnicodeSet arg0);

}

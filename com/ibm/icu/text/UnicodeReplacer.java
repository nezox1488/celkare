package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/UnicodeReplacer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract interface UnicodeReplacer {

    // ========== МЕТОДЫ ==========

    public abstract int replace(com.ibm.icu.text.Replaceable arg0, int arg1, int arg2, int[] arg3);

    public abstract java.lang.String toReplacerPattern(boolean arg0);

    public abstract void addReplacementSetTo(com.ibm.icu.text.UnicodeSet arg0);

}

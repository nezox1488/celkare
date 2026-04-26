package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/Replaceable.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Replaceable {

    // ========== МЕТОДЫ ==========

    public abstract int length();

    public abstract char charAt(int arg0);

    public abstract int char32At(int arg0);

    public abstract void getChars(int arg0, int arg1, char[] arg2, int arg3);

    public abstract void replace(int arg0, int arg1, java.lang.String arg2);

    public abstract void replace(int arg0, int arg1, char[] arg2, int arg3, int arg4);

    public abstract void copy(int arg0, int arg1, int arg2);

    public abstract boolean hasMetaData();

}

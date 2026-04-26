package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/ICUCache.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ICUCache {

    // ========== ПОЛЯ ==========
    public static final int SOFT = 0;
    public static final int WEAK = 1;
    public static final java.lang.Object NULL;

    // ========== МЕТОДЫ ==========

    public abstract void clear();

    public abstract void put(java.lang.Object arg0, java.lang.Object arg1);

    public abstract java.lang.Object get(java.lang.Object arg0);

}

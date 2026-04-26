package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/Freezable.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Freezable implements java.lang.Cloneable {

    // ========== МЕТОДЫ ==========

    public abstract boolean isFrozen();

    public abstract java.lang.Object freeze();

    public abstract java.lang.Object cloneAsThawed();

}

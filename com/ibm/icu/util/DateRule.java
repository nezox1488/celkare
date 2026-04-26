package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/DateRule.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface DateRule {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Date firstAfter(java.util.Date arg0);

    public abstract java.util.Date firstBetween(java.util.Date arg0, java.util.Date arg1);

    public abstract boolean isOn(java.util.Date arg0);

    public abstract boolean isBetween(java.util.Date arg0, java.util.Date arg1);

}

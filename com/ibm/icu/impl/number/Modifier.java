package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/Modifier.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Modifier {

    // ========== МЕТОДЫ ==========

    public abstract int apply(com.ibm.icu.impl.FormattedStringBuilder arg0, int arg1, int arg2);

    public abstract int getPrefixLength();

    public abstract int getCodePointCount();

    public abstract boolean isStrong();

    public abstract boolean containsField(java.text.Format$Field arg0);

    public abstract com.ibm.icu.impl.number.Modifier$Parameters getParameters();

    public abstract boolean semanticallyEquivalent(com.ibm.icu.impl.number.Modifier arg0);

}

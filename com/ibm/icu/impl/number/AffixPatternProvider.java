package com.ibm.icu.impl.number;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/number/AffixPatternProvider.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface AffixPatternProvider {

    // ========== ПОЛЯ ==========
    public static final int FLAG_POS_PREFIX = 256;
    public static final int FLAG_POS_SUFFIX = 0;
    public static final int FLAG_NEG_PREFIX = 768;
    public static final int FLAG_NEG_SUFFIX = 512;

    // ========== МЕТОДЫ ==========

    public abstract char charAt(int arg0, int arg1);

    public abstract int length(int arg0);

    public abstract java.lang.String getString(int arg0);

    public abstract boolean hasCurrencySign();

    public abstract boolean positiveHasPlusSign();

    public abstract boolean hasNegativeSubpattern();

    public abstract boolean negativeHasMinusSign();

    public abstract boolean containsSymbolType(int arg0);

    public abstract boolean hasBody();

}

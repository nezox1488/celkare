package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/PeriodFormatterFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface PeriodFormatterFactory {

    // ========== МЕТОДЫ ==========

    public abstract com.ibm.icu.impl.duration.PeriodFormatterFactory setLocale(java.lang.String arg0);

    public abstract com.ibm.icu.impl.duration.PeriodFormatterFactory setDisplayLimit(boolean arg0);

    public abstract com.ibm.icu.impl.duration.PeriodFormatterFactory setDisplayPastFuture(boolean arg0);

    public abstract com.ibm.icu.impl.duration.PeriodFormatterFactory setSeparatorVariant(int arg0);

    public abstract com.ibm.icu.impl.duration.PeriodFormatterFactory setUnitVariant(int arg0);

    public abstract com.ibm.icu.impl.duration.PeriodFormatterFactory setCountVariant(int arg0);

    public abstract com.ibm.icu.impl.duration.PeriodFormatter getFormatter();

}

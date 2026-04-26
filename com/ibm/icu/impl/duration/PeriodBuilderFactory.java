package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/PeriodBuilderFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface PeriodBuilderFactory {

    // ========== МЕТОДЫ ==========

    public abstract com.ibm.icu.impl.duration.PeriodBuilderFactory setAvailableUnitRange(com.ibm.icu.impl.duration.TimeUnit arg0, com.ibm.icu.impl.duration.TimeUnit arg1);

    public abstract com.ibm.icu.impl.duration.PeriodBuilderFactory setUnitIsAvailable(com.ibm.icu.impl.duration.TimeUnit arg0, boolean arg1);

    public abstract com.ibm.icu.impl.duration.PeriodBuilderFactory setMaxLimit(float arg0);

    public abstract com.ibm.icu.impl.duration.PeriodBuilderFactory setMinLimit(float arg0);

    public abstract com.ibm.icu.impl.duration.PeriodBuilderFactory setAllowZero(boolean arg0);

    public abstract com.ibm.icu.impl.duration.PeriodBuilderFactory setWeeksAloneOnly(boolean arg0);

    public abstract com.ibm.icu.impl.duration.PeriodBuilderFactory setAllowMilliseconds(boolean arg0);

    public abstract com.ibm.icu.impl.duration.PeriodBuilderFactory setLocale(java.lang.String arg0);

    public abstract com.ibm.icu.impl.duration.PeriodBuilderFactory setTimeZone(java.util.TimeZone arg0);

    public abstract com.ibm.icu.impl.duration.PeriodBuilder getFixedUnitBuilder(com.ibm.icu.impl.duration.TimeUnit arg0);

    public abstract com.ibm.icu.impl.duration.PeriodBuilder getSingleUnitBuilder();

    public abstract com.ibm.icu.impl.duration.PeriodBuilder getOneOrTwoUnitBuilder();

    public abstract com.ibm.icu.impl.duration.PeriodBuilder getMultiUnitBuilder(int arg0);

}

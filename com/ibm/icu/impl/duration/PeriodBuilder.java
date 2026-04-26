package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/PeriodBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface PeriodBuilder {

    // ========== МЕТОДЫ ==========

    public abstract com.ibm.icu.impl.duration.Period create(long arg0);

    public abstract com.ibm.icu.impl.duration.Period createWithReferenceDate(long arg0, long arg1);

    public abstract com.ibm.icu.impl.duration.PeriodBuilder withLocale(java.lang.String arg0);

    public abstract com.ibm.icu.impl.duration.PeriodBuilder withTimeZone(java.util.TimeZone arg0);

}

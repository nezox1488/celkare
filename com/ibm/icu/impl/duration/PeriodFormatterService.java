package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/PeriodFormatterService.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface PeriodFormatterService {

    // ========== МЕТОДЫ ==========

    public abstract com.ibm.icu.impl.duration.DurationFormatterFactory newDurationFormatterFactory();

    public abstract com.ibm.icu.impl.duration.PeriodFormatterFactory newPeriodFormatterFactory();

    public abstract com.ibm.icu.impl.duration.PeriodBuilderFactory newPeriodBuilderFactory();

    public abstract java.util.Collection getAvailableLocaleNames();

}

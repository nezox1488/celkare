package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/DurationFormatterFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface DurationFormatterFactory {

    // ========== МЕТОДЫ ==========

    public abstract com.ibm.icu.impl.duration.DurationFormatterFactory setPeriodFormatter(com.ibm.icu.impl.duration.PeriodFormatter arg0);

    public abstract com.ibm.icu.impl.duration.DurationFormatterFactory setPeriodBuilder(com.ibm.icu.impl.duration.PeriodBuilder arg0);

    public abstract com.ibm.icu.impl.duration.DurationFormatterFactory setFallback(com.ibm.icu.impl.duration.DateFormatter arg0);

    public abstract com.ibm.icu.impl.duration.DurationFormatterFactory setFallbackLimit(long arg0);

    public abstract com.ibm.icu.impl.duration.DurationFormatterFactory setLocale(java.lang.String arg0);

    public abstract com.ibm.icu.impl.duration.DurationFormatterFactory setTimeZone(java.util.TimeZone arg0);

    public abstract com.ibm.icu.impl.duration.DurationFormatter getFormatter();

}

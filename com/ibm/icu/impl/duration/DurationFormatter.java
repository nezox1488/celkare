package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/DurationFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface DurationFormatter {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String formatDurationFromNowTo(java.util.Date arg0);

    public abstract java.lang.String formatDurationFromNow(long arg0);

    public abstract java.lang.String formatDurationFrom(long arg0, long arg1);

    public abstract com.ibm.icu.impl.duration.DurationFormatter withLocale(java.lang.String arg0);

    public abstract com.ibm.icu.impl.duration.DurationFormatter withTimeZone(java.util.TimeZone arg0);

}

package com.ibm.icu.impl.duration;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/duration/DateFormatter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface DateFormatter {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String format(java.util.Date arg0);

    public abstract java.lang.String format(long arg0);

    public abstract com.ibm.icu.impl.duration.DateFormatter withLocale(java.lang.String arg0);

    public abstract com.ibm.icu.impl.duration.DateFormatter withTimeZone(java.util.TimeZone arg0);

}

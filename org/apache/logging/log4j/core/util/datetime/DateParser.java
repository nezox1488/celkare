package org.apache.logging.log4j.core.util.datetime;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/util/datetime/DateParser.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface DateParser {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Date parse(java.lang.String arg0) throws java.text.ParseException;

    public abstract java.util.Date parse(java.lang.String arg0, java.text.ParsePosition arg1);

    public abstract boolean parse(java.lang.String arg0, java.text.ParsePosition arg1, java.util.Calendar arg2);

    public abstract java.lang.String getPattern();

    public abstract java.util.TimeZone getTimeZone();

    public abstract java.util.Locale getLocale();

    public abstract java.lang.Object parseObject(java.lang.String arg0) throws java.text.ParseException;

    public abstract java.lang.Object parseObject(java.lang.String arg0, java.text.ParsePosition arg1);

}

package org.apache.commons.lang3.time;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/time/DatePrinter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface DatePrinter {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String format(long arg0);

    public abstract java.lang.String format(java.util.Date arg0);

    public abstract java.lang.String format(java.util.Calendar arg0);

    public abstract java.lang.StringBuffer format(long arg0, java.lang.StringBuffer arg1);

    public abstract java.lang.StringBuffer format(java.util.Date arg0, java.lang.StringBuffer arg1);

    public abstract java.lang.StringBuffer format(java.util.Calendar arg0, java.lang.StringBuffer arg1);

    public abstract java.lang.Appendable format(long arg0, java.lang.Appendable arg1);

    public abstract java.lang.Appendable format(java.util.Date arg0, java.lang.Appendable arg1);

    public abstract java.lang.Appendable format(java.util.Calendar arg0, java.lang.Appendable arg1);

    public abstract java.lang.String getPattern();

    public abstract java.util.TimeZone getTimeZone();

    public abstract java.util.Locale getLocale();

    public abstract java.lang.StringBuffer format(java.lang.Object arg0, java.lang.StringBuffer arg1, java.text.FieldPosition arg2);

}

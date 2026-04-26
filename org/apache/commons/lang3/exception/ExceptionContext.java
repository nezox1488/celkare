package org.apache.commons.lang3.exception;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/exception/ExceptionContext.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ExceptionContext {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.commons.lang3.exception.ExceptionContext addContextValue(java.lang.String arg0, java.lang.Object arg1);

    public abstract org.apache.commons.lang3.exception.ExceptionContext setContextValue(java.lang.String arg0, java.lang.Object arg1);

    public abstract java.util.List getContextValues(java.lang.String arg0);

    public abstract java.lang.Object getFirstContextValue(java.lang.String arg0);

    public abstract java.util.Set getContextLabels();

    public abstract java.util.List getContextEntries();

    public abstract java.lang.String getFormattedExceptionMessage(java.lang.String arg0);

}

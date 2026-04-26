package org.apache.commons.logging;

// Декомпилировано с демаппингом из: org/apache/commons/logging/Log.class
// Версия Java: 196653
// Обфусцированные имена заменены на читаемые

public abstract interface Log {

    // ========== МЕТОДЫ ==========

    public abstract boolean isDebugEnabled();

    public abstract boolean isErrorEnabled();

    public abstract boolean isFatalEnabled();

    public abstract boolean isInfoEnabled();

    public abstract boolean isTraceEnabled();

    public abstract boolean isWarnEnabled();

    public abstract void trace(java.lang.Object arg0);

    public abstract void trace(java.lang.Object arg0, java.lang.Throwable arg1);

    public abstract void debug(java.lang.Object arg0);

    public abstract void debug(java.lang.Object arg0, java.lang.Throwable arg1);

    public abstract void info(java.lang.Object arg0);

    public abstract void info(java.lang.Object arg0, java.lang.Throwable arg1);

    public abstract void warn(java.lang.Object arg0);

    public abstract void warn(java.lang.Object arg0, java.lang.Throwable arg1);

    public abstract void error(java.lang.Object arg0);

    public abstract void error(java.lang.Object arg0, java.lang.Throwable arg1);

    public abstract void fatal(java.lang.Object arg0);

    public abstract void fatal(java.lang.Object arg0, java.lang.Throwable arg1);

}

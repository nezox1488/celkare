package io.netty.util.internal.logging;

// Декомпилировано с демаппингом из: io/netty/util/internal/logging/InternalLogger.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface InternalLogger {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String name();

    public abstract boolean isTraceEnabled();

    public abstract void trace(java.lang.String arg0);

    public abstract void trace(java.lang.String arg0, java.lang.Object arg1);

    public abstract void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract void trace(java.lang.String arg0, java.lang.Object[] arg1);

    public abstract void trace(java.lang.String arg0, java.lang.Throwable arg1);

    public abstract void trace(java.lang.Throwable arg0);

    public abstract boolean isDebugEnabled();

    public abstract void debug(java.lang.String arg0);

    public abstract void debug(java.lang.String arg0, java.lang.Object arg1);

    public abstract void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract void debug(java.lang.String arg0, java.lang.Object[] arg1);

    public abstract void debug(java.lang.String arg0, java.lang.Throwable arg1);

    public abstract void debug(java.lang.Throwable arg0);

    public abstract boolean isInfoEnabled();

    public abstract void info(java.lang.String arg0);

    public abstract void info(java.lang.String arg0, java.lang.Object arg1);

    public abstract void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract void info(java.lang.String arg0, java.lang.Object[] arg1);

    public abstract void info(java.lang.String arg0, java.lang.Throwable arg1);

    public abstract void info(java.lang.Throwable arg0);

    public abstract boolean isWarnEnabled();

    public abstract void warn(java.lang.String arg0);

    public abstract void warn(java.lang.String arg0, java.lang.Object arg1);

    public abstract void warn(java.lang.String arg0, java.lang.Object[] arg1);

    public abstract void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract void warn(java.lang.String arg0, java.lang.Throwable arg1);

    public abstract void warn(java.lang.Throwable arg0);

    public abstract boolean isErrorEnabled();

    public abstract void error(java.lang.String arg0);

    public abstract void error(java.lang.String arg0, java.lang.Object arg1);

    public abstract void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract void error(java.lang.String arg0, java.lang.Object[] arg1);

    public abstract void error(java.lang.String arg0, java.lang.Throwable arg1);

    public abstract void error(java.lang.Throwable arg0);

    public abstract boolean isEnabled(io.netty.util.internal.logging.InternalLogLevel arg0);

    public abstract void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1);

    public abstract void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1, java.lang.Object arg2);

    public abstract void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1, java.lang.Object[] arg2);

    public abstract void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.String arg1, java.lang.Throwable arg2);

    public abstract void log(io.netty.util.internal.logging.InternalLogLevel arg0, java.lang.Throwable arg1);

}

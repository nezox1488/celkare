package org.apache.logging.log4j.core;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/LogEvent.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface LogEvent implements java.io.Serializable {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.LogEvent toImmutable();

    public abstract java.util.Map getContextMap();

    public abstract org.apache.logging.log4j.util.ReadOnlyStringMap getContextData();

    public abstract org.apache.logging.log4j.ThreadContext$ContextStack getContextStack();

    public abstract java.lang.String getLoggerFqcn();

    public abstract org.apache.logging.log4j.Level getLevel();

    public abstract java.lang.String getLoggerName();

    public abstract org.apache.logging.log4j.Marker getMarker();

    public abstract org.apache.logging.log4j.message.Message getMessage();

    public abstract long getTimeMillis();

    public abstract java.lang.StackTraceElement getSource();

    public abstract java.lang.String getThreadName();

    public abstract long getThreadId();

    public abstract int getThreadPriority();

    public abstract java.lang.Throwable getThrown();

    public abstract org.apache.logging.log4j.core.impl.ThrowableProxy getThrownProxy();

    public abstract boolean isEndOfBatch();

    public abstract boolean isIncludeLocation();

    public abstract void setEndOfBatch(boolean arg0);

    public abstract void setIncludeLocation(boolean arg0);

    public abstract long getNanoTime();

}

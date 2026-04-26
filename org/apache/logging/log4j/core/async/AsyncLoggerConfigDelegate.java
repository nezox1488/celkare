package org.apache.logging.log4j.core.async;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/async/AsyncLoggerConfigDelegate.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface AsyncLoggerConfigDelegate {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.jmx.RingBufferAdmin createRingBufferAdmin(java.lang.String arg0, java.lang.String arg1);

    public abstract org.apache.logging.log4j.core.async.EventRoute getEventRoute(org.apache.logging.log4j.Level arg0);

    public abstract void enqueueEvent(org.apache.logging.log4j.core.LogEvent arg0, org.apache.logging.log4j.core.async.AsyncLoggerConfig arg1);

    public abstract boolean tryEnqueue(org.apache.logging.log4j.core.LogEvent arg0, org.apache.logging.log4j.core.async.AsyncLoggerConfig arg1);

    public abstract void setLogEventFactory(org.apache.logging.log4j.core.impl.LogEventFactory arg0);

}

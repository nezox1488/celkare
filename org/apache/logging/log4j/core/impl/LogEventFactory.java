package org.apache.logging.log4j.core.impl;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/impl/LogEventFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface LogEventFactory {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.LogEvent createEvent(java.lang.String arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, org.apache.logging.log4j.Level arg3, org.apache.logging.log4j.message.Message arg4, java.util.List arg5, java.lang.Throwable arg6);

}

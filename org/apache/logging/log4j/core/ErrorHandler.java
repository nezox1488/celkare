package org.apache.logging.log4j.core;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/ErrorHandler.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ErrorHandler {

    // ========== МЕТОДЫ ==========

    public abstract void error(java.lang.String arg0);

    public abstract void error(java.lang.String arg0, java.lang.Throwable arg1);

    public abstract void error(java.lang.String arg0, org.apache.logging.log4j.core.LogEvent arg1, java.lang.Throwable arg2);

}

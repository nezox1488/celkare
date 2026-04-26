package org.apache.logging.log4j.core;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/Appender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Appender implements org.apache.logging.log4j.core.LifeCycle {

    // ========== ПОЛЯ ==========
    public static final java.lang.String ELEMENT_TYPE = "appender";

    // ========== МЕТОДЫ ==========

    public abstract void append(org.apache.logging.log4j.core.LogEvent arg0);

    public abstract java.lang.String getName();

    public abstract org.apache.logging.log4j.core.Layout getLayout();

    public abstract boolean ignoreExceptions();

    public abstract org.apache.logging.log4j.core.ErrorHandler getHandler();

    public abstract void setHandler(org.apache.logging.log4j.core.ErrorHandler arg0);

}

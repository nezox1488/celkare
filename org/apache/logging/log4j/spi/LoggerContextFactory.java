package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/LoggerContextFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface LoggerContextFactory {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.spi.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, java.lang.Object arg2, boolean arg3);

    public abstract org.apache.logging.log4j.spi.LoggerContext getContext(java.lang.String arg0, java.lang.ClassLoader arg1, java.lang.Object arg2, boolean arg3, java.net.URI arg4, java.lang.String arg5);

    public abstract void removeContext(org.apache.logging.log4j.spi.LoggerContext arg0);

}

package org.apache.logging.log4j.spi;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/spi/LoggerContext.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface LoggerContext {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object getExternalContext();

    public abstract org.apache.logging.log4j.spi.ExtendedLogger getLogger(java.lang.String arg0);

    public abstract org.apache.logging.log4j.spi.ExtendedLogger getLogger(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1);

    public abstract boolean hasLogger(java.lang.String arg0);

    public abstract boolean hasLogger(java.lang.String arg0, org.apache.logging.log4j.message.MessageFactory arg1);

    public abstract boolean hasLogger(java.lang.String arg0, java.lang.Class arg1);

}

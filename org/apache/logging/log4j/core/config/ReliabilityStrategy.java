package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/ReliabilityStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface ReliabilityStrategy {

    // ========== МЕТОДЫ ==========

    public abstract void log(org.apache.logging.log4j.util.Supplier arg0, java.lang.String arg1, java.lang.String arg2, org.apache.logging.log4j.Marker arg3, org.apache.logging.log4j.Level arg4, org.apache.logging.log4j.message.Message arg5, java.lang.Throwable arg6);

    public abstract void log(org.apache.logging.log4j.util.Supplier arg0, org.apache.logging.log4j.core.LogEvent arg1);

    public abstract org.apache.logging.log4j.core.config.LoggerConfig getActiveLoggerConfig(org.apache.logging.log4j.util.Supplier arg0);

    public abstract void afterLogEvent();

    public abstract void beforeStopAppenders();

    public abstract void beforeStopConfiguration(org.apache.logging.log4j.core.config.Configuration arg0);

}

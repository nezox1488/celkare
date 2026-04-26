package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/RolloverStrategy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface RolloverStrategy {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.appender.rolling.RolloverDescription rollover(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0) throws java.lang.SecurityException;

}

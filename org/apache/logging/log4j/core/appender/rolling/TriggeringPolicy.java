package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/TriggeringPolicy.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface TriggeringPolicy {

    // ========== МЕТОДЫ ==========

    public abstract void initialize(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0);

    public abstract boolean isTriggeringEvent(org.apache.logging.log4j.core.LogEvent arg0);

}

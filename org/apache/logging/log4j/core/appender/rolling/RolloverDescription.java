package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/RolloverDescription.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface RolloverDescription {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getActiveFileName();

    public abstract boolean getAppend();

    public abstract org.apache.logging.log4j.core.appender.rolling.action.Action getSynchronous();

    public abstract org.apache.logging.log4j.core.appender.rolling.action.Action getAsynchronous();

}

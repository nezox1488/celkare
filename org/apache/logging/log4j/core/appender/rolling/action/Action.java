package org.apache.logging.log4j.core.appender.rolling.action;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/action/Action.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Action implements java.lang.Runnable {

    // ========== МЕТОДЫ ==========

    public abstract boolean execute() throws java.io.IOException;

    public abstract void close();

    public abstract boolean isComplete();

}

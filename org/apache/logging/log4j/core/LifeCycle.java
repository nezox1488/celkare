package org.apache.logging.log4j.core;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/LifeCycle.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface LifeCycle {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.logging.log4j.core.LifeCycle$State getState();

    public abstract void initialize();

    public abstract void start();

    public abstract void stop();

    public abstract boolean isStarted();

    public abstract boolean isStopped();

}

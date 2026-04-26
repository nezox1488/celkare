package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/ThreadProperties.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ThreadProperties {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Thread$State state();

    public abstract int priority();

    public abstract boolean isInterrupted();

    public abstract boolean isDaemon();

    public abstract java.lang.String name();

    public abstract long method10();

    public abstract java.lang.StackTraceElement[] stackTrace();

    public abstract boolean isAlive();

}

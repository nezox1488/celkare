package org.apache.commons.lang3.concurrent;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/concurrent/CircuitBreaker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface CircuitBreaker {

    // ========== МЕТОДЫ ==========

    public abstract boolean isOpen();

    public abstract boolean isClosed();

    public abstract boolean checkState();

    public abstract void close();

    public abstract void open();

    public abstract boolean incrementAndCheckState(java.lang.Object arg0);

}

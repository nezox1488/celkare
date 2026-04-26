package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/RejectedExecutionHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface RejectedExecutionHandler {

    // ========== МЕТОДЫ ==========

    public abstract void rejected(java.lang.Runnable arg0, io.netty.util.concurrent.SingleThreadEventExecutor arg1);

}

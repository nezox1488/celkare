package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/GenericProgressiveFutureListener.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface GenericProgressiveFutureListener implements io.netty.util.concurrent.GenericFutureListener {

    // ========== МЕТОДЫ ==========

    public abstract void operationProgressed(io.netty.util.concurrent.ProgressiveFuture arg0, long arg1, long arg2) throws java.lang.Exception;

}

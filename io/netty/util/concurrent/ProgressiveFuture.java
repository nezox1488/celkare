package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/ProgressiveFuture.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ProgressiveFuture implements io.netty.util.concurrent.Future {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.util.concurrent.ProgressiveFuture addListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.util.concurrent.ProgressiveFuture addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.util.concurrent.ProgressiveFuture removeListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.util.concurrent.ProgressiveFuture removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.util.concurrent.ProgressiveFuture sync() throws java.lang.InterruptedException;

    public abstract io.netty.util.concurrent.ProgressiveFuture syncUninterruptibly();

    public abstract io.netty.util.concurrent.ProgressiveFuture await() throws java.lang.InterruptedException;

    public abstract io.netty.util.concurrent.ProgressiveFuture awaitUninterruptibly();

}

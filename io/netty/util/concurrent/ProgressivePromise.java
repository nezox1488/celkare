package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/ProgressivePromise.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ProgressivePromise implements io.netty.util.concurrent.Promise, io.netty.util.concurrent.ProgressiveFuture {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.util.concurrent.ProgressivePromise setProgress(long arg0, long arg1);

    public abstract boolean tryProgress(long arg0, long arg1);

    public abstract io.netty.util.concurrent.ProgressivePromise setSuccess(java.lang.Object arg0);

    public abstract io.netty.util.concurrent.ProgressivePromise setFailure(java.lang.Throwable arg0);

    public abstract io.netty.util.concurrent.ProgressivePromise addListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.util.concurrent.ProgressivePromise addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.util.concurrent.ProgressivePromise removeListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.util.concurrent.ProgressivePromise removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.util.concurrent.ProgressivePromise await() throws java.lang.InterruptedException;

    public abstract io.netty.util.concurrent.ProgressivePromise awaitUninterruptibly();

    public abstract io.netty.util.concurrent.ProgressivePromise sync() throws java.lang.InterruptedException;

    public abstract io.netty.util.concurrent.ProgressivePromise syncUninterruptibly();

}

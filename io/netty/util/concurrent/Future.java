package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/Future.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Future implements java.util.concurrent.Future {

    // ========== МЕТОДЫ ==========

    public abstract boolean isSuccess();

    public abstract boolean isCancellable();

    public abstract java.lang.Throwable cause();

    public abstract io.netty.util.concurrent.Future addListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.util.concurrent.Future addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.util.concurrent.Future removeListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.util.concurrent.Future removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.util.concurrent.Future sync() throws java.lang.InterruptedException;

    public abstract io.netty.util.concurrent.Future syncUninterruptibly();

    public abstract io.netty.util.concurrent.Future await() throws java.lang.InterruptedException;

    public abstract io.netty.util.concurrent.Future awaitUninterruptibly();

    public abstract boolean await(long arg0, java.util.concurrent.TimeUnit arg1) throws java.lang.InterruptedException;

    public abstract boolean await(long arg0) throws java.lang.InterruptedException;

    public abstract boolean awaitUninterruptibly(long arg0, java.util.concurrent.TimeUnit arg1);

    public abstract boolean awaitUninterruptibly(long arg0);

    public abstract java.lang.Object getNow();

    public abstract boolean cancel(boolean arg0);

}

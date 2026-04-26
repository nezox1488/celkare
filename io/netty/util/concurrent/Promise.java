package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/Promise.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Promise implements io.netty.util.concurrent.Future {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.util.concurrent.Promise setSuccess(java.lang.Object arg0);

    public abstract boolean trySuccess(java.lang.Object arg0);

    public abstract io.netty.util.concurrent.Promise setFailure(java.lang.Throwable arg0);

    public abstract boolean tryFailure(java.lang.Throwable arg0);

    public abstract boolean setUncancellable();

    public abstract io.netty.util.concurrent.Promise addListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.util.concurrent.Promise addListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.util.concurrent.Promise removeListener(io.netty.util.concurrent.GenericFutureListener arg0);

    public abstract io.netty.util.concurrent.Promise removeListeners(io.netty.util.concurrent.GenericFutureListener[] arg0);

    public abstract io.netty.util.concurrent.Promise await() throws java.lang.InterruptedException;

    public abstract io.netty.util.concurrent.Promise awaitUninterruptibly();

    public abstract io.netty.util.concurrent.Promise sync() throws java.lang.InterruptedException;

    public abstract io.netty.util.concurrent.Promise syncUninterruptibly();

}

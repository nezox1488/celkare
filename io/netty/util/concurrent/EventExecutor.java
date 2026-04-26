package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/EventExecutor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface EventExecutor implements io.netty.util.concurrent.EventExecutorGroup {

    // ========== МЕТОДЫ ==========

    public abstract io.netty.util.concurrent.EventExecutor next();

    public abstract io.netty.util.concurrent.EventExecutorGroup parent();

    public abstract boolean inEventLoop();

    public abstract boolean inEventLoop(java.lang.Thread arg0);

    public abstract io.netty.util.concurrent.Promise newPromise();

    public abstract io.netty.util.concurrent.ProgressivePromise newProgressivePromise();

    public abstract io.netty.util.concurrent.Future newSucceededFuture(java.lang.Object arg0);

    public abstract io.netty.util.concurrent.Future newFailedFuture(java.lang.Throwable arg0);

}

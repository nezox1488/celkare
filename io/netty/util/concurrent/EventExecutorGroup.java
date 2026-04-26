package io.netty.util.concurrent;

// Декомпилировано с демаппингом из: io/netty/util/concurrent/EventExecutorGroup.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface EventExecutorGroup implements java.util.concurrent.ScheduledExecutorService, java.lang.Iterable {

    // ========== МЕТОДЫ ==========

    public abstract boolean isShuttingDown();

    public abstract io.netty.util.concurrent.Future shutdownGracefully();

    public abstract io.netty.util.concurrent.Future shutdownGracefully(long arg0, long arg1, java.util.concurrent.TimeUnit arg2);

    public abstract io.netty.util.concurrent.Future terminationFuture();

    public abstract void shutdown();

    public abstract java.util.List shutdownNow();

    public abstract io.netty.util.concurrent.EventExecutor next();

    public abstract java.util.Iterator iterator();

    public abstract io.netty.util.concurrent.Future submit(java.lang.Runnable arg0);

    public abstract io.netty.util.concurrent.Future submit(java.lang.Runnable arg0, java.lang.Object arg1);

    public abstract io.netty.util.concurrent.Future submit(java.util.concurrent.Callable arg0);

    public abstract io.netty.util.concurrent.ScheduledFuture schedule(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2);

    public abstract io.netty.util.concurrent.ScheduledFuture schedule(java.util.concurrent.Callable arg0, long arg1, java.util.concurrent.TimeUnit arg2);

    public abstract io.netty.util.concurrent.ScheduledFuture scheduleAtFixedRate(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3);

    public abstract io.netty.util.concurrent.ScheduledFuture scheduleWithFixedDelay(java.lang.Runnable arg0, long arg1, long arg2, java.util.concurrent.TimeUnit arg3);

}

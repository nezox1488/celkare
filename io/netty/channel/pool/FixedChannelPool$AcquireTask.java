package io.netty.channel.pool;

// Декомпилировано с демаппингом из: io/netty/channel/pool/FixedChannelPool$AcquireTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class FixedChannelPool$AcquireTask extends io.netty.channel.pool.FixedChannelPool$AcquireListener {

    // ========== ПОЛЯ ==========
    final io.netty.util.concurrent.Promise promise;
    final long expireNanoTime;
    java.util.concurrent.ScheduledFuture timeoutFuture;
    final io.netty.channel.pool.FixedChannelPool this$0;

    // ========== МЕТОДЫ ==========

    public FixedChannelPool$AcquireTask(io.netty.channel.pool.FixedChannelPool arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool$AcquireListener.<init>, java.lang.System.nanoTime, io.netty.channel.pool.FixedChannelPool.access$700, io.netty.channel.pool.FixedChannelPool.access$400, io.netty.util.concurrent.EventExecutor.newPromise
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool$AcquireTask.this$0, io.netty.channel.pool.FixedChannelPool$AcquireTask.expireNanoTime, io.netty.channel.pool.FixedChannelPool$AcquireTask.promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

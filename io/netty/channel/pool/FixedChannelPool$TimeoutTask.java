package io.netty.channel.pool;

// Декомпилировано с демаппингом из: io/netty/channel/pool/FixedChannelPool$TimeoutTask.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class FixedChannelPool$TimeoutTask implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    static final boolean $assertionsDisabled;
    final io.netty.channel.pool.FixedChannelPool this$0;

    // ========== МЕТОДЫ ==========

    private FixedChannelPool$TimeoutTask(io.netty.channel.pool.FixedChannelPool arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool$TimeoutTask.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void run() {
        // Байткод инструкций: 47
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool.access$400, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, java.lang.System.nanoTime, io.netty.channel.pool.FixedChannelPool.access$800
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool$TimeoutTask.$assertionsDisabled, io.netty.channel.pool.FixedChannelPool$TimeoutTask.this$0, io.netty.channel.pool.FixedChannelPool$AcquireTask.expireNanoTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void onTimeout(io.netty.channel.pool.FixedChannelPool$AcquireTask arg0);

    FixedChannelPool$TimeoutTask(io.netty.channel.pool.FixedChannelPool arg0, io.netty.channel.pool.FixedChannelPool$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool$TimeoutTask.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

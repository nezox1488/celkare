package io.netty.channel.pool;

// Декомпилировано с демаппингом из: io/netty/channel/pool/FixedChannelPool$AcquireListener.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class FixedChannelPool$AcquireListener implements io.netty.util.concurrent.FutureListener {

    // ========== ПОЛЯ ==========
    private final io.netty.util.concurrent.Promise originalPromise;
    protected boolean acquired;
    static final boolean $assertionsDisabled;
    final io.netty.channel.pool.FixedChannelPool this$0;

    // ========== МЕТОДЫ ==========

    FixedChannelPool$AcquireListener(io.netty.channel.pool.FixedChannelPool arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool$AcquireListener.this$0, io.netty.channel.pool.FixedChannelPool$AcquireListener.originalPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 63
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool.access$400, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.pool.FixedChannelPool.access$500, io.netty.util.concurrent.Future.isSuccess и другие...
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool$AcquireListener.$assertionsDisabled, io.netty.channel.pool.FixedChannelPool$AcquireListener.this$0, io.netty.channel.pool.FixedChannelPool$AcquireListener.originalPromise, io.netty.channel.pool.FixedChannelPool.POOL_CLOSED_ON_ACQUIRE_EXCEPTION, io.netty.channel.pool.FixedChannelPool$AcquireListener.acquired
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void acquired() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.pool.FixedChannelPool.access$1108
        // Доступ к полям: io.netty.channel.pool.FixedChannelPool$AcquireListener.acquired, io.netty.channel.pool.FixedChannelPool$AcquireListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

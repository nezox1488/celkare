package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ChannelFlushPromiseNotifier$DefaultFlushCheckpoint.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class ChannelFlushPromiseNotifier$DefaultFlushCheckpoint implements io.netty.channel.ChannelFlushPromiseNotifier$FlushCheckpoint {

    // ========== ПОЛЯ ==========
    private long checkpoint;
    private final io.netty.channel.ChannelPromise future;

    // ========== МЕТОДЫ ==========

    ChannelFlushPromiseNotifier$DefaultFlushCheckpoint(long arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.channel.ChannelFlushPromiseNotifier$DefaultFlushCheckpoint.checkpoint, io.netty.channel.ChannelFlushPromiseNotifier$DefaultFlushCheckpoint.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long flushCheckpoint() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.ChannelFlushPromiseNotifier$DefaultFlushCheckpoint.checkpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void flushCheckpoint(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.ChannelFlushPromiseNotifier$DefaultFlushCheckpoint.checkpoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelPromise promise() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.ChannelFlushPromiseNotifier$DefaultFlushCheckpoint.future
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

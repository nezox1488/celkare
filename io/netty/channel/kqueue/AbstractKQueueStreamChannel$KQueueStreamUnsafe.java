package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/AbstractKQueueStreamChannel$KQueueStreamUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class AbstractKQueueStreamChannel$KQueueStreamUnsafe extends io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe {

    // ========== ПОЛЯ ==========
    final io.netty.channel.kqueue.AbstractKQueueStreamChannel this$0;

    // ========== МЕТОДЫ ==========

    AbstractKQueueStreamChannel$KQueueStreamUnsafe(io.netty.channel.kqueue.AbstractKQueueStreamChannel arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.<init>
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.concurrent.Executor prepareToClose() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.prepareToClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void readReady(io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle arg0) {
        // Байткод инструкций: 126
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.config, io.netty.channel.kqueue.AbstractKQueueStreamChannel.shouldBreakReadReady, io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe.clearReadFilter0, io.netty.channel.kqueue.AbstractKQueueStreamChannel.pipeline, io.netty.channel.ChannelConfig.getAllocator и другие...
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe.this$0, io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleReadException(io.netty.channel.ChannelPipeline arg0, io.netty.buffer.ByteBuf arg1, java.lang.Throwable arg2, boolean arg3, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle arg4) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.channel.ChannelPipeline.fireChannelRead, io.netty.buffer.ByteBuf.release, io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe.failConnectPromise, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.readComplete
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

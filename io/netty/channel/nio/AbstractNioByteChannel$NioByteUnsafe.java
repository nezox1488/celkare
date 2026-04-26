package io.netty.channel.nio;

// Декомпилировано с демаппингом из: io/netty/channel/nio/AbstractNioByteChannel$NioByteUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class AbstractNioByteChannel$NioByteUnsafe extends io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe {

    // ========== ПОЛЯ ==========
    final io.netty.channel.nio.AbstractNioByteChannel this$0;

    // ========== МЕТОДЫ ==========

    protected AbstractNioByteChannel$NioByteUnsafe(io.netty.channel.nio.AbstractNioByteChannel arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.<init>
        // Доступ к полям: io.netty.channel.nio.AbstractNioByteChannel$NioByteUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void closeOnRead(io.netty.channel.ChannelPipeline arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.isInputShutdown0, io.netty.channel.nio.AbstractNioByteChannel.config, io.netty.channel.nio.AbstractNioByteChannel.access$000, io.netty.channel.nio.AbstractNioByteChannel.shutdownInput, io.netty.channel.ChannelPipeline.fireUserEventTriggered
        // Доступ к полям: io.netty.channel.nio.AbstractNioByteChannel$NioByteUnsafe.this$0, io.netty.channel.socket.ChannelInputShutdownEvent.INSTANCE, io.netty.channel.socket.ChannelInputShutdownReadComplete.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleReadException(io.netty.channel.ChannelPipeline arg0, io.netty.buffer.ByteBuf arg1, java.lang.Throwable arg2, boolean arg3, io.netty.channel.RecvByteBufAllocator$Handle arg4) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.channel.ChannelPipeline.fireChannelRead, io.netty.buffer.ByteBuf.release, io.netty.channel.RecvByteBufAllocator$Handle.readComplete, io.netty.channel.ChannelPipeline.fireChannelReadComplete
        // Доступ к полям: io.netty.channel.nio.AbstractNioByteChannel$NioByteUnsafe.this$0, io.netty.channel.nio.AbstractNioByteChannel.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void read() {
        // Байткод инструкций: 142
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.config, io.netty.channel.nio.AbstractNioByteChannel.shouldBreakReadReady, io.netty.channel.nio.AbstractNioByteChannel.clearReadPending, io.netty.channel.nio.AbstractNioByteChannel.pipeline, io.netty.channel.ChannelConfig.getAllocator и другие...
        // Доступ к полям: io.netty.channel.nio.AbstractNioByteChannel$NioByteUnsafe.this$0, io.netty.channel.nio.AbstractNioByteChannel.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

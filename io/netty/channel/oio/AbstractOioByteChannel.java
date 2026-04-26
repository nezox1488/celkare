package io.netty.channel.oio;

// Декомпилировано с демаппингом из: io/netty/channel/oio/AbstractOioByteChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractOioByteChannel extends io.netty.channel.oio.AbstractOioChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final java.lang.String EXPECTED_TYPES;

    // ========== МЕТОДЫ ==========

    protected AbstractOioByteChannel(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.oio.AbstractOioChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.oio.AbstractOioByteChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract boolean isInputShutdown();

    protected abstract io.netty.channel.ChannelFuture shutdownInput();

    private void closeOnRead(io.netty.channel.ChannelPipeline arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.channel.oio.AbstractOioByteChannel.isOpen, io.netty.channel.oio.AbstractOioByteChannel.config, io.netty.channel.ChannelConfig.getOption, java.lang.Boolean.equals, io.netty.channel.oio.AbstractOioByteChannel.shutdownInput
        // Доступ к полям: java.lang.Boolean.TRUE, io.netty.channel.ChannelOption.ALLOW_HALF_CLOSURE, io.netty.channel.socket.ChannelInputShutdownEvent.INSTANCE, io.netty.channel.socket.ChannelInputShutdownReadComplete.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleReadException(io.netty.channel.ChannelPipeline arg0, io.netty.buffer.ByteBuf arg1, java.lang.Throwable arg2, boolean arg3, io.netty.channel.RecvByteBufAllocator$Handle arg4) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.channel.ChannelPipeline.fireChannelRead, io.netty.buffer.ByteBuf.release, io.netty.channel.RecvByteBufAllocator$Handle.readComplete, io.netty.channel.ChannelPipeline.fireChannelReadComplete
        // Доступ к полям: io.netty.channel.oio.AbstractOioByteChannel.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doRead() {
        // Байткод инструкций: 232
        // Вызовы методов: io.netty.channel.oio.AbstractOioByteChannel.config, io.netty.channel.oio.AbstractOioByteChannel.isInputShutdown, io.netty.channel.oio.AbstractOioByteChannel.pipeline, io.netty.channel.ChannelConfig.getAllocator, io.netty.channel.oio.AbstractOioByteChannel.unsafe и другие...
        // Доступ к полям: io.netty.channel.oio.AbstractOioByteChannel.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 83
        // Строковые константы: "unsupported message type: "
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.current, io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.oio.AbstractOioByteChannel.doWriteBytes, io.netty.channel.ChannelOutboundBuffer.progress, io.netty.channel.ChannelOutboundBuffer.remove и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final java.lang.Object filterOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 25
        // Строковые константы: "unsupported message type: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.toString, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: io.netty.channel.oio.AbstractOioByteChannel.EXPECTED_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract int available();

    protected abstract int doReadBytes(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception;

    protected abstract void doWriteBytes(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception;

    protected abstract void doWriteFileRegion(io.netty.channel.FileRegion arg0) throws java.lang.Exception;

}

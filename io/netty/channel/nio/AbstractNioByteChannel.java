package io.netty.channel.nio;

// Декомпилировано с демаппингом из: io/netty/channel/nio/AbstractNioByteChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractNioByteChannel extends io.netty.channel.nio.AbstractNioChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final java.lang.String EXPECTED_TYPES;
    private final java.lang.Runnable flushTask;
    private boolean inputClosedSeenErrorOnRead;

    // ========== МЕТОДЫ ==========

    protected AbstractNioByteChannel(io.netty.channel.Channel arg0, java.nio.channels.SelectableChannel arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.<init>, io.netty.channel.nio.AbstractNioByteChannel$1.<init>
        // Доступ к полям: io.netty.channel.nio.AbstractNioByteChannel.flushTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract io.netty.channel.ChannelFuture shutdownInput();

    protected boolean isInputShutdown0() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe newUnsafe() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel$NioByteUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.nio.AbstractNioByteChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final boolean shouldBreakReadReady(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.isInputShutdown0, io.netty.channel.nio.AbstractNioByteChannel.isAllowHalfClosure
        // Доступ к полям: io.netty.channel.nio.AbstractNioByteChannel.inputClosedSeenErrorOnRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isAllowHalfClosure(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.socket.SocketChannelConfig.isAllowHalfClosure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final int doWrite0(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.current, io.netty.channel.nio.AbstractNioByteChannel.doWriteInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int doWriteInternal(io.netty.channel.ChannelOutboundBuffer arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 88
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.channel.ChannelOutboundBuffer.remove, io.netty.channel.nio.AbstractNioByteChannel.doWriteBytes, io.netty.channel.ChannelOutboundBuffer.progress, io.netty.channel.FileRegion.transferred и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.config, io.netty.channel.ChannelConfig.getWriteSpinCount, io.netty.channel.ChannelOutboundBuffer.current, io.netty.channel.nio.AbstractNioByteChannel.clearOpWrite, io.netty.channel.nio.AbstractNioByteChannel.doWriteInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final java.lang.Object filterOutboundMessage(java.lang.Object arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "unsupported message type: "
        // Вызовы методов: io.netty.buffer.ByteBuf.isDirect, io.netty.channel.nio.AbstractNioByteChannel.newDirectBuffer, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.internal.StringUtil.simpleClassName
        // Доступ к полям: io.netty.channel.nio.AbstractNioByteChannel.EXPECTED_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void incompleteWrite(boolean arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.setOpWrite, io.netty.channel.nio.AbstractNioByteChannel.clearOpWrite, io.netty.channel.nio.AbstractNioByteChannel.eventLoop, io.netty.channel.nio.NioEventLoop.execute
        // Доступ к полям: io.netty.channel.nio.AbstractNioByteChannel.flushTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract long doWriteFileRegion(io.netty.channel.FileRegion arg0) throws java.lang.Exception;

    protected abstract int doReadBytes(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception;

    protected abstract int doWriteBytes(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception;

    protected final void setOpWrite() {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.selectionKey, java.nio.channels.SelectionKey.isValid, java.nio.channels.SelectionKey.interestOps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void clearOpWrite() {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.selectionKey, java.nio.channels.SelectionKey.isValid, java.nio.channels.SelectionKey.interestOps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$000(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.nio.AbstractNioByteChannel.isAllowHalfClosure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$102(io.netty.channel.nio.AbstractNioByteChannel arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.nio.AbstractNioByteChannel.inputClosedSeenErrorOnRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

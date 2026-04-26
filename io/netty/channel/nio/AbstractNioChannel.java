package io.netty.channel.nio;

// Декомпилировано с демаппингом из: io/netty/channel/nio/AbstractNioChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractNioChannel extends io.netty.channel.AbstractChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.nio.channels.ClosedChannelException DO_CLOSE_CLOSED_CHANNEL_EXCEPTION;
    private final java.nio.channels.SelectableChannel field129;
    protected final int readInterestOp;
    volatile java.nio.channels.SelectionKey selectionKey;
    boolean readPending;
    private final java.lang.Runnable clearReadPendingRunnable;
    private io.netty.channel.ChannelPromise connectPromise;
    private java.util.concurrent.ScheduledFuture connectTimeoutFuture;
    private java.net.SocketAddress requestedRemoteAddress;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected AbstractNioChannel(io.netty.channel.Channel arg0, java.nio.channels.SelectableChannel arg1, int arg2) {
        // Байткод инструкций: 47
        // Строковые константы: "Failed to close a partially in...", "Failed to enter non-blocking m..."
        // Вызовы методов: io.netty.channel.AbstractChannel.<init>, io.netty.channel.nio.AbstractNioChannel$1.<init>, java.nio.channels.SelectableChannel.configureBlocking, java.nio.channels.SelectableChannel.close, io.netty.util.internal.logging.InternalLogger.isWarnEnabled
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.clearReadPendingRunnable, io.netty.channel.nio.AbstractNioChannel.ch, io.netty.channel.nio.AbstractNioChannel.readInterestOp, io.netty.channel.nio.AbstractNioChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.channels.SelectableChannel.isOpen
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.nio.AbstractNioChannel$NioUnsafe unsafe() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.nio.channels.SelectableChannel javaChannel() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.nio.NioEventLoop eventLoop() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel.eventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.nio.channels.SelectionKey selectionKey() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.$assertionsDisabled, io.netty.channel.nio.AbstractNioChannel.selectionKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isReadPending() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void setReadPending(boolean arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.isRegistered, io.netty.channel.nio.AbstractNioChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.nio.AbstractNioChannel.setReadPending0, io.netty.channel.nio.AbstractNioChannel$2.<init>
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void clearReadPending() {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.isRegistered, io.netty.channel.nio.AbstractNioChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.nio.AbstractNioChannel.clearReadPending0, io.netty.channel.EventLoop.execute
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.clearReadPendingRunnable, io.netty.channel.nio.AbstractNioChannel.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setReadPending0(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.unsafe, io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.removeReadOp
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearReadPending0() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.unsafe, io.netty.channel.nio.AbstractNioChannel$AbstractNioUnsafe.removeReadOp
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isCompatible(io.netty.channel.EventLoop arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doRegister() throws java.lang.Exception {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.javaChannel, io.netty.channel.nio.AbstractNioChannel.eventLoop, io.netty.channel.nio.NioEventLoop.unwrappedSelector, java.nio.channels.SelectableChannel.register, io.netty.channel.nio.NioEventLoop.selectNow
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.selectionKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDeregister() throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.eventLoop, io.netty.channel.nio.AbstractNioChannel.selectionKey, io.netty.channel.nio.NioEventLoop.cancel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doBeginRead() throws java.lang.Exception {
        // Байткод инструкций: 28
        // Вызовы методов: java.nio.channels.SelectionKey.isValid, java.nio.channels.SelectionKey.interestOps
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.selectionKey, io.netty.channel.nio.AbstractNioChannel.readPending, io.netty.channel.nio.AbstractNioChannel.readInterestOp
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception;

    protected abstract void doFinishConnect() throws java.lang.Exception;

    protected final io.netty.buffer.ByteBuf newDirectBuffer(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.util.ReferenceCountUtil.safeRelease, io.netty.channel.nio.AbstractNioChannel.alloc, io.netty.buffer.ByteBufAllocator.isDirectBufferPooled, io.netty.buffer.ByteBufAllocator.directBuffer
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.buffer.ByteBuf newDirectBuffer(io.netty.util.ReferenceCounted arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.util.ReferenceCountUtil.safeRelease, io.netty.channel.nio.AbstractNioChannel.alloc, io.netty.buffer.ByteBufAllocator.isDirectBufferPooled, io.netty.buffer.ByteBufAllocator.directBuffer и другие...
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.ChannelPromise.tryFailure, java.util.concurrent.ScheduledFuture.cancel
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.connectPromise, io.netty.channel.nio.AbstractNioChannel.DO_CLOSE_CLOSED_CHANNEL_EXCEPTION, io.netty.channel.nio.AbstractNioChannel.connectTimeoutFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.Channel$Unsafe unsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.EventLoop eventLoop() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.eventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.channel.nio.AbstractNioChannel arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.clearReadPending0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.channel.nio.AbstractNioChannel arg0, boolean arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.nio.AbstractNioChannel.setReadPending0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.channel.ChannelPromise access$200(io.netty.channel.nio.AbstractNioChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.connectPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelPromise access$202(io.netty.channel.nio.AbstractNioChannel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.connectPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.net.SocketAddress access$302(io.netty.channel.nio.AbstractNioChannel arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.requestedRemoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.ScheduledFuture access$402(io.netty.channel.nio.AbstractNioChannel arg0, java.util.concurrent.ScheduledFuture arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.connectTimeoutFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.ScheduledFuture access$400(io.netty.channel.nio.AbstractNioChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.connectTimeoutFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.net.SocketAddress access$300(io.netty.channel.nio.AbstractNioChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.nio.AbstractNioChannel.requestedRemoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

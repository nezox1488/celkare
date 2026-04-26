package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/AbstractChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractChannel extends io.netty.util.DefaultAttributeMap implements io.netty.channel.Channel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.nio.channels.ClosedChannelException FLUSH0_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException ENSURE_OPEN_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException CLOSE_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException WRITE_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.NotYetConnectedException FLUSH0_NOT_YET_CONNECTED_EXCEPTION;
    private final io.netty.channel.Channel parent;
    private final io.netty.channel.ChannelId field4;
    private final io.netty.channel.Channel$Unsafe unsafe;
    private final io.netty.channel.DefaultChannelPipeline pipeline;
    private final io.netty.channel.VoidChannelPromise unsafeVoidPromise;
    private final io.netty.channel.AbstractChannel$CloseFuture closeFuture;
    private volatile java.net.SocketAddress localAddress;
    private volatile java.net.SocketAddress remoteAddress;
    private volatile io.netty.channel.EventLoop eventLoop;
    private volatile boolean registered;
    private boolean closeInitiated;
    private boolean strValActive;
    private java.lang.String strVal;

    // ========== МЕТОДЫ ==========

    protected AbstractChannel(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.util.DefaultAttributeMap.<init>, io.netty.channel.VoidChannelPromise.<init>, io.netty.channel.AbstractChannel$CloseFuture.<init>, io.netty.channel.AbstractChannel.newId, io.netty.channel.AbstractChannel.newUnsafe
        // Доступ к полям: io.netty.channel.AbstractChannel.unsafeVoidPromise, io.netty.channel.AbstractChannel.closeFuture, io.netty.channel.AbstractChannel.parent, io.netty.channel.AbstractChannel.id, io.netty.channel.AbstractChannel.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractChannel(io.netty.channel.Channel arg0, io.netty.channel.ChannelId arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.util.DefaultAttributeMap.<init>, io.netty.channel.VoidChannelPromise.<init>, io.netty.channel.AbstractChannel$CloseFuture.<init>, io.netty.channel.AbstractChannel.newUnsafe, io.netty.channel.AbstractChannel.newChannelPipeline
        // Доступ к полям: io.netty.channel.AbstractChannel.unsafeVoidPromise, io.netty.channel.AbstractChannel.closeFuture, io.netty.channel.AbstractChannel.parent, io.netty.channel.AbstractChannel.id, io.netty.channel.AbstractChannel.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.channel.ChannelId method10() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.ChannelId newId() {
        // Байткод инструкций: 2
        // Вызовы методов: io.netty.channel.DefaultChannelId.newInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.DefaultChannelPipeline newChannelPipeline() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isWritable() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.Channel$Unsafe.outboundBuffer, io.netty.channel.ChannelOutboundBuffer.isWritable
        // Доступ к полям: io.netty.channel.AbstractChannel.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long bytesBeforeUnwritable() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.Channel$Unsafe.outboundBuffer, io.netty.channel.ChannelOutboundBuffer.bytesBeforeUnwritable
        // Доступ к полям: io.netty.channel.AbstractChannel.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long bytesBeforeWritable() {
        // Байткод инструкций: 13
        // Числовые константы: 9223372036854775807
        // Вызовы методов: io.netty.channel.Channel$Unsafe.outboundBuffer, io.netty.channel.ChannelOutboundBuffer.bytesBeforeWritable
        // Доступ к полям: io.netty.channel.AbstractChannel.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public io.netty.channel.Channel parent() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelPipeline pipeline() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.buffer.ByteBufAllocator alloc() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel.config, io.netty.channel.ChannelConfig.getAllocator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.EventLoop eventLoop() {
        // Байткод инструкций: 13
        // Строковые константы: "channel not registered to an e..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.channel.AbstractChannel.eventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.AbstractChannel.unsafe, io.netty.channel.Channel$Unsafe.localAddress
        // Доступ к полям: io.netty.channel.AbstractChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void invalidateLocalAddress() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.AbstractChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.AbstractChannel.unsafe, io.netty.channel.Channel$Unsafe.remoteAddress
        // Доступ к полям: io.netty.channel.AbstractChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void invalidateRemoteAddress() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.AbstractChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRegistered() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture bind(java.net.SocketAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.bind
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.connect
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.connect
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture disconnect() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.disconnect
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.close
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture deregister() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.deregister
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel flush() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.flush
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture bind(java.net.SocketAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.bind
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.connect
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.connect
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture disconnect(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.disconnect
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.close
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture deregister(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.deregister
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel read() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.read
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture write(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.write
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture write(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.write
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeAndFlush(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.writeAndFlush
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeAndFlush(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.writeAndFlush
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelPromise newPromise() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.newPromise
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelProgressivePromise newProgressivePromise() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.newProgressivePromise
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture newSucceededFuture() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.newSucceededFuture
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture newFailedFuture(java.lang.Throwable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.newFailedFuture
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture closeFuture() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel.closeFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel$Unsafe unsafe() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel.unsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe();

    public final int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: io.netty.channel.AbstractChannel.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int compareTo(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.AbstractChannel.id, io.netty.channel.Channel.id, io.netty.channel.ChannelId.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 106
        // Строковые константы: "[id: 0x", ", L:", " - " и еще 5
        // Вызовы методов: io.netty.channel.AbstractChannel.isActive, io.netty.channel.AbstractChannel.remoteAddress, io.netty.channel.AbstractChannel.localAddress, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.channel.AbstractChannel.strValActive, io.netty.channel.AbstractChannel.strVal, io.netty.channel.AbstractChannel.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelPromise voidPromise() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.DefaultChannelPipeline.voidPromise
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract boolean isCompatible(io.netty.channel.EventLoop arg0);

    protected abstract java.net.SocketAddress localAddress0();

    protected abstract java.net.SocketAddress remoteAddress0();

    protected void doRegister() throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void doBind(java.net.SocketAddress arg0) throws java.lang.Exception;

    protected abstract void doDisconnect() throws java.lang.Exception;

    protected abstract void doClose() throws java.lang.Exception;

    protected void doShutdownOutput() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.AbstractChannel.doClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDeregister() throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void doBeginRead() throws java.lang.Exception;

    protected abstract void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception;

    protected java.lang.Object filterOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelOutboundInvoker flush() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.AbstractChannel.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelOutboundInvoker read() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.AbstractChannel.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.AbstractChannel.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static boolean access$000(io.netty.channel.AbstractChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.channel.EventLoop access$100(io.netty.channel.AbstractChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel.eventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.EventLoop access$102(io.netty.channel.AbstractChannel arg0, io.netty.channel.EventLoop arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.AbstractChannel.eventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.InternalLogger access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.AbstractChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.AbstractChannel$CloseFuture access$400(io.netty.channel.AbstractChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel.closeFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$002(io.netty.channel.AbstractChannel arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.AbstractChannel.registered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.channel.DefaultChannelPipeline access$500(io.netty.channel.AbstractChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel.pipeline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.channels.ClosedChannelException access$600() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.AbstractChannel.CLOSE_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$800(io.netty.channel.AbstractChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel.closeInitiated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean access$802(io.netty.channel.AbstractChannel arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.AbstractChannel.closeInitiated
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static java.nio.channels.ClosedChannelException access$1200() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.AbstractChannel.WRITE_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.channels.NotYetConnectedException access$1300() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.AbstractChannel.FLUSH0_NOT_YET_CONNECTED_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.channels.ClosedChannelException access$1400() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.AbstractChannel.FLUSH0_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.VoidChannelPromise access$1500(io.netty.channel.AbstractChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel.unsafeVoidPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.channels.ClosedChannelException access$1600() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.AbstractChannel.ENSURE_OPEN_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

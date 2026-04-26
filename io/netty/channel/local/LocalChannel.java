package io.netty.channel.local;

// Декомпилировано с демаппингом из: io/netty/channel/local/LocalChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LocalChannel extends io.netty.channel.AbstractChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater FINISH_READ_FUTURE_UPDATER;
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final int MAX_READER_STACK_DEPTH = 8;
    private static final java.nio.channels.ClosedChannelException DO_WRITE_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException DO_CLOSE_CLOSED_CHANNEL_EXCEPTION;
    private final io.netty.channel.ChannelConfig config;
    final java.util.Queue inboundBuffer;
    private final java.lang.Runnable readTask;
    private final java.lang.Runnable shutdownHook;
    private volatile io.netty.channel.local.LocalChannel$State state;
    private volatile io.netty.channel.local.LocalChannel peer;
    private volatile io.netty.channel.local.LocalAddress localAddress;
    private volatile io.netty.channel.local.LocalAddress remoteAddress;
    private volatile io.netty.channel.ChannelPromise connectPromise;
    private volatile boolean readInProgress;
    private volatile boolean writeInProgress;
    private volatile io.netty.util.concurrent.Future finishReadFuture;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public LocalChannel() {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.AbstractChannel.<init>, io.netty.channel.DefaultChannelConfig.<init>, io.netty.util.internal.PlatformDependent.newSpscQueue, io.netty.channel.local.LocalChannel$1.<init>, io.netty.channel.local.LocalChannel$2.<init>
        // Доступ к полям: io.netty.channel.local.LocalChannel.config, io.netty.channel.local.LocalChannel.inboundBuffer, io.netty.channel.local.LocalChannel.readTask, io.netty.channel.local.LocalChannel.shutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected LocalChannel(io.netty.channel.local.LocalServerChannel arg0, io.netty.channel.local.LocalChannel arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.channel.AbstractChannel.<init>, io.netty.channel.DefaultChannelConfig.<init>, io.netty.util.internal.PlatformDependent.newSpscQueue, io.netty.channel.local.LocalChannel$1.<init>, io.netty.channel.local.LocalChannel$2.<init>
        // Доступ к полям: io.netty.channel.local.LocalChannel.config, io.netty.channel.local.LocalChannel.inboundBuffer, io.netty.channel.local.LocalChannel.readTask, io.netty.channel.local.LocalChannel.shutdownHook, io.netty.channel.local.LocalChannel.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.local.LocalChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.local.LocalChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.local.LocalServerChannel parent() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.local.LocalAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.local.LocalAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpen() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.channel.local.LocalChannel.state, io.netty.channel.local.LocalChannel$State.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.channel.local.LocalChannel.state, io.netty.channel.local.LocalChannel$State.CONNECTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.local.LocalChannel$LocalUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isCompatible(io.netty.channel.EventLoop arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.local.LocalChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.local.LocalChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doRegister() throws java.lang.Exception {
        // Байткод инструкций: 43
        // Вызовы методов: io.netty.channel.local.LocalChannel.parent, io.netty.channel.local.LocalServerChannel.localAddress, io.netty.channel.local.LocalChannel.eventLoop, io.netty.channel.local.LocalChannel$3.<init>, io.netty.channel.EventLoop.execute
        // Доступ к полям: io.netty.channel.local.LocalChannel.peer, io.netty.channel.local.LocalChannel$State.CONNECTED, io.netty.channel.local.LocalChannel.state, io.netty.channel.local.LocalChannel.remoteAddress, io.netty.channel.local.LocalChannel.shutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.local.LocalChannelRegistry.register
        // Доступ к полям: io.netty.channel.local.LocalChannel.localAddress, io.netty.channel.local.LocalChannel$State.BOUND, io.netty.channel.local.LocalChannel.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.local.LocalChannel.doClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 127
        // Строковые константы: "Releasing Inbound Queues for c..."
        // Вызовы методов: io.netty.channel.local.LocalChannel.parent, io.netty.channel.local.LocalChannelRegistry.unregister, io.netty.channel.local.LocalChannel.finishPeerRead, io.netty.channel.ChannelPromise.tryFailure, io.netty.channel.local.LocalChannel.eventLoop и другие...
        // Доступ к полям: io.netty.channel.local.LocalChannel.peer, io.netty.channel.local.LocalChannel.state, io.netty.channel.local.LocalChannel$State.CLOSED, io.netty.channel.local.LocalChannel.localAddress, io.netty.channel.local.LocalChannel.writeInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryClose(boolean arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.local.LocalChannel.unsafe, io.netty.channel.Channel$Unsafe.voidPromise, io.netty.channel.Channel$Unsafe.close, io.netty.channel.local.LocalChannel.releaseInboundBuffers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDeregister() throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.local.LocalChannel.eventLoop, io.netty.util.concurrent.SingleThreadEventExecutor.removeShutdownHook
        // Доступ к полям: io.netty.channel.local.LocalChannel.shutdownHook
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readInbound() {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.channel.local.LocalChannel.unsafe, io.netty.channel.Channel$Unsafe.recvBufAllocHandle, io.netty.channel.local.LocalChannel.config, io.netty.channel.RecvByteBufAllocator$Handle.reset, io.netty.channel.local.LocalChannel.pipeline
        // Доступ к полям: io.netty.channel.local.LocalChannel.inboundBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doBeginRead() throws java.lang.Exception {
        // Байткод инструкций: 91
        // Строковые константы: "Closing Local channels {}-{} b..."
        // Вызовы методов: java.util.Queue.isEmpty, io.netty.util.internal.InternalThreadLocalMap.get, io.netty.util.internal.InternalThreadLocalMap.localChannelReaderStackDepth, java.lang.Integer.valueOf, java.lang.Integer.intValue и другие...
        // Доступ к полям: io.netty.channel.local.LocalChannel.readInProgress, io.netty.channel.local.LocalChannel.inboundBuffer, io.netty.channel.local.LocalChannel.readTask, io.netty.channel.local.LocalChannel.logger, io.netty.channel.local.LocalChannel.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 76
        // Вызовы методов: io.netty.channel.local.LocalChannel$State.ordinal, java.nio.channels.NotYetConnectedException.<init>, io.netty.channel.ChannelOutboundBuffer.current, io.netty.util.ReferenceCountUtil.retain, java.util.Queue.add и другие...
        // Доступ к полям: io.netty.channel.local.LocalChannel$6.$SwitchMap$io$netty$channel$local$LocalChannel$State, io.netty.channel.local.LocalChannel.state, io.netty.channel.local.LocalChannel.DO_WRITE_CLOSED_CHANNEL_EXCEPTION, io.netty.channel.local.LocalChannel.peer, io.netty.channel.local.LocalChannel.writeInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finishPeerRead(io.netty.channel.local.LocalChannel arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.local.LocalChannel.eventLoop, io.netty.channel.local.LocalChannel.finishPeerRead0, io.netty.channel.local.LocalChannel.runFinishPeerReadTask
        // Доступ к полям: io.netty.channel.local.LocalChannel.writeInProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void runFinishPeerReadTask(io.netty.channel.local.LocalChannel arg0) {
        // Байткод инструкций: 53
        // Строковые константы: "Closing Local channels {}-{} b..."
        // Вызовы методов: io.netty.channel.local.LocalChannel$5.<init>, io.netty.channel.local.LocalChannel.eventLoop, io.netty.channel.EventLoop.submit, io.netty.channel.EventLoop.execute, io.netty.util.internal.logging.InternalLogger.warn и другие...
        // Доступ к полям: io.netty.channel.local.LocalChannel.writeInProgress, io.netty.channel.local.LocalChannel.finishReadFuture, io.netty.channel.local.LocalChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void releaseInboundBuffers() {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.channel.local.LocalChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, java.util.Queue.poll, io.netty.util.ReferenceCountUtil.release
        // Доступ к полям: io.netty.channel.local.LocalChannel.$assertionsDisabled, io.netty.channel.local.LocalChannel.readInProgress, io.netty.channel.local.LocalChannel.inboundBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finishPeerRead0(io.netty.channel.local.LocalChannel arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.util.concurrent.Future.isDone, io.netty.channel.local.LocalChannel.runFinishPeerReadTask, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet, java.util.Queue.isEmpty, io.netty.channel.local.LocalChannel.readInbound
        // Доступ к полям: io.netty.channel.local.LocalChannel.finishReadFuture, io.netty.channel.local.LocalChannel.FINISH_READ_FUTURE_UPDATER, io.netty.channel.local.LocalChannel.readInProgress, io.netty.channel.local.LocalChannel.inboundBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.local.LocalChannel.remoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.SocketAddress localAddress() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.local.LocalChannel.localAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.Channel parent() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.local.LocalChannel.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.channel.local.LocalChannel arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.local.LocalChannel.readInbound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.channel.ChannelPromise access$200(io.netty.channel.local.LocalChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.local.LocalChannel.connectPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$300(io.netty.channel.local.LocalChannel arg0, boolean arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.local.LocalChannel.tryClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$400(io.netty.channel.local.LocalChannel arg0, io.netty.channel.local.LocalChannel arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.local.LocalChannel.finishPeerRead0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.channel.local.LocalChannel$State access$500(io.netty.channel.local.LocalChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.local.LocalChannel.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelPromise access$202(io.netty.channel.local.LocalChannel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.local.LocalChannel.connectPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.local.LocalChannel access$602(io.netty.channel.local.LocalChannel arg0, io.netty.channel.local.LocalChannel arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.local.LocalChannel.peer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

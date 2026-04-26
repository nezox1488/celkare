package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/AbstractChannel$AbstractUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractChannel$AbstractUnsafe implements io.netty.channel.Channel$Unsafe {

    // ========== ПОЛЯ ==========
    private volatile io.netty.channel.ChannelOutboundBuffer outboundBuffer;
    private io.netty.channel.RecvByteBufAllocator$Handle recvHandle;
    private boolean inFlush0;
    private boolean neverRegistered;
    static final boolean $assertionsDisabled;
    final io.netty.channel.AbstractChannel this$0;

    // ========== МЕТОДЫ ==========

    protected AbstractChannel$AbstractUnsafe(io.netty.channel.AbstractChannel arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, io.netty.channel.ChannelOutboundBuffer.<init>
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0, io.netty.channel.AbstractChannel$AbstractUnsafe.outboundBuffer, io.netty.channel.AbstractChannel$AbstractUnsafe.neverRegistered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void assertEventLoop() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.AbstractChannel.access$000, io.netty.channel.AbstractChannel.access$100, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.$assertionsDisabled, io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.RecvByteBufAllocator$Handle recvBufAllocHandle() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.AbstractChannel.config, io.netty.channel.ChannelConfig.getRecvByteBufAllocator, io.netty.channel.RecvByteBufAllocator.newHandle
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.recvHandle, io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelOutboundBuffer outboundBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.outboundBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.net.SocketAddress localAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel.localAddress0
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.net.SocketAddress remoteAddress() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel.remoteAddress0
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void register(io.netty.channel.EventLoop arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 87
        // Строковые константы: "eventLoop", "registered to an event loop al...", "incompatible event loop type: " и еще 1
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.AbstractChannel.isRegistered, java.lang.IllegalStateException.<init>, io.netty.channel.ChannelPromise.setFailure, io.netty.channel.AbstractChannel.isCompatible и другие...
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void register0(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.channel.AbstractChannel$AbstractUnsafe.ensureOpen, io.netty.channel.AbstractChannel.doRegister, io.netty.channel.AbstractChannel.access$002, io.netty.channel.AbstractChannel.access$500 и другие...
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.neverRegistered, io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void bind(java.net.SocketAddress arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 83
        // Строковые константы: "A non-root user can't receive ...", ") anyway as requested."
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.assertEventLoop, io.netty.channel.ChannelPromise.setUncancellable, io.netty.channel.AbstractChannel$AbstractUnsafe.ensureOpen, io.netty.channel.AbstractChannel.config, io.netty.channel.ChannelConfig.getOption и другие...
        // Доступ к полям: java.lang.Boolean.TRUE, io.netty.channel.AbstractChannel$AbstractUnsafe.this$0, io.netty.channel.ChannelOption.SO_BROADCAST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void disconnect(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.assertEventLoop, io.netty.channel.ChannelPromise.setUncancellable, io.netty.channel.AbstractChannel.isActive, io.netty.channel.AbstractChannel.doDisconnect, io.netty.channel.AbstractChannel$AbstractUnsafe.safeSetFailure
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void close(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.assertEventLoop, io.netty.channel.AbstractChannel.access$600, io.netty.channel.AbstractChannel$AbstractUnsafe.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void shutdownOutput(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.assertEventLoop, io.netty.channel.AbstractChannel$AbstractUnsafe.shutdownOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shutdownOutput(io.netty.channel.ChannelPromise arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 94
        // Строковые константы: "Channel output shutdown", "Channel output shutdown"
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.channel.AbstractChannel.access$600, io.netty.channel.ChannelPromise.setFailure, io.netty.channel.socket.ChannelOutputShutdownException.<init>, io.netty.channel.AbstractChannel$AbstractUnsafe.prepareToClose и другие...
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.outboundBuffer, io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void closeOutboundBufferForShutdown(io.netty.channel.ChannelPipeline arg0, io.netty.channel.ChannelOutboundBuffer arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.failFlushed, io.netty.channel.ChannelOutboundBuffer.close, io.netty.channel.ChannelPipeline.fireUserEventTriggered
        // Доступ к полям: io.netty.channel.socket.ChannelOutputShutdownEvent.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void close(io.netty.channel.ChannelPromise arg0, java.lang.Throwable arg1, java.nio.channels.ClosedChannelException arg2, boolean arg3) {
        // Байткод инструкций: 116
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.channel.AbstractChannel.access$800, io.netty.channel.AbstractChannel.access$400, io.netty.channel.AbstractChannel$CloseFuture.isDone, io.netty.channel.AbstractChannel$AbstractUnsafe.safeSetSuccess и другие...
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0, io.netty.channel.AbstractChannel$AbstractUnsafe.outboundBuffer, io.netty.channel.AbstractChannel$AbstractUnsafe.inFlush0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doClose0(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.AbstractChannel.doClose, io.netty.channel.AbstractChannel.access$400, io.netty.channel.AbstractChannel$CloseFuture.setClosed, io.netty.channel.AbstractChannel$AbstractUnsafe.safeSetSuccess, io.netty.channel.AbstractChannel$AbstractUnsafe.safeSetFailure
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fireChannelInactiveAndDeregister(boolean arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.voidPromise, io.netty.channel.AbstractChannel.isActive, io.netty.channel.AbstractChannel$AbstractUnsafe.deregister
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void closeForcibly() {
        // Байткод инструкций: 16
        // Строковые константы: "Failed to close a channel."
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.assertEventLoop, io.netty.channel.AbstractChannel.doClose, io.netty.channel.AbstractChannel.access$300, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void deregister(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.assertEventLoop, io.netty.channel.AbstractChannel$AbstractUnsafe.deregister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void deregister(io.netty.channel.ChannelPromise arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.channel.AbstractChannel.access$000, io.netty.channel.AbstractChannel$AbstractUnsafe.safeSetSuccess, io.netty.channel.AbstractChannel$AbstractUnsafe$8.<init>, io.netty.channel.AbstractChannel$AbstractUnsafe.invokeLater
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void beginRead() {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.assertEventLoop, io.netty.channel.AbstractChannel.isActive, io.netty.channel.AbstractChannel.doBeginRead, io.netty.channel.AbstractChannel$AbstractUnsafe$9.<init>, io.netty.channel.AbstractChannel$AbstractUnsafe.invokeLater
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void write(java.lang.Object arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.assertEventLoop, io.netty.channel.AbstractChannel.access$1200, io.netty.channel.AbstractChannel$AbstractUnsafe.safeSetFailure, io.netty.util.ReferenceCountUtil.release, io.netty.channel.AbstractChannel.filterOutboundMessage и другие...
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.outboundBuffer, io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void flush() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.assertEventLoop, io.netty.channel.ChannelOutboundBuffer.addFlush, io.netty.channel.AbstractChannel$AbstractUnsafe.flush0
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.outboundBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void flush0() {
        // Байткод инструкций: 112
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.isEmpty, io.netty.channel.AbstractChannel.isActive, io.netty.channel.AbstractChannel.isOpen, io.netty.channel.AbstractChannel.access$1300, io.netty.channel.ChannelOutboundBuffer.failFlushed и другие...
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.inFlush0, io.netty.channel.AbstractChannel$AbstractUnsafe.outboundBuffer, io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.channel.ChannelPromise voidPromise() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.assertEventLoop, io.netty.channel.AbstractChannel.access$1500
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final boolean ensureOpen(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.AbstractChannel.isOpen, io.netty.channel.AbstractChannel.access$1600, io.netty.channel.AbstractChannel$AbstractUnsafe.safeSetFailure
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected final void safeSetSuccess(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "Failed to mark a promise as su..."
        // Вызовы методов: io.netty.channel.ChannelPromise.trySuccess, io.netty.channel.AbstractChannel.access$300, io.netty.util.internal.logging.InternalLogger.warn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void safeSetFailure(io.netty.channel.ChannelPromise arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Failed to mark a promise as fa..."
        // Вызовы методов: io.netty.channel.ChannelPromise.tryFailure, io.netty.channel.AbstractChannel.access$300, io.netty.util.internal.logging.InternalLogger.warn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void closeIfClosed() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.AbstractChannel.isOpen, io.netty.channel.AbstractChannel$AbstractUnsafe.voidPromise, io.netty.channel.AbstractChannel$AbstractUnsafe.close
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void invokeLater(java.lang.Runnable arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Can't invoke task later as Eve..."
        // Вызовы методов: io.netty.channel.AbstractChannel.eventLoop, io.netty.channel.EventLoop.execute, io.netty.channel.AbstractChannel.access$300, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.AbstractChannel$AbstractUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final java.lang.Throwable annotateConnectException(java.lang.Throwable arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.AbstractChannel$AnnotatedConnectException.<init>, io.netty.channel.AbstractChannel$AnnotatedNoRouteToHostException.<init>, io.netty.channel.AbstractChannel$AnnotatedSocketException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.concurrent.Executor prepareToClose() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$200(io.netty.channel.AbstractChannel$AbstractUnsafe arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.register0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$700(io.netty.channel.AbstractChannel$AbstractUnsafe arg0, io.netty.channel.ChannelPipeline arg1, io.netty.channel.ChannelOutboundBuffer arg2, java.lang.Throwable arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.closeOutboundBufferForShutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$900(io.netty.channel.AbstractChannel$AbstractUnsafe arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.doClose0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1000(io.netty.channel.AbstractChannel$AbstractUnsafe arg0, boolean arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.fireChannelInactiveAndDeregister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1100(io.netty.channel.AbstractChannel$AbstractUnsafe arg0, java.lang.Runnable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.invokeLater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

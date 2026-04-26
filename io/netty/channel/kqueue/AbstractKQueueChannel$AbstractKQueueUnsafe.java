package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/AbstractKQueueChannel$AbstractKQueueUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class AbstractKQueueChannel$AbstractKQueueUnsafe extends io.netty.channel.AbstractChannel$AbstractUnsafe {

    // ========== ПОЛЯ ==========
    boolean readPending;
    boolean maybeMoreDataToRead;
    private io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle allocHandle;
    private final java.lang.Runnable readReadyRunnable;
    static final boolean $assertionsDisabled;
    final io.netty.channel.kqueue.AbstractKQueueChannel this$0;

    // ========== МЕТОДЫ ==========

    AbstractKQueueChannel$AbstractKQueueUnsafe(io.netty.channel.kqueue.AbstractKQueueChannel arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.<init>, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe$1.<init>
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.readReadyRunnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void readReady(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.recvBufAllocHandle, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.numberBytesPending, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.readReady
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void readReady(io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle arg0);

    final void readReadyBefore() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.maybeMoreDataToRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void readReadyFinally(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.maybeMoreDataToRead, io.netty.channel.ChannelConfig.isAutoRead, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.clearReadFilter0, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.executeReadReadyRunnable
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.allocHandle, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.maybeMoreDataToRead, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean failConnectPromise(java.lang.Throwable arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "failed to connect"
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.access$000, io.netty.channel.kqueue.AbstractKQueueChannel.access$002, java.net.ConnectException.<init>, java.net.ConnectException.initCause, io.netty.channel.ChannelPromise.tryFailure
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    final void writeReady() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.access$000, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.finishConnect, io.netty.channel.kqueue.BsdSocket.isOutputShutdown, io.netty.channel.AbstractChannel$AbstractUnsafe.flush0
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0, io.netty.channel.kqueue.AbstractKQueueChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void shutdownInput(boolean arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.access$000, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.finishConnect, io.netty.channel.kqueue.BsdSocket.isInputShutdown, io.netty.channel.kqueue.AbstractKQueueChannel.config, io.netty.channel.kqueue.AbstractKQueueChannel.access$100 и другие...
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0, io.netty.channel.kqueue.AbstractKQueueChannel.socket, io.netty.channel.socket.ChannelInputShutdownEvent.INSTANCE, io.netty.channel.kqueue.AbstractKQueueChannel.inputClosedSeenErrorOnRead, io.netty.channel.socket.ChannelInputShutdownReadComplete.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void readEOF() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.recvBufAllocHandle, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.readEOF, io.netty.channel.kqueue.AbstractKQueueChannel.isActive, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.readReady, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.shutdownInput
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle recvBufAllocHandle() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.recvBufAllocHandle, io.netty.channel.kqueue.KQueueRecvByteAllocatorHandle.<init>
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.allocHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void flush0() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.access$200, io.netty.channel.AbstractChannel$AbstractUnsafe.flush0
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void executeReadReadyRunnable(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.isActive, io.netty.channel.kqueue.AbstractKQueueChannel.shouldBreakReadReady, io.netty.channel.kqueue.AbstractKQueueChannel.eventLoop, io.netty.channel.EventLoop.execute
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0, io.netty.channel.kqueue.AbstractKQueueChannel.readReadyRunnablePending, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.readReadyRunnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void clearReadFilter0() {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.kqueue.AbstractKQueueChannel.readFilter, io.netty.channel.kqueue.AbstractKQueueChannel.pipeline
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.$assertionsDisabled, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fireEventAndClose(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.pipeline, io.netty.channel.ChannelPipeline.fireUserEventTriggered, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.voidPromise, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.close
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 91
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.ensureOpen, io.netty.channel.kqueue.AbstractKQueueChannel.access$000, java.nio.channels.ConnectionPendingException.<init>, io.netty.channel.kqueue.AbstractKQueueChannel.isActive и другие...
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fulfillConnectPromise(io.netty.channel.ChannelPromise arg0, boolean arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.isActive, io.netty.channel.ChannelPromise.trySuccess, io.netty.channel.kqueue.AbstractKQueueChannel.pipeline, io.netty.channel.ChannelPipeline.fireChannelActive, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.voidPromise
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0, io.netty.channel.kqueue.AbstractKQueueChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fulfillConnectPromise(io.netty.channel.ChannelPromise arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.ChannelPromise.tryFailure, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.closeIfClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finishConnect() {
        // Байткод инструкций: 130
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.kqueue.AbstractKQueueChannel.isActive, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.doFinishConnect и другие...
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.$assertionsDisabled, io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doFinishConnect() throws java.lang.Exception {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.finishConnect, io.netty.channel.kqueue.AbstractKQueueChannel.writeFilter, io.netty.channel.kqueue.AbstractKQueueChannel.access$300, io.netty.channel.kqueue.BsdSocket.remoteAddress, io.netty.channel.unix.UnixChannelUtil.computeRemoteAddr
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.this$0, io.netty.channel.kqueue.AbstractKQueueChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.RecvByteBufAllocator$Handle recvBufAllocHandle() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe.recvBufAllocHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

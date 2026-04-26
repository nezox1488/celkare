package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/AbstractEpollChannel$AbstractEpollUnsafe.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractEpollChannel$AbstractEpollUnsafe extends io.netty.channel.AbstractChannel$AbstractUnsafe {

    // ========== ПОЛЯ ==========
    boolean readPending;
    boolean maybeMoreDataToRead;
    private io.netty.channel.epoll.EpollRecvByteAllocatorHandle allocHandle;
    private final java.lang.Runnable epollInReadyRunnable;
    static final boolean $assertionsDisabled;
    final io.netty.channel.epoll.AbstractEpollChannel this$0;

    // ========== МЕТОДЫ ==========

    protected AbstractEpollChannel$AbstractEpollUnsafe(io.netty.channel.epoll.AbstractEpollChannel arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.<init>, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe$1.<init>
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.epollInReadyRunnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract void epollInReady();

    final void epollInBefore() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.maybeMoreDataToRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void epollInFinally(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.isEdgeTriggered, io.netty.channel.epoll.EpollRecvByteAllocatorHandle.maybeMoreDataToRead, io.netty.channel.ChannelConfig.isAutoRead, io.netty.channel.epoll.AbstractEpollChannel.clearEpollIn, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.executeEpollInReadyRunnable
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.allocHandle, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.maybeMoreDataToRead, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.readPending, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void executeEpollInReadyRunnable(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isActive, io.netty.channel.epoll.AbstractEpollChannel.shouldBreakEpollInReady, io.netty.channel.epoll.AbstractEpollChannel.eventLoop, io.netty.channel.EventLoop.execute
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0, io.netty.channel.epoll.AbstractEpollChannel.epollInReadyRunnablePending, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.epollInReadyRunnable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void epollRdHupReady() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.recvBufAllocHandle, io.netty.channel.epoll.EpollRecvByteAllocatorHandle.receivedRdHup, io.netty.channel.epoll.AbstractEpollChannel.isActive, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.epollInReady, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.shutdownInput
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearEpollRdHup() {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.clearFlag, io.netty.channel.epoll.AbstractEpollChannel.pipeline, io.netty.channel.ChannelPipeline.fireExceptionCaught, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.voidPromise, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.close
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0, io.netty.channel.epoll.Native.EPOLLRDHUP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void shutdownInput(boolean arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.isInputShutdown, io.netty.channel.epoll.AbstractEpollChannel.config, io.netty.channel.epoll.AbstractEpollChannel.access$000, io.netty.channel.epoll.LinuxSocket.shutdown, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.fireEventAndClose и другие...
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0, io.netty.channel.epoll.AbstractEpollChannel.socket, io.netty.channel.socket.ChannelInputShutdownEvent.INSTANCE, io.netty.channel.epoll.AbstractEpollChannel.inputClosedSeenErrorOnRead, io.netty.channel.socket.ChannelInputShutdownReadComplete.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fireEventAndClose(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.pipeline, io.netty.channel.ChannelPipeline.fireUserEventTriggered, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.voidPromise, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.close
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.epoll.EpollRecvByteAllocatorHandle recvBufAllocHandle() {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.AbstractChannel$AbstractUnsafe.recvBufAllocHandle, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.newEpollHandle
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.allocHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    io.netty.channel.epoll.EpollRecvByteAllocatorHandle newEpollHandle(io.netty.channel.RecvByteBufAllocator$ExtendedHandle arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.EpollRecvByteAllocatorHandle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void flush0() {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isFlagSet, io.netty.channel.AbstractChannel$AbstractUnsafe.flush0
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0, io.netty.channel.epoll.Native.EPOLLOUT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void epollOutReady() {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.access$100, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.finishConnect, io.netty.channel.epoll.LinuxSocket.isOutputShutdown, io.netty.channel.AbstractChannel$AbstractUnsafe.flush0
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0, io.netty.channel.epoll.AbstractEpollChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void clearEpollIn0() {
        // Байткод инструкций: 41
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.epoll.AbstractEpollChannel.access$200, io.netty.channel.epoll.AbstractEpollChannel.clearFlag
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.$assertionsDisabled, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.readPending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(java.net.SocketAddress arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 91
        // Вызовы методов: io.netty.channel.ChannelPromise.setUncancellable, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.ensureOpen, io.netty.channel.epoll.AbstractEpollChannel.access$100, java.nio.channels.ConnectionPendingException.<init>, io.netty.channel.epoll.AbstractEpollChannel.isActive и другие...
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fulfillConnectPromise(io.netty.channel.ChannelPromise arg0, boolean arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isActive, io.netty.channel.ChannelPromise.trySuccess, io.netty.channel.epoll.AbstractEpollChannel.pipeline, io.netty.channel.ChannelPipeline.fireChannelActive, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.voidPromise
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0, io.netty.channel.epoll.AbstractEpollChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fulfillConnectPromise(io.netty.channel.ChannelPromise arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.ChannelPromise.tryFailure, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.closeIfClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finishConnect() {
        // Байткод инструкций: 130
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.epoll.AbstractEpollChannel.isActive, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.doFinishConnect и другие...
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.$assertionsDisabled, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean doFinishConnect() throws java.lang.Exception {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.finishConnect, io.netty.channel.epoll.AbstractEpollChannel.clearFlag, io.netty.channel.epoll.AbstractEpollChannel.access$300, io.netty.channel.epoll.LinuxSocket.remoteAddress, io.netty.channel.unix.UnixChannelUtil.computeRemoteAddr
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.this$0, io.netty.channel.epoll.AbstractEpollChannel.socket, io.netty.channel.epoll.Native.EPOLLOUT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.RecvByteBufAllocator$Handle recvBufAllocHandle() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.recvBufAllocHandle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

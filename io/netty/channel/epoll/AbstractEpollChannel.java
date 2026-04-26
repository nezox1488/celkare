package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/AbstractEpollChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class AbstractEpollChannel extends io.netty.channel.AbstractChannel implements io.netty.channel.unix.UnixChannel {

    // ========== ПОЛЯ ==========
    private static final java.nio.channels.ClosedChannelException DO_CLOSE_CLOSED_CHANNEL_EXCEPTION;
    private static final io.netty.channel.ChannelMetadata METADATA;
    private final int readFlag;
    final io.netty.channel.epoll.LinuxSocket socket;
    private io.netty.channel.ChannelPromise connectPromise;
    private java.util.concurrent.ScheduledFuture connectTimeoutFuture;
    private java.net.SocketAddress requestedRemoteAddress;
    private volatile java.net.SocketAddress local;
    private volatile java.net.SocketAddress remote;
    protected int flags;
    boolean inputClosedSeenErrorOnRead;
    boolean epollInReadyRunnablePending;
    protected volatile boolean active;

    // ========== МЕТОДЫ ==========

    AbstractEpollChannel(io.netty.channel.epoll.LinuxSocket arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractEpollChannel(io.netty.channel.Channel arg0, io.netty.channel.epoll.LinuxSocket arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 36
        // Строковые константы: "fd"
        // Вызовы методов: io.netty.channel.AbstractChannel.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.channel.epoll.LinuxSocket.localAddress, io.netty.channel.epoll.LinuxSocket.remoteAddress
        // Доступ к полям: io.netty.channel.epoll.Native.EPOLLET, io.netty.channel.epoll.AbstractEpollChannel.flags, io.netty.channel.epoll.AbstractEpollChannel.socket, io.netty.channel.epoll.AbstractEpollChannel.readFlag, io.netty.channel.epoll.AbstractEpollChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractEpollChannel(io.netty.channel.Channel arg0, io.netty.channel.epoll.LinuxSocket arg1, int arg2, java.net.SocketAddress arg3) {
        // Байткод инструкций: 32
        // Строковые константы: "fd"
        // Вызовы методов: io.netty.channel.AbstractChannel.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.channel.epoll.LinuxSocket.localAddress
        // Доступ к полям: io.netty.channel.epoll.Native.EPOLLET, io.netty.channel.epoll.AbstractEpollChannel.flags, io.netty.channel.epoll.AbstractEpollChannel.socket, io.netty.channel.epoll.AbstractEpollChannel.readFlag, io.netty.channel.epoll.AbstractEpollChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean isSoErrorZero(io.netty.channel.unix.Socket arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.unix.Socket.getSoError, io.netty.channel.ChannelException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void setFlag(int arg0) throws java.io.IOException {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isFlagSet, io.netty.channel.epoll.AbstractEpollChannel.modifyEvents
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void clearFlag(int arg0) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isFlagSet, io.netty.channel.epoll.AbstractEpollChannel.modifyEvents
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isFlagSet(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final io.netty.channel.unix.FileDescriptor method25() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract io.netty.channel.epoll.EpollChannelConfig config();

    public boolean isActive() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 67
        // Вызовы методов: io.netty.channel.ChannelPromise.tryFailure, java.util.concurrent.ScheduledFuture.cancel, io.netty.channel.epoll.AbstractEpollChannel.isRegistered, io.netty.channel.epoll.AbstractEpollChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop и другие...
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.active, io.netty.channel.epoll.AbstractEpollChannel.inputClosedSeenErrorOnRead, io.netty.channel.epoll.AbstractEpollChannel.connectPromise, io.netty.channel.epoll.AbstractEpollChannel.DO_CLOSE_CLOSED_CHANNEL_EXCEPTION, io.netty.channel.epoll.AbstractEpollChannel.connectTimeoutFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doDisconnect() throws java.lang.Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.doClose
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isCompatible(io.netty.channel.EventLoop arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isOpen() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.isOpen
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void doDeregister() throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.eventLoop, io.netty.channel.epoll.EpollEventLoop.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void doBeginRead() throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.unsafe, io.netty.channel.epoll.AbstractEpollChannel.setFlag, io.netty.channel.epoll.AbstractEpollChannel.config, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.executeEpollInReadyRunnable
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.readPending, io.netty.channel.epoll.AbstractEpollChannel.readFlag, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.maybeMoreDataToRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean shouldBreakEpollInReady(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.isInputShutdown, io.netty.channel.epoll.AbstractEpollChannel.isAllowHalfClosure
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.socket, io.netty.channel.epoll.AbstractEpollChannel.inputClosedSeenErrorOnRead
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

    final void clearEpollIn() {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isRegistered, io.netty.channel.epoll.AbstractEpollChannel.eventLoop, io.netty.channel.epoll.AbstractEpollChannel.unsafe, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe.clearEpollIn0
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.flags, io.netty.channel.epoll.AbstractEpollChannel.readFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void modifyEvents() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isOpen, io.netty.channel.epoll.AbstractEpollChannel.isRegistered, io.netty.channel.epoll.AbstractEpollChannel.eventLoop, io.netty.channel.epoll.EpollEventLoop.modify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doRegister() throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.eventLoop, io.netty.channel.epoll.EpollEventLoop.add
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.epollInReadyRunnablePending
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe newUnsafe();

    protected final io.netty.buffer.ByteBuf newDirectBuffer(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.newDirectBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final io.netty.buffer.ByteBuf newDirectBuffer(java.lang.Object arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.util.ReferenceCountUtil.release, io.netty.channel.epoll.AbstractEpollChannel.alloc, io.netty.buffer.ByteBufAllocator.isDirectBufferPooled, io.netty.channel.epoll.AbstractEpollChannel.newDirectBuffer0
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.buffer.ByteBuf newDirectBuffer0(java.lang.Object arg0, io.netty.buffer.ByteBuf arg1, io.netty.buffer.ByteBufAllocator arg2, int arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.buffer.ByteBufAllocator.directBuffer, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.writeBytes, io.netty.util.ReferenceCountUtil.safeRelease
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected static void checkResolvable(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.net.InetSocketAddress.isUnresolved, java.nio.channels.UnresolvedAddressException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final int doReadBytes(io.netty.buffer.ByteBuf arg0) throws java.lang.Exception {
        // Байткод инструкций: 50
        // Вызовы методов: io.netty.buffer.ByteBuf.writerIndex, io.netty.channel.epoll.AbstractEpollChannel.unsafe, io.netty.channel.Channel$Unsafe.recvBufAllocHandle, io.netty.buffer.ByteBuf.writableBytes, io.netty.channel.RecvByteBufAllocator$Handle.attemptedBytesRead
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected final int doWriteBytes(io.netty.channel.ChannelOutboundBuffer arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 67
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.buffer.ByteBuf.hasMemoryAddress, io.netty.buffer.ByteBuf.memoryAddress, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.writerIndex, io.netty.channel.epoll.LinuxSocket.writeAddress и другие...
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void doBind(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.checkResolvable, io.netty.channel.epoll.LinuxSocket.bind, io.netty.channel.epoll.LinuxSocket.localAddress
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.socket, io.netty.channel.epoll.AbstractEpollChannel.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean doConnect(java.net.SocketAddress arg0, java.net.SocketAddress arg1) throws java.lang.Exception {
        // Байткод инструкций: 64
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.checkResolvable, java.nio.channels.AlreadyConnectedException.<init>, io.netty.channel.epoll.LinuxSocket.bind, io.netty.channel.epoll.AbstractEpollChannel.doConnect0, io.netty.channel.epoll.LinuxSocket.remoteAddress и другие...
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.remote, io.netty.channel.epoll.AbstractEpollChannel.socket, io.netty.channel.epoll.AbstractEpollChannel.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean doConnect0(java.net.SocketAddress arg0) throws java.lang.Exception {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.connect, io.netty.channel.epoll.AbstractEpollChannel.setFlag, io.netty.channel.epoll.AbstractEpollChannel.doClose
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.socket, io.netty.channel.epoll.Native.EPOLLOUT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.net.SocketAddress localAddress0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.local
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.SocketAddress remoteAddress0() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.remote
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$000(io.netty.channel.ChannelConfig arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isAllowHalfClosure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.channel.ChannelPromise access$100(io.netty.channel.epoll.AbstractEpollChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.connectPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200(io.netty.channel.epoll.AbstractEpollChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.readFlag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.channel.ChannelPromise access$102(io.netty.channel.epoll.AbstractEpollChannel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.connectPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.net.SocketAddress access$302(io.netty.channel.epoll.AbstractEpollChannel arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.requestedRemoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.ScheduledFuture access$402(io.netty.channel.epoll.AbstractEpollChannel arg0, java.util.concurrent.ScheduledFuture arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.connectTimeoutFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.concurrent.ScheduledFuture access$400(io.netty.channel.epoll.AbstractEpollChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.connectTimeoutFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.net.SocketAddress access$300(io.netty.channel.epoll.AbstractEpollChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.requestedRemoteAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.net.SocketAddress access$502(io.netty.channel.epoll.AbstractEpollChannel arg0, java.net.SocketAddress arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollChannel.remote
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

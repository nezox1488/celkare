package io.netty.channel.epoll;

// Декомпилировано с демаппингом из: io/netty/channel/epoll/AbstractEpollStreamChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractEpollStreamChannel extends io.netty.channel.epoll.AbstractEpollChannel implements io.netty.channel.socket.DuplexChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final java.lang.String EXPECTED_TYPES;
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.nio.channels.ClosedChannelException CLEAR_SPLICE_QUEUE_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException SPLICE_TO_CLOSED_CHANNEL_EXCEPTION;
    private static final java.nio.channels.ClosedChannelException FAIL_SPLICE_IF_CLOSED_CLOSED_CHANNEL_EXCEPTION;
    private final java.lang.Runnable flushTask;
    private java.util.Queue spliceQueue;
    private io.netty.channel.unix.FileDescriptor pipeIn;
    private io.netty.channel.unix.FileDescriptor pipeOut;
    private java.nio.channels.WritableByteChannel byteChannel;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    protected AbstractEpollStreamChannel(io.netty.channel.Channel arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.<init>, io.netty.channel.epoll.AbstractEpollStreamChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractEpollStreamChannel(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.<init>, io.netty.channel.epoll.AbstractEpollStreamChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractEpollStreamChannel(io.netty.channel.epoll.LinuxSocket arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.isSoErrorZero, io.netty.channel.epoll.AbstractEpollStreamChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractEpollStreamChannel(io.netty.channel.Channel arg0, io.netty.channel.epoll.LinuxSocket arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.<init>, io.netty.channel.epoll.AbstractEpollStreamChannel$1.<init>
        // Доступ к полям: io.netty.channel.epoll.Native.EPOLLIN, io.netty.channel.epoll.AbstractEpollStreamChannel.flushTask, io.netty.channel.epoll.AbstractEpollStreamChannel.flags, io.netty.channel.epoll.Native.EPOLLRDHUP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractEpollStreamChannel(io.netty.channel.Channel arg0, io.netty.channel.epoll.LinuxSocket arg1, java.net.SocketAddress arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.<init>, io.netty.channel.epoll.AbstractEpollStreamChannel$1.<init>
        // Доступ к полям: io.netty.channel.epoll.Native.EPOLLIN, io.netty.channel.epoll.AbstractEpollStreamChannel.flushTask, io.netty.channel.epoll.AbstractEpollStreamChannel.flags, io.netty.channel.epoll.Native.EPOLLRDHUP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractEpollStreamChannel(io.netty.channel.epoll.LinuxSocket arg0, boolean arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.<init>, io.netty.channel.epoll.AbstractEpollStreamChannel$1.<init>
        // Доступ к полям: io.netty.channel.epoll.Native.EPOLLIN, io.netty.channel.epoll.AbstractEpollStreamChannel.flushTask, io.netty.channel.epoll.AbstractEpollStreamChannel.flags, io.netty.channel.epoll.Native.EPOLLRDHUP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.epoll.AbstractEpollChannel$AbstractEpollUnsafe newUnsafe() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture spliceTo(io.netty.channel.epoll.AbstractEpollStreamChannel arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.newPromise, io.netty.channel.epoll.AbstractEpollStreamChannel.spliceTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture spliceTo(io.netty.channel.epoll.AbstractEpollStreamChannel arg0, int arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 80
        // Строковые константы: "EventLoops are not the same.", "len: ", " (expected: >= 0)" и еще 2
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.eventLoop, java.lang.IllegalArgumentException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.channel.epoll.EpollMode.LEVEL_TRIGGERED, io.netty.channel.epoll.AbstractEpollStreamChannel.SPLICE_TO_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture spliceTo(io.netty.channel.unix.FileDescriptor arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.newPromise, io.netty.channel.epoll.AbstractEpollStreamChannel.spliceTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture spliceTo(io.netty.channel.unix.FileDescriptor arg0, int arg1, int arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 79
        // Строковые константы: "len: ", " (expected: >= 0)", "offset must be >= 0 but was " и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, io.netty.channel.epoll.AbstractEpollStreamChannel.config и другие...
        // Доступ к полям: io.netty.channel.epoll.EpollMode.LEVEL_TRIGGERED, io.netty.channel.epoll.AbstractEpollStreamChannel.SPLICE_TO_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void failSpliceIfClosed(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.isOpen, io.netty.channel.ChannelPromise.tryFailure, io.netty.channel.epoll.AbstractEpollStreamChannel.eventLoop, io.netty.channel.epoll.AbstractEpollStreamChannel$2.<init>, io.netty.channel.EventLoop.execute
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.FAIL_SPLICE_IF_CLOSED_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int writeBytes(io.netty.channel.ChannelOutboundBuffer arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.ChannelOutboundBuffer.remove, io.netty.buffer.ByteBuf.hasMemoryAddress, io.netty.buffer.ByteBuf.nioBufferCount, io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void adjustMaxBytesPerGatheringWrite(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 36
        // Числовые константы: 4096
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.config, io.netty.channel.epoll.EpollChannelConfig.setMaxBytesPerGatheringWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int writeBytesMultiple(io.netty.channel.ChannelOutboundBuffer arg0, io.netty.channel.unix.IovArray arg1) throws java.io.IOException {
        // Байткод инструкций: 52
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.channel.unix.IovArray.size, java.lang.AssertionError.<init>, io.netty.channel.unix.IovArray.count, io.netty.channel.unix.IovArray.memoryAddress, io.netty.channel.epoll.LinuxSocket.writevAddresses и другие...
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.$assertionsDisabled, io.netty.channel.epoll.AbstractEpollStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int writeBytesMultiple(io.netty.channel.ChannelOutboundBuffer arg0, java.nio.ByteBuffer[] arg1, int arg2, long arg3, long arg4) throws java.io.IOException {
        // Байткод инструкций: 43
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.channel.epoll.LinuxSocket.writev, io.netty.channel.epoll.AbstractEpollStreamChannel.adjustMaxBytesPerGatheringWrite, io.netty.channel.ChannelOutboundBuffer.removeBytes
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.$assertionsDisabled, io.netty.channel.epoll.AbstractEpollStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int writeDefaultFileRegion(io.netty.channel.ChannelOutboundBuffer arg0, io.netty.channel.DefaultFileRegion arg1) throws java.lang.Exception {
        // Байткод инструкций: 49
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.channel.DefaultFileRegion.count, io.netty.channel.DefaultFileRegion.transferred, io.netty.channel.ChannelOutboundBuffer.remove, io.netty.channel.DefaultFileRegion.position, io.netty.channel.epoll.LinuxSocket.sendFile
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int writeFileRegion(io.netty.channel.ChannelOutboundBuffer arg0, io.netty.channel.FileRegion arg1) throws java.lang.Exception {
        // Байткод инструкций: 51
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.channel.FileRegion.transferred, io.netty.channel.FileRegion.count, io.netty.channel.ChannelOutboundBuffer.remove, io.netty.channel.epoll.AbstractEpollStreamChannel$EpollSocketWritableByteChannel.<init>, io.netty.channel.FileRegion.transferTo и другие...
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.byteChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 56
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.config, io.netty.channel.epoll.EpollChannelConfig.getWriteSpinCount, io.netty.channel.ChannelOutboundBuffer.size, io.netty.channel.ChannelOutboundBuffer.current, io.netty.channel.epoll.AbstractEpollStreamChannel.doWriteMultiple и другие...
        // Доступ к полям: io.netty.channel.epoll.Native.EPOLLOUT, io.netty.channel.epoll.AbstractEpollStreamChannel.flushTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int doWriteSingle(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 53
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.current, io.netty.channel.epoll.AbstractEpollStreamChannel.writeBytes, io.netty.channel.epoll.AbstractEpollStreamChannel.writeDefaultFileRegion, io.netty.channel.epoll.AbstractEpollStreamChannel.writeFileRegion, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceOutTask.spliceOut и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int doWriteMultiple(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 53
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.config, io.netty.channel.epoll.EpollChannelConfig.getMaxBytesPerGatheringWrite, io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.channel.epoll.AbstractEpollStreamChannel.eventLoop, io.netty.channel.epoll.EpollEventLoop.cleanArray и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.Object filterOutboundMessage(java.lang.Object arg0) {
        // Байткод инструкций: 43
        // Строковые константы: "unsupported message type: "
        // Вызовы методов: io.netty.channel.unix.UnixChannelUtil.isBufferCopyNeededForWrite, io.netty.channel.epoll.AbstractEpollStreamChannel.newDirectBuffer, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.internal.StringUtil.simpleClassName
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.EXPECTED_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void doShutdownOutput() throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.shutdown
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void shutdownInput0(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.shutdown, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOutputShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.isOutputShutdown
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInputShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.isInputShutdown
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.LinuxSocket.isShutdown
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture shutdownOutput() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.newPromise, io.netty.channel.epoll.AbstractEpollStreamChannel.shutdownOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdownOutput(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.epoll.AbstractEpollStreamChannel.unsafe, io.netty.channel.AbstractChannel$AbstractUnsafe.shutdownOutput, io.netty.channel.epoll.AbstractEpollStreamChannel$3.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdownInput() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.newPromise, io.netty.channel.epoll.AbstractEpollStreamChannel.shutdownInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdownInput(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.unsafe, io.netty.channel.epoll.AbstractEpollStreamChannel$EpollStreamUnsafe.prepareToClose, io.netty.channel.epoll.AbstractEpollStreamChannel$4.<init>, java.util.concurrent.Executor.execute, io.netty.channel.epoll.AbstractEpollStreamChannel.eventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdown() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.newPromise, io.netty.channel.epoll.AbstractEpollStreamChannel.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdown(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.shutdownOutput, io.netty.channel.ChannelFuture.isDone, io.netty.channel.epoll.AbstractEpollStreamChannel.shutdownOutputDone, io.netty.channel.epoll.AbstractEpollStreamChannel$6.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void shutdownOutputDone(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.shutdownInput, io.netty.channel.ChannelFuture.isDone, io.netty.channel.epoll.AbstractEpollStreamChannel.shutdownDone, io.netty.channel.epoll.AbstractEpollStreamChannel$7.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void shutdownDone(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Exception suppressed because a..."
        // Вызовы методов: io.netty.channel.ChannelFuture.cause, io.netty.util.internal.logging.InternalLogger.debug, io.netty.channel.ChannelPromise.setFailure, io.netty.channel.ChannelPromise.setSuccess
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void doClose() throws java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.doClose, io.netty.channel.epoll.AbstractEpollStreamChannel.safeClosePipe, io.netty.channel.epoll.AbstractEpollStreamChannel.clearSpliceQueue
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.pipeIn, io.netty.channel.epoll.AbstractEpollStreamChannel.pipeOut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearSpliceQueue() {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Queue.poll, io.netty.channel.ChannelPromise.tryFailure
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.spliceQueue, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask.promise, io.netty.channel.epoll.AbstractEpollStreamChannel.CLEAR_SPLICE_QUEUE_CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void safeClosePipe(io.netty.channel.unix.FileDescriptor arg0) {
        // Байткод инструкций: 18
        // Строковые константы: "Error while closing a pipe"
        // Вызовы методов: io.netty.channel.unix.FileDescriptor.close, io.netty.util.internal.logging.InternalLogger.isWarnEnabled, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addToSpliceQueue(io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.epoll.AbstractEpollStreamChannel.addToSpliceQueue0, io.netty.channel.epoll.AbstractEpollStreamChannel$8.<init>, io.netty.channel.EventLoop.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addToSpliceQueue0(io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.internal.PlatformDependent.newMpscQueue, java.util.Queue.add
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.spliceQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollChannel.isActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.channel.epoll.AbstractEpollStreamChannel arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.clearSpliceQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.channel.epoll.AbstractEpollStreamChannel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.shutdownInput0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.channel.epoll.AbstractEpollStreamChannel arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.shutdownOutputDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$300(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.shutdownDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Queue access$400(io.netty.channel.epoll.AbstractEpollStreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.spliceQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$500(io.netty.channel.epoll.AbstractEpollStreamChannel arg0, io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.addToSpliceQueue0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.channel.unix.FileDescriptor access$600(io.netty.channel.epoll.AbstractEpollStreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.pipeOut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.unix.FileDescriptor access$702(io.netty.channel.epoll.AbstractEpollStreamChannel arg0, io.netty.channel.unix.FileDescriptor arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.pipeIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.unix.FileDescriptor access$602(io.netty.channel.epoll.AbstractEpollStreamChannel arg0, io.netty.channel.unix.FileDescriptor arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.pipeOut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.unix.FileDescriptor access$700(io.netty.channel.epoll.AbstractEpollStreamChannel arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.channel.epoll.AbstractEpollStreamChannel.pipeIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$800(io.netty.channel.unix.FileDescriptor arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.epoll.AbstractEpollStreamChannel.safeClosePipe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

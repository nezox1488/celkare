package io.netty.channel.kqueue;

// Декомпилировано с демаппингом из: io/netty/channel/kqueue/AbstractKQueueStreamChannel.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class AbstractKQueueStreamChannel extends io.netty.channel.kqueue.AbstractKQueueChannel implements io.netty.channel.socket.DuplexChannel {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.channel.ChannelMetadata METADATA;
    private static final java.lang.String EXPECTED_TYPES;
    private java.nio.channels.WritableByteChannel byteChannel;
    private final java.lang.Runnable flushTask;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    AbstractKQueueStreamChannel(io.netty.channel.Channel arg0, io.netty.channel.kqueue.BsdSocket arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.<init>, io.netty.channel.kqueue.AbstractKQueueStreamChannel$1.<init>
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.flushTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractKQueueStreamChannel(io.netty.channel.Channel arg0, io.netty.channel.kqueue.BsdSocket arg1, java.net.SocketAddress arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.<init>, io.netty.channel.kqueue.AbstractKQueueStreamChannel$1.<init>
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.flushTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AbstractKQueueStreamChannel(io.netty.channel.kqueue.BsdSocket arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.isSoErrorZero, io.netty.channel.kqueue.AbstractKQueueStreamChannel.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe newUnsafe() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueStreamUnsafe.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelMetadata metadata() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.METADATA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int writeBytes(io.netty.channel.ChannelOutboundBuffer arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 40
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.channel.ChannelOutboundBuffer.remove, io.netty.buffer.ByteBuf.hasMemoryAddress, io.netty.buffer.ByteBuf.nioBufferCount, io.netty.channel.kqueue.AbstractKQueueStreamChannel.doWriteBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void adjustMaxBytesPerGatheringWrite(long arg0, long arg1, long arg2) {
        // Байткод инструкций: 36
        // Числовые константы: 4096
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.config, io.netty.channel.kqueue.KQueueChannelConfig.setMaxBytesPerGatheringWrite
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int writeBytesMultiple(io.netty.channel.ChannelOutboundBuffer arg0, io.netty.channel.unix.IovArray arg1) throws java.io.IOException {
        // Байткод инструкций: 52
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.channel.unix.IovArray.size, java.lang.AssertionError.<init>, io.netty.channel.unix.IovArray.count, io.netty.channel.unix.IovArray.memoryAddress, io.netty.channel.kqueue.BsdSocket.writevAddresses и другие...
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.$assertionsDisabled, io.netty.channel.kqueue.AbstractKQueueStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int writeBytesMultiple(io.netty.channel.ChannelOutboundBuffer arg0, java.nio.ByteBuffer[] arg1, int arg2, long arg3, long arg4) throws java.io.IOException {
        // Байткод инструкций: 43
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.AssertionError.<init>, io.netty.channel.kqueue.BsdSocket.writev, io.netty.channel.kqueue.AbstractKQueueStreamChannel.adjustMaxBytesPerGatheringWrite, io.netty.channel.ChannelOutboundBuffer.removeBytes
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.$assertionsDisabled, io.netty.channel.kqueue.AbstractKQueueStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int writeDefaultFileRegion(io.netty.channel.ChannelOutboundBuffer arg0, io.netty.channel.DefaultFileRegion arg1) throws java.lang.Exception {
        // Байткод инструкций: 49
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.channel.DefaultFileRegion.count, io.netty.channel.DefaultFileRegion.transferred, io.netty.channel.ChannelOutboundBuffer.remove, io.netty.channel.DefaultFileRegion.position, io.netty.channel.kqueue.BsdSocket.sendFile
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int writeFileRegion(io.netty.channel.ChannelOutboundBuffer arg0, io.netty.channel.FileRegion arg1) throws java.lang.Exception {
        // Байткод инструкций: 51
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.channel.FileRegion.transferred, io.netty.channel.FileRegion.count, io.netty.channel.ChannelOutboundBuffer.remove, io.netty.channel.kqueue.AbstractKQueueStreamChannel$KQueueSocketWritableByteChannel.<init>, io.netty.channel.FileRegion.transferTo и другие...
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.byteChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void doWrite(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 56
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.config, io.netty.channel.kqueue.KQueueChannelConfig.getWriteSpinCount, io.netty.channel.ChannelOutboundBuffer.size, io.netty.channel.ChannelOutboundBuffer.current, io.netty.channel.kqueue.AbstractKQueueStreamChannel.doWriteMultiple и другие...
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.flushTask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int doWriteSingle(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.channel.ChannelOutboundBuffer.current, io.netty.channel.kqueue.AbstractKQueueStreamChannel.writeBytes, io.netty.channel.kqueue.AbstractKQueueStreamChannel.writeDefaultFileRegion, io.netty.channel.kqueue.AbstractKQueueStreamChannel.writeFileRegion, java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int doWriteMultiple(io.netty.channel.ChannelOutboundBuffer arg0) throws java.lang.Exception {
        // Байткод инструкций: 53
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.config, io.netty.channel.kqueue.KQueueChannelConfig.getMaxBytesPerGatheringWrite, io.netty.util.internal.PlatformDependent.hasUnsafe, io.netty.channel.kqueue.AbstractKQueueStreamChannel.eventLoop, io.netty.channel.kqueue.KQueueEventLoop.cleanArray и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.Object filterOutboundMessage(java.lang.Object arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "unsupported message type: "
        // Вызовы методов: io.netty.channel.unix.UnixChannelUtil.isBufferCopyNeededForWrite, io.netty.channel.kqueue.AbstractKQueueStreamChannel.newDirectBuffer, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.internal.StringUtil.simpleClassName
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.EXPECTED_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void doShutdownOutput() throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.shutdown
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOutputShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.isOutputShutdown
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isInputShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.isInputShutdown
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isShutdown() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.isShutdown
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.channel.ChannelFuture shutdownOutput() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.newPromise, io.netty.channel.kqueue.AbstractKQueueStreamChannel.shutdownOutput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdownOutput(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.kqueue.AbstractKQueueStreamChannel.unsafe, io.netty.channel.AbstractChannel$AbstractUnsafe.shutdownOutput, io.netty.channel.kqueue.AbstractKQueueStreamChannel$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdownInput() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.newPromise, io.netty.channel.kqueue.AbstractKQueueStreamChannel.shutdownInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdownInput(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.eventLoop, io.netty.channel.EventLoop.inEventLoop, io.netty.channel.kqueue.AbstractKQueueStreamChannel.shutdownInput0, io.netty.channel.kqueue.AbstractKQueueStreamChannel$3.<init>, io.netty.channel.EventLoop.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void shutdownInput0(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.kqueue.BsdSocket.shutdown, io.netty.channel.ChannelPromise.setFailure, io.netty.channel.ChannelPromise.setSuccess
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.socket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture shutdown() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.newPromise, io.netty.channel.kqueue.AbstractKQueueStreamChannel.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture shutdown(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.shutdownOutput, io.netty.channel.ChannelFuture.isDone, io.netty.channel.kqueue.AbstractKQueueStreamChannel.shutdownOutputDone, io.netty.channel.kqueue.AbstractKQueueStreamChannel$4.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void shutdownOutputDone(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.shutdownInput, io.netty.channel.ChannelFuture.isDone, io.netty.channel.kqueue.AbstractKQueueStreamChannel.shutdownDone, io.netty.channel.kqueue.AbstractKQueueStreamChannel$5.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void shutdownDone(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "Exception suppressed because a..."
        // Вызовы методов: io.netty.channel.ChannelFuture.cause, io.netty.util.internal.logging.InternalLogger.debug, io.netty.channel.ChannelPromise.setFailure, io.netty.channel.ChannelPromise.setSuccess
        // Доступ к полям: io.netty.channel.kqueue.AbstractKQueueStreamChannel.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpen() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.isOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueChannel.isActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected io.netty.channel.AbstractChannel$AbstractUnsafe newUnsafe() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.newUnsafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.channel.kqueue.AbstractKQueueStreamChannel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.shutdownInput0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.channel.kqueue.AbstractKQueueStreamChannel arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.shutdownOutputDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$200(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.kqueue.AbstractKQueueStreamChannel.shutdownDone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

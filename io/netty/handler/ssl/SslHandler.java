package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/SslHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SslHandler extends io.netty.handler.codec.ByteToMessageDecoder implements io.netty.channel.ChannelOutboundHandler {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.util.regex.Pattern IGNORABLE_CLASS_IN_STACK;
    private static final java.util.regex.Pattern IGNORABLE_ERROR_MESSAGE;
    private static final javax.net.ssl.SSLException SSLENGINE_CLOSED;
    private static final javax.net.ssl.SSLException HANDSHAKE_TIMED_OUT;
    private static final java.nio.channels.ClosedChannelException CHANNEL_CLOSED;
    private static final int MAX_PLAINTEXT_LENGTH = 16384;
    private volatile io.netty.channel.ChannelHandlerContext ctx;
    private final javax.net.ssl.SSLEngine engine;
    private final io.netty.handler.ssl.SslHandler$SslEngineType engineType;
    private final java.util.concurrent.Executor delegatedTaskExecutor;
    private final boolean jdkCompatibilityMode;
    private final java.nio.ByteBuffer[] singleBuffer;
    private final boolean startTls;
    private boolean sentFirstMessage;
    private boolean flushedBeforeHandshake;
    private boolean readDuringHandshake;
    private boolean handshakeStarted;
    private io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue pendingUnencryptedWrites;
    private io.netty.util.concurrent.Promise handshakePromise;
    private final io.netty.handler.ssl.SslHandler$LazyChannelPromise sslClosePromise;
    private boolean needsFlush;
    private boolean outboundClosed;
    private boolean closeNotify;
    private int packetLength;
    private boolean firedChannelRead;
    private volatile long handshakeTimeoutMillis;
    private volatile long closeNotifyFlushTimeoutMillis;
    private volatile long closeNotifyReadTimeoutMillis;
    volatile int wrapDataSize;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public SslHandler(javax.net.ssl.SSLEngine arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SslHandler(javax.net.ssl.SSLEngine arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.SslHandler.<init>
        // Доступ к полям: io.netty.util.concurrent.ImmediateExecutor.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SslHandler(javax.net.ssl.SSLEngine arg0, java.util.concurrent.Executor arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.SslHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SslHandler(javax.net.ssl.SSLEngine arg0, boolean arg1, java.util.concurrent.Executor arg2) {
        // Байткод инструкций: 70
        // Строковые константы: "engine", "delegatedTaskExecutor"
        // Числовые константы: 10000, 3000
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, io.netty.handler.ssl.SslHandler$LazyChannelPromise.<init>, java.lang.NullPointerException.<init>, io.netty.handler.ssl.SslHandler$SslEngineType.forEngine, io.netty.handler.ssl.SslHandler$SslEngineType.jdkCompatibilityMode и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.singleBuffer, io.netty.handler.ssl.SslHandler.handshakePromise, io.netty.handler.ssl.SslHandler.sslClosePromise, io.netty.handler.ssl.SslHandler.handshakeTimeoutMillis, io.netty.handler.ssl.SslHandler.closeNotifyFlushTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getHandshakeTimeoutMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslHandler.handshakeTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setHandshakeTimeout(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "unit"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.concurrent.TimeUnit.toMillis, io.netty.handler.ssl.SslHandler.setHandshakeTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setHandshakeTimeoutMillis(long arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "handshakeTimeoutMillis: ", " (expected: >= 0)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.ssl.SslHandler.handshakeTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setWrapDataSize(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.ssl.SslHandler.wrapDataSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getCloseNotifyTimeoutMillis() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.ssl.SslHandler.getCloseNotifyFlushTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setCloseNotifyTimeout(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslHandler.setCloseNotifyFlushTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCloseNotifyTimeoutMillis(long arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslHandler.setCloseNotifyFlushTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final long getCloseNotifyFlushTimeoutMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslHandler.closeNotifyFlushTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final void setCloseNotifyFlushTimeout(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.TimeUnit.toMillis, io.netty.handler.ssl.SslHandler.setCloseNotifyFlushTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setCloseNotifyFlushTimeoutMillis(long arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "closeNotifyFlushTimeoutMillis:...", " (expected: >= 0)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.ssl.SslHandler.closeNotifyFlushTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final long getCloseNotifyReadTimeoutMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslHandler.closeNotifyReadTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final void setCloseNotifyReadTimeout(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.TimeUnit.toMillis, io.netty.handler.ssl.SslHandler.setCloseNotifyReadTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void setCloseNotifyReadTimeoutMillis(long arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "closeNotifyReadTimeoutMillis: ", " (expected: >= 0)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.ssl.SslHandler.closeNotifyReadTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.net.ssl.SSLEngine engine() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslHandler.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String applicationProtocol() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.ssl.SslHandler.engine, io.netty.handler.ssl.ApplicationProtocolAccessor.getNegotiatedApplicationProtocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future handshakeFuture() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslHandler.handshakePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.ssl.SslHandler.close
        // Доступ к полям: io.netty.handler.ssl.SslHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close(io.netty.channel.ChannelPromise arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.handler.ssl.SslHandler$1.<init>, io.netty.util.concurrent.EventExecutor.execute
        // Доступ к полям: io.netty.handler.ssl.SslHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future sslCloseFuture() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslHandler.sslClosePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void handlerRemoved0(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 27
        // Строковые константы: "Pending write on removal of Ss..."
        // Вызовы методов: io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.isEmpty, io.netty.channel.ChannelException.<init>, io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.releaseAndFailAll, io.netty.util.ReferenceCounted.release
        // Доступ к полям: io.netty.handler.ssl.SslHandler.pendingUnencryptedWrites, io.netty.handler.ssl.SslHandler.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, java.net.SocketAddress arg2, io.netty.channel.ChannelPromise arg3) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.connect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deregister(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.deregister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void disconnect(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.SslHandler.closeOutboundAndChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.ssl.SslHandler.closeOutboundAndChannel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.util.concurrent.Promise.isDone, io.netty.channel.ChannelHandlerContext.read
        // Доступ к полям: io.netty.handler.ssl.SslHandler.handshakePromise, io.netty.handler.ssl.SslHandler.readDuringHandshake
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.IllegalStateException newPendingWritesNullException() {
        // Байткод инструкций: 5
        // Строковые константы: "pendingUnencryptedWrites is nu..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 41
        // Вызовы методов: io.netty.handler.codec.UnsupportedMessageTypeException.<init>, io.netty.util.ReferenceCountUtil.safeRelease, io.netty.channel.ChannelPromise.setFailure, io.netty.handler.ssl.SslHandler.newPendingWritesNullException, io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.add
        // Доступ к полям: io.netty.handler.ssl.SslHandler.pendingUnencryptedWrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.writeAndRemoveAll, io.netty.handler.ssl.SslHandler.forceFlush, io.netty.handler.ssl.SslHandler.wrapAndFlush, io.netty.handler.ssl.SslHandler.setHandshakeFailure, io.netty.util.internal.PlatformDependent.throwException
        // Доступ к полям: io.netty.handler.ssl.SslHandler.startTls, io.netty.handler.ssl.SslHandler.sentFirstMessage, io.netty.handler.ssl.SslHandler.pendingUnencryptedWrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void wrapAndFlush(io.netty.channel.ChannelHandlerContext arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.isEmpty, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.add, io.netty.util.concurrent.Promise.isDone, io.netty.handler.ssl.SslHandler.wrap
        // Доступ к полям: io.netty.handler.ssl.SslHandler.pendingUnencryptedWrites, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.handler.ssl.SslHandler.handshakePromise, io.netty.handler.ssl.SslHandler.flushedBeforeHandshake
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void wrap(io.netty.channel.ChannelHandlerContext arg0, boolean arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 214
        // Строковые константы: "Unknown handshake status: "
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.channel.ChannelHandlerContext.isRemoved, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.remove, io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.removeFirst и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.wrapDataSize, io.netty.handler.ssl.SslHandler.pendingUnencryptedWrites, io.netty.handler.ssl.SslHandler.engine, javax.net.ssl.SSLEngineResult$Status.CLOSED, io.netty.handler.ssl.SslHandler.SSLENGINE_CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void finishWrap(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.channel.ChannelPromise arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.release, io.netty.channel.ChannelHandlerContext.write, io.netty.handler.ssl.SslHandler.readIfNeeded
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.handler.ssl.SslHandler.needsFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean wrapNonAppData(io.netty.channel.ChannelHandlerContext arg0, boolean arg1) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 159
        // Строковые константы: "Unknown handshake status: "
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.channel.ChannelHandlerContext.isRemoved, io.netty.handler.ssl.SslHandler.allocateOutNetBuf, io.netty.handler.ssl.SslHandler.wrap, javax.net.ssl.SSLEngineResult.bytesProduced и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.engine, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.handler.ssl.SslHandler.needsFlush, io.netty.handler.ssl.SslHandler$10.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus, javax.net.ssl.SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private javax.net.ssl.SSLEngineResult wrap(io.netty.buffer.ByteBufAllocator arg0, javax.net.ssl.SSLEngine arg1, io.netty.buffer.ByteBuf arg2, io.netty.buffer.ByteBuf arg3) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 137
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.isDirect, io.netty.buffer.ByteBuf.nioBufferCount, io.netty.buffer.ByteBuf.internalNioBuffer и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.engineType, io.netty.handler.ssl.SslHandler$SslEngineType.wantsDirectBuffer, io.netty.handler.ssl.SslHandler.singleBuffer, io.netty.handler.ssl.SslHandler$10.$SwitchMap$javax$net$ssl$SSLEngineResult$Status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.ssl.SslHandler.setHandshakeFailure, io.netty.handler.ssl.SslHandler.notifyClosePromise, io.netty.handler.codec.ByteToMessageDecoder.channelInactive
        // Доступ к полям: io.netty.handler.ssl.SslHandler.CHANNEL_CLOSED, io.netty.handler.ssl.SslHandler.outboundClosed, io.netty.handler.ssl.SslHandler.handshakeStarted
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 29
        // Строковые константы: "{} Swallowing a harmless 'conn..."
        // Вызовы методов: io.netty.handler.ssl.SslHandler.ignoreException, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, io.netty.channel.ChannelHandlerContext.channel, io.netty.util.internal.logging.InternalLogger.debug, io.netty.channel.Channel.isActive
        // Доступ к полям: io.netty.handler.ssl.SslHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean ignoreException(java.lang.Throwable arg0) {
        // Байткод инструкций: 126
        // Строковые константы: "io.netty.", "read", "com.sun.nio.sctp.SctpChannel" и еще 1
        // Вызовы методов: io.netty.handler.ssl.SslHandler$LazyChannelPromise.isDone, java.lang.Throwable.getMessage, java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches, java.lang.Throwable.getStackTrace и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.sslClosePromise, io.netty.handler.ssl.SslHandler.IGNORABLE_ERROR_MESSAGE, io.netty.handler.ssl.SslHandler.IGNORABLE_CLASS_IN_STACK, io.netty.handler.ssl.SslHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isEncrypted(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "buffer must have at least 5 re..."
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, java.lang.IllegalArgumentException.<init>, io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.ssl.SslUtils.getEncryptedPacketLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void decodeJdkCompatible(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws io.netty.handler.ssl.NotSslRecordException {
        // Байткод инструкций: 121
        // Строковые константы: "not an SSL/TLS record: ", "we feed the SSLEngine a packet...", " but it only consumed: "
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.ssl.SslUtils.getEncryptedPacketLength, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.packetLength, io.netty.handler.ssl.SslHandler.$assertionsDisabled, io.netty.handler.ssl.SslHandler.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void decodeNonJdkCompatible(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.ssl.SslHandler.unwrap, io.netty.buffer.ByteBuf.skipBytes, io.netty.handler.ssl.SslHandler.handleUnwrapThrowable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleUnwrapThrowable(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "SSLException during trying to ..."
        // Вызовы методов: io.netty.util.concurrent.Promise.tryFailure, io.netty.handler.ssl.SslHandshakeCompletionEvent.<init>, io.netty.channel.ChannelHandlerContext.fireUserEventTriggered, io.netty.handler.ssl.SslHandler.wrapAndFlush, io.netty.handler.ssl.SslHandler.setHandshakeFailure и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.handshakePromise, io.netty.handler.ssl.SslHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.ssl.SslHandler.decodeJdkCompatible, io.netty.handler.ssl.SslHandler.decodeNonJdkCompatible
        // Доступ к полям: io.netty.handler.ssl.SslHandler.jdkCompatibilityMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.ssl.SslHandler.discardSomeReadBytes, io.netty.handler.ssl.SslHandler.flushIfNeeded, io.netty.handler.ssl.SslHandler.readIfNeeded, io.netty.channel.ChannelHandlerContext.fireChannelReadComplete
        // Доступ к полям: io.netty.handler.ssl.SslHandler.firedChannelRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readIfNeeded(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.isAutoRead, io.netty.util.concurrent.Promise.isDone, io.netty.channel.ChannelHandlerContext.read
        // Доступ к полям: io.netty.handler.ssl.SslHandler.firedChannelRead, io.netty.handler.ssl.SslHandler.handshakePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void flushIfNeeded(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.SslHandler.forceFlush
        // Доступ к полям: io.netty.handler.ssl.SslHandler.needsFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void unwrapNonAppData(io.netty.channel.ChannelHandlerContext arg0) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.SslHandler.unwrap
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int unwrap(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) throws javax.net.ssl.SSLException {
        // Байткод инструкций: 276
        // Строковые константы: "Two consecutive overflows but ...", " getApplicationBufferSize: ", " maybe too small." и еще 1
        // Вызовы методов: io.netty.handler.ssl.SslHandler.allocate, io.netty.channel.ChannelHandlerContext.isRemoved, io.netty.handler.ssl.SslHandler$SslEngineType.unwrap, javax.net.ssl.SSLEngineResult.getStatus, javax.net.ssl.SSLEngineResult.getHandshakeStatus и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.engineType, io.netty.handler.ssl.SslHandler$10.$SwitchMap$javax$net$ssl$SSLEngineResult$Status, io.netty.handler.ssl.SslHandler.engine, io.netty.handler.ssl.SslHandler.firedChannelRead, io.netty.handler.ssl.SslHandler$10.$SwitchMap$javax$net$ssl$SSLEngineResult$HandshakeStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.nio.ByteBuffer toByteBuffer(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.ByteBuf.nioBufferCount, io.netty.buffer.ByteBuf.internalNioBuffer, io.netty.buffer.ByteBuf.nioBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void runDelegatedTasks() {
        // Байткод инструкций: 81
        // Вызовы методов: javax.net.ssl.SSLEngine.getDelegatedTask, java.lang.Runnable.run, java.util.ArrayList.<init>, java.util.List.add, java.util.List.isEmpty и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.delegatedTaskExecutor, io.netty.util.concurrent.ImmediateExecutor.INSTANCE, io.netty.handler.ssl.SslHandler.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean setHandshakeSuccessIfStillHandshaking() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.util.concurrent.Promise.isDone, io.netty.handler.ssl.SslHandler.setHandshakeSuccess
        // Доступ к полям: io.netty.handler.ssl.SslHandler.handshakePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setHandshakeSuccess() {
        // Байткод инструкций: 44
        // Строковые константы: "{} HANDSHAKEN: {}"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.util.concurrent.Promise.trySuccess, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, javax.net.ssl.SSLEngine.getSession, javax.net.ssl.SSLSession.getCipherSuite
        // Доступ к полям: io.netty.handler.ssl.SslHandler.handshakePromise, io.netty.handler.ssl.SslHandler.ctx, io.netty.handler.ssl.SslHandler.logger, io.netty.handler.ssl.SslHandler.engine, io.netty.handler.ssl.SslHandshakeCompletionEvent.SUCCESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setHandshakeFailure(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.SslHandler.setHandshakeFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setHandshakeFailure(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1, boolean arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 64
        // Строковые константы: "possible truncation attack", "{} SSLEngine.closeInbound() ra..."
        // Вызовы методов: javax.net.ssl.SSLEngine.closeOutbound, javax.net.ssl.SSLEngine.closeInbound, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, javax.net.ssl.SSLException.getMessage, java.lang.String.contains и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.outboundClosed, io.netty.handler.ssl.SslHandler.engine, io.netty.handler.ssl.SslHandler.logger, io.netty.handler.ssl.SslHandler.handshakePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void releaseAndFailAll(java.lang.Throwable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.releaseAndFailAll
        // Доступ к полям: io.netty.handler.ssl.SslHandler.pendingUnencryptedWrites, io.netty.handler.ssl.SslHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void notifyClosePromise(java.lang.Throwable arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.ssl.SslHandler$LazyChannelPromise.trySuccess, io.netty.channel.ChannelHandlerContext.fireUserEventTriggered, io.netty.handler.ssl.SslHandler$LazyChannelPromise.tryFailure, io.netty.handler.ssl.SslCloseCompletionEvent.<init>
        // Доступ к полям: io.netty.handler.ssl.SslHandler.sslClosePromise, io.netty.handler.ssl.SslHandler.ctx, io.netty.handler.ssl.SslCloseCompletionEvent.SUCCESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void closeOutboundAndChannel(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 111
        // Вызовы методов: javax.net.ssl.SSLEngine.closeOutbound, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, io.netty.channel.ChannelHandlerContext.disconnect, io.netty.channel.ChannelHandlerContext.close и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.outboundClosed, io.netty.handler.ssl.SslHandler.engine, io.netty.handler.ssl.SslHandler.closeNotify, io.netty.handler.ssl.SslHandler.sslClosePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void flush(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.add, io.netty.handler.ssl.SslHandler.newPendingWritesNullException, io.netty.channel.ChannelPromise.setFailure, io.netty.handler.ssl.SslHandler.flush
        // Доступ к полям: io.netty.handler.ssl.SslHandler.pendingUnencryptedWrites, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.ssl.SslHandler$SslHandlerCoalescingBufferQueue.<init>, io.netty.channel.Channel.isActive, io.netty.handler.ssl.SslHandler.startHandshakeProcessing
        // Доступ к полям: io.netty.handler.ssl.SslHandler.ctx, io.netty.handler.ssl.SslHandler.pendingUnencryptedWrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void startHandshakeProcessing() {
        // Байткод инструкций: 17
        // Вызовы методов: javax.net.ssl.SSLEngine.getUseClientMode, io.netty.handler.ssl.SslHandler.handshake, io.netty.handler.ssl.SslHandler.applyHandshakeTimeout
        // Доступ к полям: io.netty.handler.ssl.SslHandler.handshakeStarted, io.netty.handler.ssl.SslHandler.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.util.concurrent.Future renegotiate() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.IllegalStateException.<init>, io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.newPromise, io.netty.handler.ssl.SslHandler.renegotiate
        // Доступ к полям: io.netty.handler.ssl.SslHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future renegotiate(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "promise"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.IllegalStateException.<init>, io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, io.netty.handler.ssl.SslHandler$4.<init>
        // Доступ к полям: io.netty.handler.ssl.SslHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void handshake(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 86
        // Вызовы методов: io.netty.util.concurrent.Promise.isDone, io.netty.handler.ssl.SslHandler$5.<init>, io.netty.util.concurrent.Promise.addListener, javax.net.ssl.SSLEngine.getHandshakeStatus, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.handshakePromise, io.netty.handler.ssl.SslHandler.engine, javax.net.ssl.SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING, io.netty.handler.ssl.SslHandler.$assertionsDisabled, io.netty.handler.ssl.SslHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void applyHandshakeTimeout(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: io.netty.util.concurrent.Promise.isDone, io.netty.channel.ChannelHandlerContext.executor, io.netty.handler.ssl.SslHandler$6.<init>, io.netty.util.concurrent.EventExecutor.schedule, io.netty.handler.ssl.SslHandler$7.<init>
        // Доступ к полям: io.netty.handler.ssl.SslHandler.handshakePromise, io.netty.handler.ssl.SslHandler.handshakeTimeoutMillis, io.netty.handler.ssl.SslHandler.ctx, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void forceFlush(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.flush
        // Доступ к полям: io.netty.handler.ssl.SslHandler.needsFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelActive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.SslHandler.startHandshakeProcessing, io.netty.channel.ChannelHandlerContext.fireChannelActive
        // Доступ к полям: io.netty.handler.ssl.SslHandler.startTls
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void safeClose(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 54
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, io.netty.channel.ChannelHandlerContext.close, io.netty.channel.ChannelFuture.isDone, io.netty.channel.ChannelHandlerContext.executor и другие...
        // Доступ к полям: io.netty.handler.ssl.SslHandler.closeNotifyFlushTimeoutMillis, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void addCloseListener(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.ChannelPromiseNotifier.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.buffer.ByteBuf allocate(io.netty.channel.ChannelHandlerContext arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.directBuffer, io.netty.buffer.ByteBufAllocator.buffer
        // Доступ к полям: io.netty.handler.ssl.SslHandler.engineType, io.netty.handler.ssl.SslHandler$SslEngineType.wantsDirectBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.buffer.ByteBuf allocateOutNetBuf(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.ssl.SslHandler$SslEngineType.calculateWrapBufferCapacity, io.netty.handler.ssl.SslHandler.allocate
        // Доступ к полям: io.netty.handler.ssl.SslHandler.engineType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean attemptCopyToCumulation(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 42
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.capacity, io.netty.buffer.ByteBuf.isWritable, io.netty.buffer.ByteBuf.ensureWritable, io.netty.buffer.ByteBufUtil.ensureWritableSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static javax.net.ssl.SSLEngine access$100(io.netty.handler.ssl.SslHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslHandler.engine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.ByteBuffer[] access$200(io.netty.handler.ssl.SslHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslHandler.singleBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.ByteBuffer access$300(io.netty.buffer.ByteBuf arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslHandler.toByteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$502(io.netty.handler.ssl.SslHandler arg0, boolean arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.ssl.SslHandler.outboundClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$600(io.netty.handler.ssl.SslHandler arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslHandler.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.util.internal.logging.InternalLogger access$700() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.SslHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelHandlerContext access$800(io.netty.handler.ssl.SslHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$900(io.netty.handler.ssl.SslHandler arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslHandler.handshake
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static javax.net.ssl.SSLException access$1000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.ssl.SslHandler.HANDSHAKE_TIMED_OUT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.concurrent.Promise access$1100(io.netty.handler.ssl.SslHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslHandler.handshakePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$1200(io.netty.handler.ssl.SslHandler arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslHandler.releaseAndFailAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1300(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SslHandler.addCloseListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static long access$1400(io.netty.handler.ssl.SslHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslHandler.closeNotifyReadTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static io.netty.handler.ssl.SslHandler$LazyChannelPromise access$1500(io.netty.handler.ssl.SslHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.ssl.SslHandler.sslClosePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$1600(io.netty.buffer.ByteBuf arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.ssl.SslHandler.attemptCopyToCumulation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

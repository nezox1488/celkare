package io.netty.handler.proxy;

// Декомпилировано с демаппингом из: io/netty/handler/proxy/ProxyHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class ProxyHandler extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final long DEFAULT_CONNECT_TIMEOUT_MILLIS = 10000;
    static final java.lang.String AUTH_NONE = "none";
    private final java.net.SocketAddress proxyAddress;
    private volatile java.net.SocketAddress destinationAddress;
    private volatile long connectTimeoutMillis;
    private volatile io.netty.channel.ChannelHandlerContext ctx;
    private io.netty.channel.PendingWriteQueue pendingWrites;
    private boolean finished;
    private boolean suppressChannelReadComplete;
    private boolean flushedPrematurely;
    private final io.netty.handler.proxy.ProxyHandler$LazyChannelPromise connectPromise;
    private io.netty.util.concurrent.ScheduledFuture connectTimeoutFuture;
    private final io.netty.channel.ChannelFutureListener writeListener;

    // ========== МЕТОДЫ ==========

    protected ProxyHandler(java.net.SocketAddress arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "proxyAddress"
        // Числовые константы: 10000
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, io.netty.handler.proxy.ProxyHandler$LazyChannelPromise.<init>, io.netty.handler.proxy.ProxyHandler$1.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.connectTimeoutMillis, io.netty.handler.proxy.ProxyHandler.connectPromise, io.netty.handler.proxy.ProxyHandler.writeListener, io.netty.handler.proxy.ProxyHandler.proxyAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.String protocol();

    public abstract java.lang.String authScheme();

    public final java.net.SocketAddress proxyAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.proxyAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.net.SocketAddress destinationAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.destinationAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean isConnected() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler$LazyChannelPromise.isSuccess
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.connectPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final io.netty.util.concurrent.Future connectFuture() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.connectPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final long connectTimeoutMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.connectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public final void setConnectTimeoutMillis(long arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.connectTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.addCodec, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, io.netty.handler.proxy.ProxyHandler.sendInitialMessage
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void addCodec(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    protected abstract void removeEncoder(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    protected abstract void removeDecoder(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    public final void connect(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, java.net.SocketAddress arg2, io.netty.channel.ChannelPromise arg3) throws java.lang.Exception {
        // Байткод инструкций: 22
        // Вызовы методов: java.nio.channels.ConnectionPendingException.<init>, io.netty.channel.ChannelPromise.setFailure, io.netty.channel.ChannelHandlerContext.connect
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.destinationAddress, io.netty.handler.proxy.ProxyHandler.proxyAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void channelActive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.sendInitialMessage, io.netty.channel.ChannelHandlerContext.fireChannelActive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendInitialMessage(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.handler.proxy.ProxyHandler$2.<init>, io.netty.util.concurrent.EventExecutor.schedule, io.netty.handler.proxy.ProxyHandler.newInitialMessage, io.netty.handler.proxy.ProxyHandler.sendToProxyServer
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.connectTimeoutMillis, java.util.concurrent.TimeUnit.MILLISECONDS, io.netty.handler.proxy.ProxyHandler.connectTimeoutFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.Object newInitialMessage(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception;

    protected final void sendToProxyServer(java.lang.Object arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.writeAndFlush, io.netty.channel.ChannelFuture.addListener
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.ctx, io.netty.handler.proxy.ProxyHandler.writeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Строковые константы: "disconnected"
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireChannelInactive, io.netty.handler.proxy.ProxyHandler.exceptionMessage, io.netty.handler.proxy.ProxyConnectException.<init>, io.netty.handler.proxy.ProxyHandler.setConnectFailure
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireExceptionCaught, io.netty.handler.proxy.ProxyHandler.setConnectFailure
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 67
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireChannelRead, io.netty.handler.proxy.ProxyHandler.handleResponse, io.netty.handler.proxy.ProxyHandler.setConnectSuccess, io.netty.util.ReferenceCountUtil.release, io.netty.handler.proxy.ProxyHandler.setConnectFailure и другие...
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.finished, io.netty.handler.proxy.ProxyHandler.suppressChannelReadComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract boolean handleResponse(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception;

    private void setConnectSuccess() {
        // Байткод инструкций: 67
        // Строковые константы: "failed to remove all codec han..."
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.cancelConnectTimeoutFuture, io.netty.handler.proxy.ProxyHandler$LazyChannelPromise.isDone, io.netty.handler.proxy.ProxyHandler.safeRemoveEncoder, io.netty.handler.proxy.ProxyHandler.protocol, io.netty.handler.proxy.ProxyHandler.authScheme и другие...
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.finished, io.netty.handler.proxy.ProxyHandler.connectPromise, io.netty.handler.proxy.ProxyHandler.ctx, io.netty.handler.proxy.ProxyHandler.proxyAddress, io.netty.handler.proxy.ProxyHandler.destinationAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean safeRemoveDecoder() {
        // Байткод инструкций: 16
        // Строковые константы: "Failed to remove proxy decoder..."
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.removeDecoder, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.ctx, io.netty.handler.proxy.ProxyHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean safeRemoveEncoder() {
        // Байткод инструкций: 16
        // Строковые константы: "Failed to remove proxy encoder..."
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.removeEncoder, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.ctx, io.netty.handler.proxy.ProxyHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setConnectFailure(java.lang.Throwable arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.cancelConnectTimeoutFuture, io.netty.handler.proxy.ProxyHandler$LazyChannelPromise.isDone, java.lang.Throwable.toString, io.netty.handler.proxy.ProxyHandler.exceptionMessage, io.netty.handler.proxy.ProxyConnectException.<init>
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.finished, io.netty.handler.proxy.ProxyHandler.connectPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void failPendingWritesAndClose(java.lang.Throwable arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.failPendingWrites, io.netty.handler.proxy.ProxyHandler$LazyChannelPromise.tryFailure, io.netty.channel.ChannelHandlerContext.fireExceptionCaught, io.netty.channel.ChannelHandlerContext.close
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.connectPromise, io.netty.handler.proxy.ProxyHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void cancelConnectTimeoutFuture() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.util.concurrent.ScheduledFuture.cancel
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.connectTimeoutFuture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final java.lang.String exceptionMessage(java.lang.String arg0) {
        // Байткод инструкций: 44
        // Строковые константы: "", ", ", ", " и еще 2
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, io.netty.handler.proxy.ProxyHandler.protocol, java.lang.StringBuilder.append, io.netty.handler.proxy.ProxyHandler.authScheme
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.proxyAddress, io.netty.handler.proxy.ProxyHandler.destinationAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.readIfNeeded, io.netty.channel.ChannelHandlerContext.fireChannelReadComplete
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.suppressChannelReadComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.writePendingWrites, io.netty.channel.ChannelHandlerContext.write, io.netty.handler.proxy.ProxyHandler.addPendingWrite
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.finished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void flush(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.writePendingWrites, io.netty.channel.ChannelHandlerContext.flush
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.finished, io.netty.handler.proxy.ProxyHandler.flushedPrematurely
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void readIfNeeded(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.isAutoRead, io.netty.channel.ChannelHandlerContext.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writePendingWrites() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.PendingWriteQueue.removeAndWriteAll
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.pendingWrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void failPendingWrites(java.lang.Throwable arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.PendingWriteQueue.removeAndFailAll
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.pendingWrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addPendingWrite(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.channel.PendingWriteQueue.<init>, io.netty.channel.PendingWriteQueue.add
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.pendingWrites
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$100(io.netty.handler.proxy.ProxyHandler arg0, java.lang.Throwable arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.setConnectFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.proxy.ProxyHandler$LazyChannelPromise access$200(io.netty.handler.proxy.ProxyHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.connectPromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelHandlerContext access$300(io.netty.handler.proxy.ProxyHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.proxy.ProxyHandler.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

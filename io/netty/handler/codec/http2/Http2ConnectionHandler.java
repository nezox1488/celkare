package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2ConnectionHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2ConnectionHandler extends io.netty.handler.codec.ByteToMessageDecoder implements io.netty.handler.codec.http2.Http2LifecycleManager, io.netty.channel.ChannelOutboundHandler {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final io.netty.handler.codec.http2.Http2Headers HEADERS_TOO_LARGE_HEADERS;
    private static final io.netty.buffer.ByteBuf HTTP_1_X_BUF;
    private final io.netty.handler.codec.http2.Http2ConnectionDecoder decoder;
    private final io.netty.handler.codec.http2.Http2ConnectionEncoder encoder;
    private final io.netty.handler.codec.http2.Http2Settings initialSettings;
    private io.netty.channel.ChannelFutureListener closeListener;
    private io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder byteDecoder;
    private long gracefulShutdownTimeoutMillis;

    // ========== МЕТОДЫ ==========

    protected Http2ConnectionHandler(io.netty.handler.codec.http2.Http2ConnectionDecoder arg0, io.netty.handler.codec.http2.Http2ConnectionEncoder arg1, io.netty.handler.codec.http2.Http2Settings arg2) {
        // Байткод инструкций: 32
        // Строковые константы: "initialSettings", "decoder", "encoder" и еще 1
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.Http2ConnectionEncoder.connection, io.netty.handler.codec.http2.Http2ConnectionDecoder.connection, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.initialSettings, io.netty.handler.codec.http2.Http2ConnectionHandler.decoder, io.netty.handler.codec.http2.Http2ConnectionHandler.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    Http2ConnectionHandler(boolean arg0, io.netty.handler.codec.http2.Http2FrameWriter arg1, io.netty.handler.codec.http2.Http2FrameLogger arg2, io.netty.handler.codec.http2.Http2Settings arg3) {
        // Байткод инструкций: 67
        // Строковые константы: "initialSettings"
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.DefaultHttp2Connection.<init>, io.netty.handler.codec.http2.Http2Settings.maxHeaderListSize, io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.initialSettings, io.netty.handler.codec.http2.Http2ConnectionHandler.encoder, io.netty.handler.codec.http2.Http2ConnectionHandler.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long gracefulShutdownTimeoutMillis() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.gracefulShutdownTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void gracefulShutdownTimeoutMillis(long arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "gracefulShutdownTimeoutMillis:...", " (expected: -1 for indefinite ..."
        // Числовые константы: -1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.gracefulShutdownTimeoutMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2Connection connection() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionEncoder.connection
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2ConnectionDecoder decoder() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2ConnectionEncoder encoder() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean prefaceSent() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder.prefaceSent
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.byteDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void onHttpClientUpgrade() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 40
        // Строковые константы: "Client-side HTTP upgrade reque...", "HTTP upgrade must occur after ...", "HTTP upgrade must occur before..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.connection, io.netty.handler.codec.http2.Http2Connection.isServer, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.handler.codec.http2.Http2ConnectionHandler.prefaceSent, io.netty.handler.codec.http2.Http2ConnectionDecoder.prefaceReceived
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR, io.netty.handler.codec.http2.Http2ConnectionHandler.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onHttpServerUpgrade(io.netty.handler.codec.http2.Http2Settings arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 44
        // Строковые константы: "Server-side HTTP upgrade reque...", "HTTP upgrade must occur after ...", "HTTP upgrade must occur before..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.connection, io.netty.handler.codec.http2.Http2Connection.isServer, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.handler.codec.http2.Http2ConnectionHandler.prefaceSent, io.netty.handler.codec.http2.Http2ConnectionDecoder.prefaceReceived
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR, io.netty.handler.codec.http2.Http2ConnectionHandler.decoder, io.netty.handler.codec.http2.Http2ConnectionHandler.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Error flushing"
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionEncoder.flowController, io.netty.handler.codec.http2.Http2RemoteFlowController.writePendingBytes, io.netty.channel.ChannelHandlerContext.flush, io.netty.handler.codec.http2.Http2ConnectionHandler.onError, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.encoder, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionEncoder.lifecycleManager, io.netty.handler.codec.http2.Http2ConnectionDecoder.lifecycleManager, io.netty.handler.codec.http2.Http2ConnectionEncoder.flowController, io.netty.handler.codec.http2.Http2RemoteFlowController.channelHandlerContext, io.netty.handler.codec.http2.Http2ConnectionDecoder.flowController
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.encoder, io.netty.handler.codec.http2.Http2ConnectionHandler.decoder, io.netty.handler.codec.http2.Http2ConnectionHandler.byteDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handlerRemoved0(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder.handlerRemoved
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.byteDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelActive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler$PrefaceDecoder.<init>, io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder.channelActive, io.netty.handler.codec.ByteToMessageDecoder.channelActive
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.byteDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.channelInactive, io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder.channelInactive
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.byteDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelWritabilityChanged(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isWritable, io.netty.handler.codec.http2.Http2ConnectionHandler.flush, io.netty.handler.codec.http2.Http2ConnectionEncoder.flowController, io.netty.handler.codec.http2.Http2RemoteFlowController.channelWritabilityChanged
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder.decode
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.byteDecoder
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

    public void disconnect(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.disconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.channel.ChannelPromise.unvoid, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.isActive, io.netty.channel.ChannelHandlerContext.close, io.netty.handler.codec.http2.Http2ConnectionHandler.connection
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doGracefulShutdown(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelFuture arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.isGracefulShutdownComplete, io.netty.handler.codec.http2.Http2ConnectionHandler$ClosingChannelFutureListener.<init>, io.netty.channel.ChannelFuture.addListener
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.gracefulShutdownTimeoutMillis, io.netty.handler.codec.http2.Http2ConnectionHandler.closeListener, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deregister(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.deregister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.channelReadComplete0, io.netty.handler.codec.http2.Http2ConnectionHandler.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void channelReadComplete0(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.channelReadComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil.getEmbeddedHttp2Exception, io.netty.handler.codec.http2.Http2ConnectionHandler.onError, io.netty.handler.codec.ByteToMessageDecoder.exceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeStreamLocal(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.channel.ChannelFuture arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.state, io.netty.handler.codec.http2.Http2Stream$State.ordinal, io.netty.handler.codec.http2.Http2Stream.closeLocalSide, io.netty.handler.codec.http2.Http2ConnectionHandler.closeStream
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$5.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeStreamRemote(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.channel.ChannelFuture arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.state, io.netty.handler.codec.http2.Http2Stream$State.ordinal, io.netty.handler.codec.http2.Http2Stream.closeRemoteSide, io.netty.handler.codec.http2.Http2ConnectionHandler.closeStream
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$5.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closeStream(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.channel.ChannelFuture arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.close, io.netty.channel.ChannelFuture.isDone, io.netty.handler.codec.http2.Http2ConnectionHandler.checkCloseConnection, io.netty.handler.codec.http2.Http2ConnectionHandler$1.<init>, io.netty.channel.ChannelFuture.addListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onError(io.netty.channel.ChannelHandlerContext arg0, boolean arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 53
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil.getEmbeddedHttp2Exception, io.netty.handler.codec.http2.Http2Exception.isStreamError, io.netty.handler.codec.http2.Http2ConnectionHandler.onStreamError, io.netty.handler.codec.http2.Http2Exception$CompositeStreamException.iterator, java.util.Iterator.hasNext и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isGracefulShutdownComplete() {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.connection, io.netty.handler.codec.http2.Http2Connection.numActiveStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void onConnectionError(io.netty.channel.ChannelHandlerContext arg0, boolean arg1, java.lang.Throwable arg2, io.netty.handler.codec.http2.Http2Exception arg3) {
        // Байткод инструкций: 43
        // Вызовы методов: java.lang.Throwable.getMessage, io.netty.handler.codec.http2.Http2Exception.<init>, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.http2.Http2ConnectionHandler.goAway, io.netty.handler.codec.http2.Http2Exception.shutdownHint
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR, io.netty.handler.codec.http2.Http2ConnectionHandler$5.$SwitchMap$io$netty$handler$codec$http2$Http2Exception$ShutdownHint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onStreamError(io.netty.channel.ChannelHandlerContext arg0, boolean arg1, java.lang.Throwable arg2, io.netty.handler.codec.http2.Http2Exception$StreamException arg3) {
        // Байткод инструкций: 97
        // Строковые константы: "Error DecodeSizeError"
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception$StreamException.streamId, io.netty.handler.codec.http2.Http2ConnectionHandler.connection, io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.Http2Exception$HeaderListSizeException.duringDecode, io.netty.handler.codec.http2.Http2Connection.isServer и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.encoder, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handleServerHeaderDecodeSizeError(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Stream arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.encoder, io.netty.handler.codec.http2.Http2Stream.id, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.http2.Http2ConnectionEncoder.writeHeaders
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.HEADERS_TOO_LARGE_HEADERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http2.Http2FrameWriter frameWriter() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.encoder, io.netty.handler.codec.http2.Http2ConnectionEncoder.frameWriter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelFuture resetUnknownStream(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.frameWriter, io.netty.handler.codec.http2.Http2FrameWriter.writeRstStream, io.netty.channel.ChannelFuture.isDone, io.netty.handler.codec.http2.Http2ConnectionHandler.closeConnectionOnError, io.netty.handler.codec.http2.Http2ConnectionHandler$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture resetStream(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.connection, io.netty.handler.codec.http2.Http2Connection.stream, io.netty.channel.ChannelPromise.unvoid, io.netty.handler.codec.http2.Http2ConnectionHandler.resetUnknownStream, io.netty.handler.codec.http2.Http2ConnectionHandler.resetStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.ChannelFuture resetStream(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Stream arg1, long arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 67
        // Вызовы методов: io.netty.channel.ChannelPromise.unvoid, io.netty.handler.codec.http2.Http2Stream.isResetSent, io.netty.channel.ChannelPromise.setSuccess, io.netty.handler.codec.http2.Http2Stream.state, io.netty.handler.codec.http2.Http2ConnectionHandler.connection и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2Stream$State.IDLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture goAway(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3, io.netty.channel.ChannelPromise arg4) {
        // Байткод инструкций: 101
        // Строковые константы: "Last stream identifier must no..."
        // Вызовы методов: io.netty.channel.ChannelPromise.unvoid, io.netty.handler.codec.http2.Http2ConnectionHandler.connection, io.netty.handler.codec.http2.Http2Connection.goAwaySent, io.netty.handler.codec.http2.Http2Connection.remote, io.netty.handler.codec.http2.Http2Connection$Endpoint.lastStreamKnownByPeer и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkCloseConnection(io.netty.channel.ChannelFuture arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "Close listener threw an unexpe..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.isGracefulShutdownComplete, io.netty.channel.ChannelFutureListener.operationComplete, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.closeListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.channel.ChannelFuture goAway(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Exception arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.error, io.netty.handler.codec.http2.Http2Error.code, io.netty.handler.codec.http2.Http2ConnectionHandler.connection, io.netty.handler.codec.http2.Http2Connection.remote, io.netty.handler.codec.http2.Http2Connection$Endpoint.lastStreamCreated
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.NO_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void processRstStreamWriteResult(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Stream arg1, io.netty.channel.ChannelFuture arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.handler.codec.http2.Http2ConnectionHandler.closeStream, io.netty.channel.ChannelFuture.cause, io.netty.handler.codec.http2.Http2ConnectionHandler.onConnectionError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void closeConnectionOnError(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelFuture arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.channel.ChannelFuture.cause, io.netty.handler.codec.http2.Http2ConnectionHandler.onConnectionError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.buffer.ByteBuf clientPrefaceString(io.netty.handler.codec.http2.Http2Connection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.isServer, io.netty.handler.codec.http2.Http2CodecUtil.connectionPrefaceBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void processGoAwayWriteResult(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3, io.netty.channel.ChannelFuture arg4) {
        // Байткод инструкций: 102
        // Строковые константы: "{} Sent GOAWAY: lastStreamId '...", "{} Sending GOAWAY failed: last..."
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.handler.codec.http2.Http2Error.code, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, io.netty.channel.ChannelHandlerContext.channel, java.lang.Integer.valueOf и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.NO_ERROR, io.netty.handler.codec.http2.Http2ConnectionHandler.logger, io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.http2.Http2ConnectionEncoder access$100(io.netty.handler.codec.http2.Http2ConnectionHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.encoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.buffer.ByteBuf access$200(io.netty.handler.codec.http2.Http2Connection arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.clientPrefaceString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder access$302(io.netty.handler.codec.http2.Http2ConnectionHandler arg0, io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.byteDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder access$300(io.netty.handler.codec.http2.Http2ConnectionHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.byteDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.buffer.ByteBuf access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.HTTP_1_X_BUF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2Settings access$600(io.netty.handler.codec.http2.Http2ConnectionHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.initialSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2ConnectionDecoder access$700(io.netty.handler.codec.http2.Http2ConnectionHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler.decoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$800(io.netty.handler.codec.http2.Http2ConnectionHandler arg0, io.netty.channel.ChannelFuture arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.checkCloseConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$900(io.netty.handler.codec.http2.Http2ConnectionHandler arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.channel.ChannelFuture arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.closeConnectionOnError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1000(io.netty.handler.codec.http2.Http2ConnectionHandler arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.handler.codec.http2.Http2Stream arg2, io.netty.channel.ChannelFuture arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.processRstStreamWriteResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void access$1100(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3, io.netty.channel.ChannelFuture arg4) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.processGoAwayWriteResult
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

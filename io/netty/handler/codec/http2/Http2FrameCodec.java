package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2FrameCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2FrameCodec extends io.netty.handler.codec.http2.Http2ConnectionHandler {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger LOG;
    private final io.netty.handler.codec.http2.Http2Connection$PropertyKey streamKey;
    private final io.netty.handler.codec.http2.Http2Connection$PropertyKey upgradeKey;
    private final java.lang.Integer initialFlowControlWindowSize;
    private io.netty.channel.ChannelHandlerContext ctx;
    private int numBufferedStreams;
    private io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream frameStreamToInitialize;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    Http2FrameCodec(io.netty.handler.codec.http2.Http2ConnectionEncoder arg0, io.netty.handler.codec.http2.Http2ConnectionDecoder arg1, io.netty.handler.codec.http2.Http2Settings arg2) {
        // Байткод инструкций: 46
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.<init>, io.netty.handler.codec.http2.Http2FrameCodec$FrameListener.<init>, io.netty.handler.codec.http2.Http2ConnectionDecoder.frameListener, io.netty.handler.codec.http2.Http2FrameCodec.connection, io.netty.handler.codec.http2.Http2FrameCodec$ConnectionListener.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.streamKey, io.netty.handler.codec.http2.Http2FrameCodec.upgradeKey, io.netty.handler.codec.http2.Http2FrameCodec.initialFlowControlWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream newStream() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void forEachActiveStream(io.netty.handler.codec.http2.Http2FrameStreamVisitor arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.handler.codec.http2.Http2FrameCodec.connection, io.netty.handler.codec.http2.Http2FrameCodec$1.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.$assertionsDisabled, io.netty.handler.codec.http2.Http2FrameCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.handlerAdded, io.netty.handler.codec.http2.Http2FrameCodec.handlerAdded0, io.netty.handler.codec.http2.Http2FrameCodec.connection, io.netty.handler.codec.http2.Http2Connection.isServer, io.netty.handler.codec.http2.Http2FrameCodec.tryExpandConnectionFlowControlWindow
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void tryExpandConnectionFlowControlWindow(io.netty.handler.codec.http2.Http2Connection arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.connectionStream, io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Connection$Endpoint.flowController, java.lang.Integer.intValue, io.netty.handler.codec.http2.Http2LocalFlowController.initialWindowSize
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.initialFlowControlWindowSize, io.netty.handler.codec.http2.Http2FrameCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void handlerAdded0(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void userEventTriggered(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 81
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.connection, io.netty.handler.codec.http2.Http2FrameCodec.tryExpandConnectionFlowControlWindow, io.netty.handler.codec.http.HttpServerUpgradeHandler$UpgradeEvent.retain, io.netty.handler.codec.http2.Http2FrameCodec.onUpgradeEvent, io.netty.handler.codec.http2.Http2Connection.stream и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionPrefaceAndSettingsFrameWrittenEvent.INSTANCE, io.netty.handler.codec.http2.Http2FrameCodec.streamKey, io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.STREAM_ID, io.netty.handler.codec.http2.Http2FrameCodec.upgradeKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 181
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.encoder, io.netty.handler.codec.http2.Http2DataFrame.stream, io.netty.handler.codec.http2.Http2FrameStream.id, io.netty.handler.codec.http2.Http2DataFrame.content, io.netty.handler.codec.http2.Http2DataFrame.padding и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void increaseInitialConnectionWindow(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.connection, io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Connection$Endpoint.flowController, io.netty.handler.codec.http2.Http2Connection.connectionStream, io.netty.handler.codec.http2.Http2LocalFlowController.incrementWindowSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean consumeBytes(int arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.connection, io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.Http2Stream.getProperty, java.lang.Boolean.equals, io.netty.handler.codec.http2.Http2Connection.local
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.upgradeKey, java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void writeGoAwayFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2GoAwayFrame arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 46
        // Строковые константы: "Last stream id must not be set..."
        // Числовые константы: 2, 2147483647, 2147483647
        // Вызовы методов: io.netty.handler.codec.http2.Http2GoAwayFrame.lastStreamId, io.netty.handler.codec.http2.Http2GoAwayFrame.release, java.lang.IllegalArgumentException.<init>, io.netty.handler.codec.http2.Http2FrameCodec.connection, io.netty.handler.codec.http2.Http2Connection.remote
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void writeHeadersFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2HeadersFrame arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 100
        // Вызовы методов: io.netty.handler.codec.http2.Http2HeadersFrame.stream, io.netty.handler.codec.http2.Http2FrameStream.id, io.netty.handler.codec.http2.Http2CodecUtil.isStreamIdValid, io.netty.handler.codec.http2.Http2FrameCodec.encoder, io.netty.handler.codec.http2.Http2HeadersFrame.headers и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.$assertionsDisabled, io.netty.handler.codec.http2.Http2FrameCodec.frameStreamToInitialize, io.netty.handler.codec.http2.Http2FrameCodec.numBufferedStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void notifyHeaderWritePromise(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.ChannelFuture.cause, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void onStreamActive0(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.connection, io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Stream.id, io.netty.handler.codec.http2.Http2Connection$Endpoint.isValidStreamId, io.netty.handler.codec.http2.Http2FrameCodec.newStream
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.streamKey, io.netty.handler.codec.http2.Http2FrameCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onConnectionError(io.netty.channel.ChannelHandlerContext arg0, boolean arg1, java.lang.Throwable arg2, io.netty.handler.codec.http2.Http2Exception arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireExceptionCaught, io.netty.handler.codec.http2.Http2ConnectionHandler.onConnectionError
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void onStreamError(io.netty.channel.ChannelHandlerContext arg0, boolean arg1, java.lang.Throwable arg2, io.netty.handler.codec.http2.Http2Exception$StreamException arg3) {
        // Байткод инструкций: 57
        // Строковые константы: "Stream exception thrown withou..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception$StreamException.streamId, io.netty.handler.codec.http2.Http2FrameCodec.connection, io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.Http2FrameCodec.onHttp2UnknownStreamError, io.netty.handler.codec.http2.Http2ConnectionHandler.onStreamError и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.streamKey, io.netty.handler.codec.http2.Http2FrameCodec.LOG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void onHttp2UnknownStreamError(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1, io.netty.handler.codec.http2.Http2Exception$StreamException arg2) {
        // Байткод инструкций: 8
        // Строковые константы: "Stream exception thrown for un..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception$StreamException.streamId, java.lang.Integer.valueOf, io.netty.util.internal.logging.InternalLogger.warn
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.LOG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final boolean isGracefulShutdownComplete() {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.isGracefulShutdownComplete
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.numBufferedStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void onUpgradeEvent(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpServerUpgradeHandler$UpgradeEvent arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireUserEventTriggered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void onHttp2StreamWritabilityChanged(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2FrameStream arg1, boolean arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameStreamEvent.writabilityChanged, io.netty.channel.ChannelHandlerContext.fireUserEventTriggered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void onHttp2StreamStateChanged(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2FrameStream arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameStreamEvent.stateChanged, io.netty.channel.ChannelHandlerContext.fireUserEventTriggered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void onHttp2Frame(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Frame arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireChannelRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void onHttp2FrameStreamException(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2FrameStreamException arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireExceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final boolean isWritable(io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.connection, io.netty.handler.codec.http2.Http2Connection.remote, io.netty.handler.codec.http2.Http2Connection$Endpoint.flowController, io.netty.handler.codec.http2.Http2RemoteFlowController.isWritable
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static io.netty.handler.codec.http2.Http2Connection$PropertyKey access$300(io.netty.handler.codec.http2.Http2FrameCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.streamKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelHandlerContext access$400(io.netty.handler.codec.http2.Http2FrameCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$610(io.netty.handler.codec.http2.Http2FrameCodec arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.numBufferedStreams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void access$700(io.netty.channel.ChannelFuture arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.notifyHeaderWritePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream access$800(io.netty.handler.codec.http2.Http2FrameCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.frameStreamToInitialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream access$802(io.netty.handler.codec.http2.Http2FrameCodec arg0, io.netty.handler.codec.http2.Http2FrameCodec$DefaultHttp2FrameStream arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.Http2FrameCodec.frameStreamToInitialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$900(io.netty.handler.codec.http2.Http2FrameCodec arg0, io.netty.handler.codec.http2.Http2Stream arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.onStreamActive0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2ConnectionDecoder$FrameReadListener.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DefaultHttp2ConnectionDecoder$FrameReadListener implements io.netty.handler.codec.http2.Http2FrameListener {

    // ========== ПОЛЯ ==========
    final io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder this$0;

    // ========== МЕТОДЫ ==========

    private DefaultHttp2ConnectionDecoder$FrameReadListener(io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int onDataRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 228
        // Строковые константы: "DATA", "Unhandled error on data stream...", "Stream %d in unexpected state:..." и еще 1
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$100, io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.flowController, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.shouldIgnoreHeadersOrDataFrame и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$1.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State, io.netty.handler.codec.http2.Http2Error.STREAM_CLOSED, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.onHeadersRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 207
        // Строковые константы: "HEADERS", "Stream %d received too many he...", "Stream %d in unexpected state:..." и еще 2
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$100, io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.Http2Connection.streamMayHaveExisted, io.netty.handler.codec.http2.Http2Connection.remote, io.netty.handler.codec.http2.Http2Connection$Endpoint.createStream и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0, io.netty.handler.codec.http2.Http2Stream$State.HALF_CLOSED_REMOTE, io.netty.handler.codec.http.HttpStatusClass.INFORMATIONAL, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$1.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPriorityRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, short arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$500, io.netty.handler.codec.http2.Http2ConnectionEncoder.flowController, io.netty.handler.codec.http2.Http2RemoteFlowController.updateDependencyTree, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$300, io.netty.handler.codec.http2.Http2FrameListener.onPriorityRead
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onRstStreamRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 49
        // Строковые константы: "RST_STREAM received for IDLE s..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$100, io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.verifyStreamMayHaveExisted, io.netty.handler.codec.http2.Http2Stream.state, io.netty.handler.codec.http2.Http2Stream$State.ordinal
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$1.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onSettingsAckRead(io.netty.channel.ChannelHandlerContext arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$500, io.netty.handler.codec.http2.Http2ConnectionEncoder.pollSentSettings, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.applyLocalSettings, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$300, io.netty.handler.codec.http2.Http2FrameListener.onSettingsAckRead
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void applyLocalSettings(io.netty.handler.codec.http2.Http2Settings arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 100
        // Строковые константы: "Server sending SETTINGS frame ..."
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.pushEnabled, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$600, io.netty.handler.codec.http2.Http2FrameReader.configuration, io.netty.handler.codec.http2.Http2FrameReader$Configuration.headersConfiguration, io.netty.handler.codec.http2.Http2FrameReader$Configuration.frameSizePolicy и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onSettingsRead(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Settings arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$500, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.http2.Http2ConnectionEncoder.writeSettingsAck, io.netty.handler.codec.http2.Http2ConnectionEncoder.remoteSettings, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$300
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPingRead(io.netty.channel.ChannelHandlerContext arg0, long arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$500, io.netty.channel.ChannelHandlerContext.newPromise, io.netty.handler.codec.http2.Http2ConnectionEncoder.writePing, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$300, io.netty.handler.codec.http2.Http2FrameListener.onPingRead
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPingAckRead(io.netty.channel.ChannelHandlerContext arg0, long arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$300, io.netty.handler.codec.http2.Http2FrameListener.onPingAckRead
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPushPromiseRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.handler.codec.http2.Http2Headers arg3, int arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 159
        // Строковые константы: "A client cannot push.", "PUSH_PROMISE", "Stream %d does not exist" и еще 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.connection, io.netty.handler.codec.http2.Http2Connection.isServer, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$100, io.netty.handler.codec.http2.Http2Connection.stream и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$1.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onGoAwayRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2, io.netty.buffer.ByteBuf arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.onGoAwayRead0
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onWindowUpdateRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$100, io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.Http2Stream.state, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.streamCreatedAfterGoAwaySent, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.verifyStreamMayHaveExisted
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0, io.netty.handler.codec.http2.Http2Stream$State.CLOSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onUnknownFrame(io.netty.channel.ChannelHandlerContext arg0, byte arg1, int arg2, io.netty.handler.codec.http2.Http2Flags arg3, io.netty.buffer.ByteBuf arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.onUnknownFrame0
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean shouldIgnoreHeadersOrDataFrame(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Stream arg2, java.lang.String arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 98
        // Строковые константы: "{} ignoring {} frame for strea...", "Received %s frame for an unkno...", "{} ignoring {} frame for strea..." и еще 2
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.streamCreatedAfterGoAwaySent, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$800, io.netty.channel.ChannelHandlerContext.channel, java.lang.Integer.valueOf, io.netty.util.internal.logging.InternalLogger.info и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.STREAM_CLOSED, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean streamCreatedAfterGoAwaySent(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$100, io.netty.handler.codec.http2.Http2Connection.remote, io.netty.handler.codec.http2.Http2Connection.goAwaySent, io.netty.handler.codec.http2.Http2Connection$Endpoint.isValidStreamId, io.netty.handler.codec.http2.Http2Connection$Endpoint.lastStreamKnownByPeer
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void verifyStreamMayHaveExisted(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 19
        // Строковые константы: "Stream %d does not exist"
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder.access$100, io.netty.handler.codec.http2.Http2Connection.streamMayHaveExisted, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.this$0, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    DefaultHttp2ConnectionDecoder$FrameReadListener(io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder arg0, io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2ConnectionDecoder$FrameReadListener.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/InboundHttp2ToHttpAdapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class InboundHttp2ToHttpAdapter extends io.netty.handler.codec.http2.Http2EventAdapter {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter$ImmediateSendDetector DEFAULT_SEND_DETECTOR;
    private final int maxContentLength;
    private final io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter$ImmediateSendDetector sendDetector;
    private final io.netty.handler.codec.http2.Http2Connection$PropertyKey messageKey;
    private final boolean propagateSettings;
    protected final io.netty.handler.codec.http2.Http2Connection connection;
    protected final boolean validateHttpHeaders;

    // ========== МЕТОДЫ ==========

    protected InboundHttp2ToHttpAdapter(io.netty.handler.codec.http2.Http2Connection arg0, int arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 43
        // Строковые константы: "connection", "maxContentLength: ", " (expected: > 0)"
        // Вызовы методов: io.netty.handler.codec.http2.Http2EventAdapter.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.connection, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.maxContentLength, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.validateHttpHeaders, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.propagateSettings, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.DEFAULT_SEND_DETECTOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void removeMessage(io.netty.handler.codec.http2.Http2Stream arg0, boolean arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.removeProperty, io.netty.handler.codec.http.FullHttpMessage.release
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.messageKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final io.netty.handler.codec.http.FullHttpMessage getMessage(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.getProperty
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.messageKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void putMessage(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.handler.codec.http.FullHttpMessage arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.setProperty, io.netty.handler.codec.http.FullHttpMessage.release
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.messageKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onStreamRemoved(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.removeMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void fireChannelRead(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.FullHttpMessage arg1, boolean arg2, io.netty.handler.codec.http2.Http2Stream arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.removeMessage, io.netty.handler.codec.http.FullHttpMessage.content, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http.HttpUtil.setContentLength, io.netty.channel.ChannelHandlerContext.fireChannelRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http.FullHttpMessage newMessage(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.handler.codec.http2.Http2Headers arg1, boolean arg2, io.netty.buffer.ByteBufAllocator arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.isServer, io.netty.handler.codec.http2.Http2Stream.id, io.netty.handler.codec.http2.HttpConversionUtil.toFullHttpRequest, io.netty.handler.codec.http2.HttpConversionUtil.toFullHttpResponse
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.FullHttpMessage processHeadersBegin(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Stream arg1, io.netty.handler.codec.http2.Http2Headers arg2, boolean arg3, boolean arg4, boolean arg5) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 63
        // Вызовы методов: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.getMessage, io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.newMessage, io.netty.handler.codec.http2.Http2Stream.id, io.netty.handler.codec.http2.HttpConversionUtil.addHttp2ToHttpHeaders и другие...
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.validateHttpHeaders, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.sendDetector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void processHeadersEnd(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Stream arg1, io.netty.handler.codec.http.FullHttpMessage arg2, boolean arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.getMessage, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.fireChannelRead, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.putMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int onDataRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 74
        // Строковые константы: "Data Frame received for unknow...", "Content length exceeded max of..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.getMessage, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.handler.codec.http.FullHttpMessage.content и другие...
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.connection, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.maxContentLength, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.processHeadersBegin, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.processHeadersEnd
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 41
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.processHeadersBegin, io.netty.handler.codec.http.FullHttpMessage.headers, io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.text, io.netty.handler.codec.http.HttpHeaders.setInt
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.connection, io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.STREAM_DEPENDENCY_ID, io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.STREAM_WEIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onRstStreamRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, long arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 27
        // Строковые константы: "HTTP/2 to HTTP layer caught st..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.getMessage, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.onRstStreamRead, io.netty.handler.codec.http2.Http2Error.valueOf, io.netty.handler.codec.http2.Http2Exception.streamError
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onPushPromiseRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, int arg2, io.netty.handler.codec.http2.Http2Headers arg3, int arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 58
        // Строковые константы: "Push Promise Frame received fo..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.Http2Headers.status, io.netty.handler.codec.http.HttpResponseStatus.codeAsText, io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.processHeadersBegin, java.lang.Integer.valueOf и другие...
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.connection, io.netty.handler.codec.http.HttpResponseStatus.OK, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.STREAM_PROMISE_ID, io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.STREAM_WEIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onSettingsRead(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Settings arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireChannelRead
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.propagateSettings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void onRstStreamRead(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.handler.codec.http.FullHttpMessage arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter.removeMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

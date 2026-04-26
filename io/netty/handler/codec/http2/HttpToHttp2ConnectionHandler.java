package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HttpToHttp2ConnectionHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpToHttp2ConnectionHandler extends io.netty.handler.codec.http2.Http2ConnectionHandler {

    // ========== ПОЛЯ ==========
    private final boolean validateHeaders;
    private int currentStreamId;

    // ========== МЕТОДЫ ==========

    protected HttpToHttp2ConnectionHandler(io.netty.handler.codec.http2.Http2ConnectionDecoder arg0, io.netty.handler.codec.http2.Http2ConnectionEncoder arg1, io.netty.handler.codec.http2.Http2Settings arg2, boolean arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HttpToHttp2ConnectionHandler.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int getStreamId(io.netty.handler.codec.http.HttpHeaders arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.text, io.netty.handler.codec.http2.HttpToHttp2ConnectionHandler.connection, io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Connection$Endpoint.incrementAndGetNextStreamId, io.netty.handler.codec.http.HttpHeaders.getInt
        // Доступ к полям: io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.STREAM_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 189
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.write, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.ChannelHandlerContext.executor, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.<init>, io.netty.handler.codec.http2.HttpToHttp2ConnectionHandler.encoder и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HttpToHttp2ConnectionHandler.currentStreamId, io.netty.handler.codec.http2.HttpToHttp2ConnectionHandler.validateHeaders, io.netty.handler.codec.http.EmptyHttpHeaders.INSTANCE, io.netty.handler.codec.http2.EmptyHttp2Headers.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void writeHeaders(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2ConnectionEncoder arg1, int arg2, io.netty.handler.codec.http.HttpHeaders arg3, io.netty.handler.codec.http2.Http2Headers arg4, boolean arg5, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator arg6) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.text, io.netty.handler.codec.http.HttpHeaders.getInt, io.netty.handler.codec.http.HttpHeaders.getShort, io.netty.handler.codec.http2.Http2CodecUtil$SimpleChannelPromiseAggregator.newPromise, io.netty.handler.codec.http2.Http2ConnectionEncoder.writeHeaders
        // Доступ к полям: io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.STREAM_DEPENDENCY_ID, io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.STREAM_WEIGHT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

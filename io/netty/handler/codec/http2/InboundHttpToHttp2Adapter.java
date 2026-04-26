package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/InboundHttpToHttp2Adapter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class InboundHttpToHttp2Adapter extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2Connection connection;
    private final io.netty.handler.codec.http2.Http2FrameListener listener;

    // ========== МЕТОДЫ ==========

    public InboundHttpToHttp2Adapter(io.netty.handler.codec.http2.Http2Connection arg0, io.netty.handler.codec.http2.Http2FrameListener arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttpToHttp2Adapter.connection, io.netty.handler.codec.http2.InboundHttpToHttp2Adapter.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int getStreamId(io.netty.handler.codec.http2.Http2Connection arg0, io.netty.handler.codec.http.HttpHeaders arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.text, io.netty.handler.codec.http2.Http2Connection.remote, io.netty.handler.codec.http2.Http2Connection$Endpoint.incrementAndGetNextStreamId, io.netty.handler.codec.http.HttpHeaders.getInt
        // Доступ к полям: io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.STREAM_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.InboundHttpToHttp2Adapter.handle, io.netty.channel.ChannelInboundHandlerAdapter.channelRead
        // Доступ к полям: io.netty.handler.codec.http2.InboundHttpToHttp2Adapter.connection, io.netty.handler.codec.http2.InboundHttpToHttp2Adapter.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void handle(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Connection arg1, io.netty.handler.codec.http2.Http2FrameListener arg2, io.netty.handler.codec.http.FullHttpMessage arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 111
        // Вызовы методов: io.netty.handler.codec.http.FullHttpMessage.headers, io.netty.handler.codec.http2.InboundHttpToHttp2Adapter.getStreamId, io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.Http2Connection.remote, io.netty.handler.codec.http2.Http2Connection$Endpoint.createStream и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.SCHEME, io.netty.handler.codec.http.HttpScheme.HTTP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

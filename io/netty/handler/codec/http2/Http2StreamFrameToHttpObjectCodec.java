package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2StreamFrameToHttpObjectCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2StreamFrameToHttpObjectCodec extends io.netty.handler.codec.MessageToMessageCodec {

    // ========== ПОЛЯ ==========
    private final boolean isServer;
    private final boolean validateHeaders;
    private io.netty.handler.codec.http.HttpScheme scheme;

    // ========== МЕТОДЫ ==========

    public Http2StreamFrameToHttpObjectCodec(boolean arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.MessageToMessageCodec.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.isServer, io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.validateHeaders, io.netty.handler.codec.http.HttpScheme.HTTP, io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.scheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2StreamFrameToHttpObjectCodec(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptInboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2StreamFrame arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 142
        // Вызовы методов: io.netty.handler.codec.http2.Http2HeadersFrame.headers, io.netty.handler.codec.http2.Http2HeadersFrame.stream, io.netty.handler.codec.http2.Http2FrameStream.id, io.netty.handler.codec.http2.Http2Headers.status, io.netty.handler.codec.http.HttpResponseStatus.codeAsText и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.CONTINUE, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.validateHeaders, io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http.HttpHeaderNames.TRANSFER_ENCODING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeLastContent(io.netty.handler.codec.http.LastHttpContent arg0, java.util.List arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: io.netty.handler.codec.http.LastHttpContent.trailingHeaders, io.netty.handler.codec.http.HttpHeaders.isEmpty, io.netty.handler.codec.http.LastHttpContent.content, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.retain и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpObject arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 112
        // Строковые константы: " must be a FullHttpResponse"
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.equals, io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.toHttp2Headers, io.netty.handler.codec.http2.DefaultHttp2HeadersFrame.<init>, java.util.List.add и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.CONTINUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.http2.Http2Headers toHttp2Headers(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.text, io.netty.handler.codec.http.HttpScheme.name, io.netty.handler.codec.http.HttpHeaders.set, io.netty.handler.codec.http2.HttpConversionUtil.toHttp2Headers
        // Доступ к полям: io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.SCHEME, io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.scheme, io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http.HttpMessage newMessage(int arg0, io.netty.handler.codec.http2.Http2Headers arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.HttpConversionUtil.toHttpRequest, io.netty.handler.codec.http2.HttpConversionUtil.toHttpResponse
        // Доступ к полям: io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.isServer, io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http.FullHttpMessage newFullMessage(int arg0, io.netty.handler.codec.http2.Http2Headers arg1, io.netty.buffer.ByteBufAllocator arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http2.HttpConversionUtil.toFullHttpRequest, io.netty.handler.codec.http2.HttpConversionUtil.toFullHttpResponse
        // Доступ к полям: io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.isServer, io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.MessageToMessageCodec.handlerAdded, io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.isSsl
        // Доступ к полям: io.netty.handler.codec.http.HttpScheme.HTTPS, io.netty.handler.codec.http.HttpScheme.HTTP, io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.scheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isSsl(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.parent, io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.Http2StreamFrameToHttpObjectCodec.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

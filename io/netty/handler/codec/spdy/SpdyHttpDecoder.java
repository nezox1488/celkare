package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHttpDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SpdyHttpDecoder extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final boolean validateHeaders;
    private final int spdyVersion;
    private final int maxContentLength;
    private final java.util.Map messageMap;

    // ========== МЕТОДЫ ==========

    public SpdyHttpDecoder(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.HashMap.<init>, io.netty.handler.codec.spdy.SpdyHttpDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SpdyHttpDecoder(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.HashMap.<init>, io.netty.handler.codec.spdy.SpdyHttpDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SpdyHttpDecoder(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1, java.util.Map arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHttpDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected SpdyHttpDecoder(io.netty.handler.codec.spdy.SpdyVersion arg0, int arg1, java.util.Map arg2, boolean arg3) {
        // Байткод инструкций: 39
        // Строковые константы: "version", "maxContentLength must be a pos..."
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHttpDecoder.spdyVersion, io.netty.handler.codec.spdy.SpdyHttpDecoder.maxContentLength, io.netty.handler.codec.spdy.SpdyHttpDecoder.messageMap, io.netty.handler.codec.spdy.SpdyHttpDecoder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHttpDecoder.messageMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http.FullHttpMessage putMessage(int arg0, io.netty.handler.codec.http.FullHttpMessage arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.put
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHttpDecoder.messageMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.FullHttpMessage getMessage(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.get
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHttpDecoder.messageMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.FullHttpMessage removeMessage(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.remove
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHttpDecoder.messageMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.spdy.SpdyFrame arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 488
        // Строковые константы: "HTTP content length exceeded ", " bytes."
        // Вызовы методов: io.netty.handler.codec.spdy.SpdySynStreamFrame.streamId, io.netty.handler.codec.spdy.SpdyCodecUtil.isServerId, io.netty.handler.codec.spdy.SpdySynStreamFrame.associatedStreamId, io.netty.handler.codec.spdy.DefaultSpdyRstStreamFrame.<init>, io.netty.channel.ChannelHandlerContext.writeAndFlush и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyStreamStatus.INVALID_STREAM, io.netty.handler.codec.spdy.SpdyStreamStatus.PROTOCOL_ERROR, io.netty.handler.codec.spdy.SpdyStreamStatus.INTERNAL_ERROR, io.netty.handler.codec.spdy.SpdyHttpHeaders$Names.STREAM_ID, io.netty.handler.codec.spdy.SpdyHttpHeaders$Names.ASSOCIATED_TO_STREAM_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.handler.codec.http.FullHttpRequest createHttpRequest(io.netty.handler.codec.spdy.SpdyHeadersFrame arg0, io.netty.buffer.ByteBufAllocator arg1) throws java.lang.Exception {
        // Байткод инструкций: 117
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeadersFrame.headers, io.netty.handler.codec.spdy.SpdyHeaders.getAsString, io.netty.handler.codec.http.HttpMethod.valueOf, io.netty.handler.codec.http.HttpVersion.valueOf, io.netty.handler.codec.spdy.SpdyHeaders.remove и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaders$HttpNames.METHOD, io.netty.handler.codec.spdy.SpdyHeaders$HttpNames.PATH, io.netty.handler.codec.spdy.SpdyHeaders$HttpNames.VERSION, io.netty.handler.codec.spdy.SpdyHeaders$HttpNames.SCHEME, io.netty.handler.codec.spdy.SpdyHeaders$HttpNames.HOST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.http.FullHttpResponse createHttpResponse(io.netty.handler.codec.spdy.SpdyHeadersFrame arg0, io.netty.buffer.ByteBufAllocator arg1, boolean arg2) throws java.lang.Exception {
        // Байткод инструкций: 96
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHeadersFrame.headers, io.netty.handler.codec.spdy.SpdyHeaders.get, io.netty.handler.codec.http.HttpResponseStatus.parseLine, io.netty.handler.codec.spdy.SpdyHeaders.getAsString, io.netty.handler.codec.http.HttpVersion.valueOf и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHeaders$HttpNames.STATUS, io.netty.handler.codec.spdy.SpdyHeaders$HttpNames.VERSION, io.netty.handler.codec.http.HttpHeaderNames.TRANSFER_ENCODING, io.netty.handler.codec.http.HttpHeaderNames.TRAILER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHttpDecoder.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

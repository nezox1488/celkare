package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHttpEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SpdyHttpEncoder extends io.netty.handler.codec.MessageToMessageEncoder {

    // ========== ПОЛЯ ==========
    private int currentStreamId;
    private final boolean validateHeaders;
    private final boolean headersToLowerCase;

    // ========== МЕТОДЫ ==========

    public SpdyHttpEncoder(io.netty.handler.codec.spdy.SpdyVersion arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHttpEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SpdyHttpEncoder(io.netty.handler.codec.spdy.SpdyVersion arg0, boolean arg1, boolean arg2) {
        // Байткод инструкций: 17
        // Строковые константы: "version"
        // Вызовы методов: io.netty.handler.codec.MessageToMessageEncoder.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHttpEncoder.headersToLowerCase, io.netty.handler.codec.spdy.SpdyHttpEncoder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpObject arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 173
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHttpEncoder.createSynStreamFrame, java.util.List.add, io.netty.handler.codec.spdy.SpdySynStreamFrame.isLast, io.netty.handler.codec.spdy.SpdySynStreamFrame.isUnidirectional, io.netty.handler.codec.spdy.SpdyHttpEncoder.createHeadersFrame и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHttpEncoder.currentStreamId, io.netty.handler.codec.spdy.SpdyHttpEncoder.validateHeaders, io.netty.handler.codec.spdy.SpdyHttpEncoder.headersToLowerCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.spdy.SpdySynStreamFrame createSynStreamFrame(io.netty.handler.codec.http.HttpRequest arg0) throws java.lang.Exception {
        // Байткод инструкций: 164
        // Строковые константы: "Keep-Alive", "Proxy-Connection", "https"
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.getInt, java.lang.Integer.intValue, io.netty.handler.codec.http.HttpHeaders.get, io.netty.handler.codec.http.HttpHeaders.remove и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHttpHeaders$Names.STREAM_ID, io.netty.handler.codec.spdy.SpdyHttpHeaders$Names.ASSOCIATED_TO_STREAM_ID, io.netty.handler.codec.spdy.SpdyHttpHeaders$Names.PRIORITY, io.netty.handler.codec.spdy.SpdyHttpHeaders$Names.SCHEME, io.netty.handler.codec.http.HttpHeaderNames.CONNECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.spdy.SpdyHeadersFrame createHeadersFrame(io.netty.handler.codec.http.HttpResponse arg0) throws java.lang.Exception {
        // Байткод инструкций: 110
        // Строковые константы: "Keep-Alive", "Proxy-Connection"
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.getInt, java.lang.Integer.intValue, io.netty.handler.codec.http.HttpHeaders.remove, io.netty.handler.codec.spdy.SpdyCodecUtil.isServerId и другие...
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHttpHeaders$Names.STREAM_ID, io.netty.handler.codec.http.HttpHeaderNames.CONNECTION, io.netty.handler.codec.http.HttpHeaderNames.TRANSFER_ENCODING, io.netty.handler.codec.spdy.SpdyHttpEncoder.validateHeaders, io.netty.handler.codec.spdy.SpdyHeaders$HttpNames.STATUS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isLast(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http.FullHttpMessage.trailingHeaders, io.netty.handler.codec.http.HttpHeaders.isEmpty, io.netty.handler.codec.http.FullHttpMessage.content, io.netty.buffer.ByteBuf.isReadable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHttpEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

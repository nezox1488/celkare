package io.netty.handler.codec.spdy;

// Декомпилировано с демаппингом из: io/netty/handler/codec/spdy/SpdyHttpResponseStreamIdHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SpdyHttpResponseStreamIdHandler extends io.netty.handler.codec.MessageToMessageCodec {

    // ========== ПОЛЯ ==========
    private static final java.lang.Integer NO_ID;
    private final java.util.Queue ids;

    // ========== МЕТОДЫ ==========

    public SpdyHttpResponseStreamIdHandler() {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.MessageToMessageCodec.<init>, java.util.LinkedList.<init>
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHttpResponseStreamIdHandler.ids
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptInboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpMessage arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Queue.poll, java.lang.Integer.intValue, io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.contains, io.netty.handler.codec.http.HttpHeaders.setInt
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHttpResponseStreamIdHandler.ids, io.netty.handler.codec.spdy.SpdyHttpResponseStreamIdHandler.NO_ID, io.netty.handler.codec.spdy.SpdyHttpHeaders$Names.STREAM_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 48
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.contains, java.util.Queue.add, io.netty.handler.codec.http.HttpHeaders.getInt, io.netty.handler.codec.spdy.SpdyRstStreamFrame.streamId
        // Доступ к полям: io.netty.handler.codec.spdy.SpdyHttpHeaders$Names.STREAM_ID, io.netty.handler.codec.spdy.SpdyHttpResponseStreamIdHandler.ids, io.netty.handler.codec.spdy.SpdyHttpResponseStreamIdHandler.NO_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void encode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.spdy.SpdyHttpResponseStreamIdHandler.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

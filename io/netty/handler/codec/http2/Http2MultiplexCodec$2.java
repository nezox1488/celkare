package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2MultiplexCodec$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class Http2MultiplexCodec$2 implements io.netty.handler.codec.http2.Http2FrameStreamVisitor {

    // ========== ПОЛЯ ==========
    final io.netty.handler.codec.http2.Http2GoAwayFrame val$goAwayFrame;
    final io.netty.handler.codec.http2.Http2MultiplexCodec this$0;

    // ========== МЕТОДЫ ==========

    Http2MultiplexCodec$2(io.netty.handler.codec.http2.Http2MultiplexCodec arg0, io.netty.handler.codec.http2.Http2GoAwayFrame arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$2.this$0, io.netty.handler.codec.http2.Http2MultiplexCodec$2.val$goAwayFrame
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean visit(io.netty.handler.codec.http2.Http2FrameStream arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameStream.id, io.netty.handler.codec.http2.Http2GoAwayFrame.lastStreamId, io.netty.handler.codec.http2.Http2MultiplexCodec.connection, io.netty.handler.codec.http2.Http2Connection.local, io.netty.handler.codec.http2.Http2Connection$Endpoint.isValidStreamId
        // Доступ к полям: io.netty.handler.codec.http2.Http2MultiplexCodec$Http2MultiplexCodecStream.channel, io.netty.handler.codec.http2.Http2MultiplexCodec$2.val$goAwayFrame, io.netty.handler.codec.http2.Http2MultiplexCodec$2.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

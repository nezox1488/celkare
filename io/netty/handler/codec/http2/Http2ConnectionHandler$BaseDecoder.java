package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2ConnectionHandler$BaseDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class Http2ConnectionHandler$BaseDecoder {

    // ========== ПОЛЯ ==========
    final io.netty.handler.codec.http2.Http2ConnectionHandler this$0;

    // ========== МЕТОДЫ ==========

    private Http2ConnectionHandler$BaseDecoder(io.netty.handler.codec.http2.Http2ConnectionHandler arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception;

    public void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelActive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.encoder, io.netty.handler.codec.http2.Http2ConnectionEncoder.close, io.netty.handler.codec.http2.Http2ConnectionHandler.decoder, io.netty.handler.codec.http2.Http2ConnectionDecoder.close, io.netty.handler.codec.http2.Http2ConnectionHandler.connection
        // Доступ к полям: io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean prefaceSent() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    Http2ConnectionHandler$BaseDecoder(io.netty.handler.codec.http2.Http2ConnectionHandler arg0, io.netty.handler.codec.http2.Http2ConnectionHandler$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler$BaseDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketProtocolHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

abstract class WebSocketProtocolHandler extends io.netty.handler.codec.MessageToMessageDecoder {

    // ========== МЕТОДЫ ==========

    WebSocketProtocolHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.MessageToMessageDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.websocketx.WebSocketFrame arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketFrame.content, io.netty.buffer.ByteBuf.retain, io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http.websocketx.PongWebSocketFrame.<init>, io.netty.channel.Channel.writeAndFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireExceptionCaught, io.netty.channel.ChannelHandlerContext.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketProtocolHandler.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

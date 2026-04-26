package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketClientProtocolHandshakeHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class WebSocketClientProtocolHandshakeHandler extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker handshaker;

    // ========== МЕТОДЫ ==========

    WebSocketClientProtocolHandshakeHandler(io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandshakeHandler.handshaker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelActive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.channelActive, io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.handshake, io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandshakeHandler$1.<init>, io.netty.channel.ChannelFuture.addListener
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandshakeHandler.handshaker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 51
        // Строковые константы: "WebSocketClientHandshaker shou..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.fireChannelRead, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.isHandshakeComplete, io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.finishHandshake, io.netty.channel.ChannelHandlerContext.fireUserEventTriggered и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandshakeHandler.handshaker, io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandler$ClientHandshakeStateEvent.HANDSHAKE_COMPLETE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

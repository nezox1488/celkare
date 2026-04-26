package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketServerProtocolHandshakeHandler$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class WebSocketServerProtocolHandshakeHandler$1 implements io.netty.channel.ChannelFutureListener {

    // ========== ПОЛЯ ==========
    final io.netty.channel.ChannelHandlerContext val$ctx;
    final io.netty.handler.codec.http.FullHttpRequest val$req;
    final io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker val$handshaker;
    final io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler this$0;

    // ========== МЕТОДЫ ==========

    WebSocketServerProtocolHandshakeHandler$1(io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler arg0, io.netty.channel.ChannelHandlerContext arg1, io.netty.handler.codec.http.FullHttpRequest arg2, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler$1.this$0, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler$1.val$ctx, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler$1.val$req, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler$1.val$handshaker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.channel.ChannelFuture arg0) throws java.lang.Exception {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.channel.ChannelFuture.isSuccess, io.netty.channel.ChannelFuture.cause, io.netty.channel.ChannelHandlerContext.fireExceptionCaught, io.netty.channel.ChannelHandlerContext.fireUserEventTriggered, io.netty.handler.codec.http.FullHttpRequest.uri
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler$1.val$ctx, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler$ServerHandshakeStateEvent.HANDSHAKE_COMPLETE, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler$1.val$req, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler$1.val$handshaker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler$1.operationComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

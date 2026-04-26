package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketServerHandshaker$2.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class WebSocketServerHandshaker$2 extends io.netty.channel.SimpleChannelInboundHandler {

    // ========== ПОЛЯ ==========
    final io.netty.channel.Channel val$channel;
    final io.netty.handler.codec.http.HttpHeaders val$responseHeaders;
    final io.netty.channel.ChannelPromise val$promise;
    final io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker this$0;

    // ========== МЕТОДЫ ==========

    WebSocketServerHandshaker$2(io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker arg0, io.netty.channel.Channel arg1, io.netty.handler.codec.http.HttpHeaders arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.SimpleChannelInboundHandler.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker$2.this$0, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker$2.val$channel, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker$2.val$responseHeaders, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker$2.val$promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void channelRead0(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.FullHttpRequest arg1) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.handshake
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker$2.this$0, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker$2.val$channel, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker$2.val$responseHeaders, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker$2.val$promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove, io.netty.channel.ChannelPromise.tryFailure, io.netty.channel.ChannelHandlerContext.fireExceptionCaught
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker$2.val$promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.access$000, io.netty.channel.ChannelPromise.tryFailure, io.netty.channel.ChannelHandlerContext.fireChannelInactive
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker$2.val$promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void channelRead0(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker$2.channelRead0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

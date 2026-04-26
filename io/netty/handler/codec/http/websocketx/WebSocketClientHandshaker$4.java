package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker$4.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class WebSocketClientHandshaker$4 extends io.netty.channel.SimpleChannelInboundHandler {

    // ========== ПОЛЯ ==========
    final io.netty.channel.Channel val$channel;
    final io.netty.channel.ChannelPromise val$promise;
    final io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker this$0;

    // ========== МЕТОДЫ ==========

    WebSocketClientHandshaker$4(io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker arg0, io.netty.channel.Channel arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.channel.SimpleChannelInboundHandler.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$4.this$0, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$4.val$channel, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$4.val$promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void channelRead0(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.FullHttpResponse arg1) throws java.lang.Exception {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.finishHandshake, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$4.this$0, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$4.val$channel, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$4.val$promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove, io.netty.channel.ChannelPromise.setFailure
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$4.val$promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.access$000, io.netty.channel.ChannelPromise.tryFailure, io.netty.channel.ChannelHandlerContext.fireChannelInactive
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$4.val$promise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void channelRead0(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker$4.channelRead0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

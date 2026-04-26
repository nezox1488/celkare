package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketServerProtocolHandshakeHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class WebSocketServerProtocolHandshakeHandler extends io.netty.channel.ChannelInboundHandlerAdapter {

    // ========== ПОЛЯ ==========
    private final java.lang.String websocketPath;
    private final java.lang.String subprotocols;
    private final boolean allowExtensions;
    private final int maxFramePayloadSize;
    private final boolean allowMaskMismatch;
    private final boolean checkStartsWith;

    // ========== МЕТОДЫ ==========

    WebSocketServerProtocolHandshakeHandler(java.lang.String arg0, java.lang.String arg1, boolean arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    WebSocketServerProtocolHandshakeHandler(java.lang.String arg0, java.lang.String arg1, boolean arg2, int arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.ChannelInboundHandlerAdapter.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.websocketPath, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.subprotocols, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.allowExtensions, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.maxFramePayloadSize, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.allowMaskMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 103
        // Строковые константы: "WS403Responder"
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.isNotWebSocketPath, io.netty.channel.ChannelHandlerContext.fireChannelRead, io.netty.handler.codec.http.FullHttpRequest.method, io.netty.handler.codec.http.DefaultFullHttpResponse.<init>, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.sendHttpResponse и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpMethod.GET, io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http.HttpResponseStatus.FORBIDDEN, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.websocketPath, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.subprotocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isNotWebSocketPath(io.netty.handler.codec.http.FullHttpRequest arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http.FullHttpRequest.uri, java.lang.String.startsWith, java.lang.String.equals
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.checkStartsWith, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.websocketPath
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void sendHttpResponse(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpRequest arg1, io.netty.handler.codec.http.HttpResponse arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.writeAndFlush, io.netty.handler.codec.http.HttpUtil.isKeepAlive, io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.code
        // Доступ к полям: io.netty.channel.ChannelFutureListener.CLOSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String getWebSocketLocation(io.netty.channel.ChannelPipeline arg0, io.netty.handler.codec.http.HttpRequest arg1, java.lang.String arg2) {
        // Байткод инструкций: 27
        // Строковые константы: "ws", "wss", "://"
        // Вызовы методов: io.netty.channel.ChannelPipeline.get, io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.get, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.HOST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

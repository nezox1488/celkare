package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketServerHandshakerFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocketServerHandshakerFactory {

    // ========== ПОЛЯ ==========
    private final java.lang.String webSocketURL;
    private final java.lang.String subprotocols;
    private final boolean allowExtensions;
    private final int maxFramePayloadLength;
    private final boolean allowMaskMismatch;

    // ========== МЕТОДЫ ==========

    public WebSocketServerHandshakerFactory(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 65536
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketServerHandshakerFactory(java.lang.String arg0, java.lang.String arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketServerHandshakerFactory(java.lang.String arg0, java.lang.String arg1, boolean arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory.webSocketURL, io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory.subprotocols, io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory.allowExtensions, io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory.maxFramePayloadLength, io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory.allowMaskMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker newHandshaker(io.netty.handler.codec.http.HttpRequest arg0) {
        // Байткод инструкций: 80
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.get, io.netty.handler.codec.http.websocketx.WebSocketVersion.toHttpHeaderValue, java.lang.Object.equals, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker13.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_VERSION, io.netty.handler.codec.http.websocketx.WebSocketVersion.V13, io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory.webSocketURL, io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory.subprotocols, io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory.allowExtensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void sendUnsupportedWebSocketVersionResponse(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory.sendUnsupportedVersionResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.channel.ChannelFuture sendUnsupportedVersionResponse(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.Channel.newPromise, io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory.sendUnsupportedVersionResponse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.channel.ChannelFuture sendUnsupportedVersionResponse(io.netty.channel.Channel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpResponse.<init>, io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.websocketx.WebSocketVersion.toHttpHeaderValue, io.netty.handler.codec.http.HttpHeaders.set, io.netty.handler.codec.http.HttpUtil.setContentLength
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http.HttpResponseStatus.UPGRADE_REQUIRED, io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_VERSION, io.netty.handler.codec.http.websocketx.WebSocketVersion.V13
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

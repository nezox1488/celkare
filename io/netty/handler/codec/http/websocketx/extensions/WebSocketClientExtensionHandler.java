package io.netty.handler.codec.http.websocketx.extensions;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/WebSocketClientExtensionHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocketClientExtensionHandler extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private final java.util.List extensionHandshakers;

    // ========== МЕТОДЫ ==========

    public WebSocketClientExtensionHandler(io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandshaker[] arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "extensionHandshakers", "extensionHandshakers must cont..."
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, java.lang.NullPointerException.<init>, java.lang.IllegalArgumentException.<init>, java.util.Arrays.asList
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandler.extensionHandshakers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 53
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionUtil.isWebsocketUpgrade, io.netty.handler.codec.http.HttpHeaders.getAsString, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS, io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandler.extensionHandshakers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 147
        // Строковые константы: "invalid WebSocket Extension ha..."
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionUtil.isWebsocketUpgrade, io.netty.handler.codec.http.HttpHeaders.getAsString, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionUtil.extractExtensions, java.util.List.size и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS, io.netty.handler.codec.http.websocketx.extensions.WebSocketClientExtensionHandler.extensionHandshakers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

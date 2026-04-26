package io.netty.handler.codec.http.websocketx.extensions;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/extensions/WebSocketServerExtensionHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocketServerExtensionHandler extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private final java.util.List extensionHandshakers;
    private java.util.List validExtensions;

    // ========== МЕТОДЫ ==========

    public WebSocketServerExtensionHandler(io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtensionHandshaker[] arg0) {
        // Байткод инструкций: 24
        // Строковые константы: "extensionHandshakers", "extensionHandshakers must cont..."
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, java.lang.NullPointerException.<init>, java.lang.IllegalArgumentException.<init>, java.util.Arrays.asList
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtensionHandler.extensionHandshakers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 90
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionUtil.isWebsocketUpgrade, io.netty.handler.codec.http.HttpHeaders.getAsString, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionUtil.extractExtensions, java.util.List.iterator и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS, io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtensionHandler.extensionHandshakers, io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtensionHandler.validExtensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 66
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.websocketx.extensions.WebSocketExtensionUtil.isWebsocketUpgrade, io.netty.handler.codec.http.HttpHeaders.getAsString, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtensionHandler.validExtensions, io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_EXTENSIONS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.List access$000(io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtensionHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.extensions.WebSocketServerExtensionHandler.validExtensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

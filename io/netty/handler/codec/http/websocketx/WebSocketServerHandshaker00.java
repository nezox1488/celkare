package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketServerHandshaker00.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocketServerHandshaker00 extends io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker {

    // ========== ПОЛЯ ==========
    private static final java.util.regex.Pattern BEGINNING_DIGIT;
    private static final java.util.regex.Pattern BEGINNING_SPACE;

    // ========== МЕТОДЫ ==========

    public WebSocketServerHandshaker00(java.lang.String arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketVersion.V00
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http.FullHttpResponse newHandshakeResponse(io.netty.handler.codec.http.FullHttpRequest arg0, io.netty.handler.codec.http.HttpHeaders arg1) {
        // Байткод инструкций: 224
        // Строковые константы: "not a WebSocket handshake requ...", "WebSocket Protocol Handshake", "Web Socket Protocol Handshake" и еще 5
        // Вызовы методов: io.netty.handler.codec.http.FullHttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.containsValue, io.netty.handler.codec.http.HttpHeaders.get, io.netty.util.AsciiString.contentEqualsIgnoreCase, io.netty.handler.codec.http.websocketx.WebSocketHandshakeException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONNECTION, io.netty.handler.codec.http.HttpHeaderValues.UPGRADE, io.netty.handler.codec.http.HttpHeaderValues.WEBSOCKET, io.netty.handler.codec.http.HttpHeaderNames.UPGRADE, io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_KEY1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close(io.netty.channel.Channel arg0, io.netty.handler.codec.http.websocketx.CloseWebSocketFrame arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.Channel.writeAndFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.websocketx.WebSocketFrameDecoder newWebsocketDecoder() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker00.maxFramePayloadLength, io.netty.handler.codec.http.websocketx.WebSocket00FrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.websocketx.WebSocketFrameEncoder newWebSocketEncoder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocket00FrameEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

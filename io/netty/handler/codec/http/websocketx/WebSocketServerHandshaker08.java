package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketServerHandshaker08.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocketServerHandshaker08 extends io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker {

    // ========== ПОЛЯ ==========
    public static final java.lang.String WEBSOCKET_08_ACCEPT_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    private final boolean allowExtensions;
    private final boolean allowMaskMismatch;

    // ========== МЕТОДЫ ==========

    public WebSocketServerHandshaker08(java.lang.String arg0, java.lang.String arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker08.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketServerHandshaker08(java.lang.String arg0, java.lang.String arg1, boolean arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketVersion.V08, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker08.allowExtensions, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker08.allowMaskMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http.FullHttpResponse newHandshakeResponse(io.netty.handler.codec.http.FullHttpRequest arg0, io.netty.handler.codec.http.HttpHeaders arg1) {
        // Байткод инструкций: 102
        // Строковые константы: "not a WebSocket request: missi...", "258EAFA5-E914-47DA-95CA-C5AB0D...", "WebSocket version 08 server ha..." и еще 1
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpResponse.<init>, io.netty.handler.codec.http.FullHttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.add, io.netty.handler.codec.http.FullHttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.get и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http.HttpResponseStatus.SWITCHING_PROTOCOLS, io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_KEY, io.netty.util.CharsetUtil.US_ASCII, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker08.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.websocketx.WebSocketFrameDecoder newWebsocketDecoder() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker08.maxFramePayloadLength, io.netty.handler.codec.http.websocketx.WebSocket08FrameDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker08.allowExtensions, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker08.allowMaskMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.websocketx.WebSocketFrameEncoder newWebSocketEncoder() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocket08FrameEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

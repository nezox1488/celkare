package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker07.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocketClientHandshaker07 extends io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    public static final java.lang.String MAGIC_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    private java.lang.String expectedChallengeResponseString;
    private final boolean allowExtensions;
    private final boolean performMasking;
    private final boolean allowMaskMismatch;

    // ========== МЕТОДЫ ==========

    public WebSocketClientHandshaker07(java.net.URI arg0, io.netty.handler.codec.http.websocketx.WebSocketVersion arg1, java.lang.String arg2, boolean arg3, io.netty.handler.codec.http.HttpHeaders arg4, int arg5) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker07.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketClientHandshaker07(java.net.URI arg0, io.netty.handler.codec.http.websocketx.WebSocketVersion arg1, java.lang.String arg2, boolean arg3, io.netty.handler.codec.http.HttpHeaders arg4, int arg5, boolean arg6, boolean arg7) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker07.allowExtensions, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker07.performMasking, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker07.allowMaskMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http.FullHttpRequest newHandshakeRequest() {
        // Байткод инструкций: 99
        // Строковые константы: "258EAFA5-E914-47DA-95CA-C5AB0D...", "WebSocket version 07 client ha...", "7"
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker07.uri, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker07.rawPath, io.netty.handler.codec.http.websocketx.WebSocketUtil.randomBytes, io.netty.handler.codec.http.websocketx.WebSocketUtil.base64, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.util.CharsetUtil.US_ASCII, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker07.expectedChallengeResponseString, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker07.logger, io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http.HttpMethod.GET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void verify(io.netty.handler.codec.http.FullHttpResponse arg0) {
        // Байткод инструкций: 97
        // Строковые константы: "Invalid handshake response get...", "Invalid handshake response upg...", "Invalid handshake response con..." и еще 1
        // Вызовы методов: io.netty.handler.codec.http.FullHttpResponse.headers, io.netty.handler.codec.http.FullHttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.SWITCHING_PROTOCOLS, io.netty.handler.codec.http.HttpHeaderNames.UPGRADE, io.netty.handler.codec.http.HttpHeaderValues.WEBSOCKET, io.netty.handler.codec.http.HttpHeaderNames.CONNECTION, io.netty.handler.codec.http.HttpHeaderValues.UPGRADE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http.websocketx.WebSocketFrameDecoder newWebsocketDecoder() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker07.maxFramePayloadLength, io.netty.handler.codec.http.websocketx.WebSocket07FrameDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker07.allowExtensions, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker07.allowMaskMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.websocketx.WebSocketFrameEncoder newWebSocketEncoder() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocket07FrameEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker07.performMasking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

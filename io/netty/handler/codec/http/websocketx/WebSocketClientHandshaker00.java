package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker00.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocketClientHandshaker00 extends io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.AsciiString WEBSOCKET;
    private io.netty.buffer.ByteBuf expectedChallengeResponseBytes;

    // ========== МЕТОДЫ ==========

    public WebSocketClientHandshaker00(java.net.URI arg0, io.netty.handler.codec.http.websocketx.WebSocketVersion arg1, java.lang.String arg2, io.netty.handler.codec.http.HttpHeaders arg3, int arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.handler.codec.http.FullHttpRequest newHandshakeRequest() {
        // Байткод инструкций: 176
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketUtil.randomNumber, java.lang.Integer.toString, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker00.insertRandomCharacters, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker00.insertSpaces, io.netty.handler.codec.http.websocketx.WebSocketUtil.randomBytes и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker00.expectedChallengeResponseBytes, io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http.HttpMethod.GET, io.netty.handler.codec.http.HttpHeaderNames.UPGRADE, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker00.WEBSOCKET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void verify(io.netty.handler.codec.http.FullHttpResponse arg0) {
        // Байткод инструкций: 79
        // Строковые константы: "Invalid handshake response get...", "Invalid handshake response upg...", "Invalid handshake response con..." и еще 1
        // Вызовы методов: io.netty.handler.codec.http.FullHttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.SWITCHING_PROTOCOLS, io.netty.handler.codec.http.HttpHeaderNames.UPGRADE, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker00.WEBSOCKET, io.netty.handler.codec.http.HttpHeaderNames.CONNECTION, io.netty.handler.codec.http.HttpHeaderValues.UPGRADE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String insertRandomCharacters(java.lang.String arg0) {
        // Байткод инструкций: 81
        // Числовые константы: 126.0, 33.0
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketUtil.randomNumber, java.lang.Math.random, java.lang.String.length, java.lang.String.substring, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String insertSpaces(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: java.lang.String.length, io.netty.handler.codec.http.websocketx.WebSocketUtil.randomNumber, java.lang.String.substring, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.handler.codec.http.websocketx.WebSocketFrameDecoder newWebsocketDecoder() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker00.maxFramePayloadLength, io.netty.handler.codec.http.websocketx.WebSocket00FrameDecoder.<init>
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

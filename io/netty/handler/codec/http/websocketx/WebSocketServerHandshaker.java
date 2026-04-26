package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketServerHandshaker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class WebSocketServerHandshaker {

    // ========== ПОЛЯ ==========
    protected static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.nio.channels.ClosedChannelException CLOSED_CHANNEL_EXCEPTION;
    private final java.lang.String uri;
    private final java.lang.String[] subprotocols;
    private final io.netty.handler.codec.http.websocketx.WebSocketVersion version;
    private final int maxFramePayloadLength;
    private java.lang.String selectedSubprotocol;
    public static final java.lang.String SUB_PROTOCOL_WILDCARD = "*";

    // ========== МЕТОДЫ ==========

    protected WebSocketServerHandshaker(io.netty.handler.codec.http.websocketx.WebSocketVersion arg0, java.lang.String arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 44
        // Строковые константы: ","
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.split, java.lang.String.trim
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.version, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.uri, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.subprotocols, io.netty.util.internal.EmptyArrays.EMPTY_STRINGS, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.maxFramePayloadLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String uri() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set subprotocols() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.LinkedHashSet.<init>, java.util.Collections.addAll
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.subprotocols
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.WebSocketVersion version() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int maxFramePayloadLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.maxFramePayloadLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.channel.ChannelFuture handshake(io.netty.channel.Channel arg0, io.netty.handler.codec.http.FullHttpRequest arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.Channel.newPromise, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.handshake
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture handshake(io.netty.channel.Channel arg0, io.netty.handler.codec.http.FullHttpRequest arg1, io.netty.handler.codec.http.HttpHeaders arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 113
        // Строковые константы: "{} WebSocket version {} server...", "No HttpDecoder and no HttpServ...", "wsdecoder" и еще 3
        // Вызовы методов: io.netty.util.internal.logging.InternalLogger.isDebugEnabled, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.version, io.netty.util.internal.logging.InternalLogger.debug, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.newHandshakeResponse, io.netty.channel.Channel.pipeline и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture handshake(io.netty.channel.Channel arg0, io.netty.handler.codec.http.HttpRequest arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.Channel.newPromise, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.handshake
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture handshake(io.netty.channel.Channel arg0, io.netty.handler.codec.http.HttpRequest arg1, io.netty.handler.codec.http.HttpHeaders arg2, io.netty.channel.ChannelPromise arg3) {
        // Байткод инструкций: 88
        // Строковые константы: "{} WebSocket version {} server...", "No HttpDecoder and no HttpServ...", "httpAggregator" и еще 1
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.handshake, io.netty.util.internal.logging.InternalLogger.isDebugEnabled, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.version, io.netty.util.internal.logging.InternalLogger.debug, io.netty.channel.Channel.pipeline и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract io.netty.handler.codec.http.FullHttpResponse newHandshakeResponse(io.netty.handler.codec.http.FullHttpRequest arg0, io.netty.handler.codec.http.HttpHeaders arg1);

    public io.netty.channel.ChannelFuture close(io.netty.channel.Channel arg0, io.netty.handler.codec.http.websocketx.CloseWebSocketFrame arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "channel"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.Channel.newPromise, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close(io.netty.channel.Channel arg0, io.netty.handler.codec.http.websocketx.CloseWebSocketFrame arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 15
        // Строковые константы: "channel"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.Channel.writeAndFlush, io.netty.channel.ChannelFuture.addListener
        // Доступ к полям: io.netty.channel.ChannelFutureListener.CLOSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String selectSubprotocol(java.lang.String arg0) {
        // Байткод инструкций: 71
        // Строковые константы: ",", "*"
        // Вызовы методов: java.lang.String.split, java.lang.String.trim, java.lang.String.equals и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.subprotocols, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.selectedSubprotocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String selectedSubprotocol() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.selectedSubprotocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract io.netty.handler.codec.http.websocketx.WebSocketFrameDecoder newWebsocketDecoder();

    protected abstract io.netty.handler.codec.http.websocketx.WebSocketFrameEncoder newWebSocketEncoder();

    static java.nio.channels.ClosedChannelException access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

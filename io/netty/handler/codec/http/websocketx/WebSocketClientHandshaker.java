package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketClientHandshaker.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class WebSocketClientHandshaker {

    // ========== ПОЛЯ ==========
    private static final java.nio.channels.ClosedChannelException CLOSED_CHANNEL_EXCEPTION;
    private static final java.lang.String HTTP_SCHEME_PREFIX;
    private static final java.lang.String HTTPS_SCHEME_PREFIX;
    private final java.net.URI uri;
    private final io.netty.handler.codec.http.websocketx.WebSocketVersion version;
    private volatile boolean handshakeComplete;
    private final java.lang.String expectedSubprotocol;
    private volatile java.lang.String actualSubprotocol;
    protected final io.netty.handler.codec.http.HttpHeaders customHeaders;
    private final int maxFramePayloadLength;

    // ========== МЕТОДЫ ==========

    protected WebSocketClientHandshaker(java.net.URI arg0, io.netty.handler.codec.http.websocketx.WebSocketVersion arg1, java.lang.String arg2, io.netty.handler.codec.http.HttpHeaders arg3, int arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.uri, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.version, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.expectedSubprotocol, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.customHeaders, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.maxFramePayloadLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.URI uri() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.websocketx.WebSocketVersion version() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int maxFramePayloadLength() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.maxFramePayloadLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isHandshakeComplete() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.handshakeComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setHandshakeComplete() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.handshakeComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String expectedSubprotocol() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.expectedSubprotocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String actualSubprotocol() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.actualSubprotocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setActualSubprotocol(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.actualSubprotocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture handshake(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "channel"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.Channel.newPromise, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.handshake
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture handshake(io.netty.channel.Channel arg0, io.netty.channel.ChannelPromise arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "ChannelPipeline does not conta..."
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.newHandshakeRequest, io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.get, java.lang.IllegalStateException.<init>, io.netty.channel.ChannelPromise.setFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract io.netty.handler.codec.http.FullHttpRequest newHandshakeRequest();

    public final void finishHandshake(io.netty.channel.Channel arg0, io.netty.handler.codec.http.FullHttpResponse arg1) {
        // Байткод инструкций: 204
        // Строковые константы: "", ",", "Invalid subprotocol. Actual: %..." и еще 3
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.verify, io.netty.handler.codec.http.FullHttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.get, java.lang.String.trim, java.lang.String.isEmpty и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_PROTOCOL, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.expectedSubprotocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.channel.ChannelFuture processHandshake(io.netty.channel.Channel arg0, io.netty.handler.codec.http.HttpResponse arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.Channel.newPromise, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.processHandshake
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.channel.ChannelFuture processHandshake(io.netty.channel.Channel arg0, io.netty.handler.codec.http.HttpResponse arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 85
        // Строковые константы: "ChannelPipeline does not conta...", "httpAggregator", "handshaker"
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.finishHandshake, io.netty.channel.ChannelPromise.setSuccess, io.netty.channel.ChannelPromise.setFailure, io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.context и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void verify(io.netty.handler.codec.http.FullHttpResponse arg0);

    protected abstract io.netty.handler.codec.http.websocketx.WebSocketFrameDecoder newWebsocketDecoder();

    protected abstract io.netty.handler.codec.http.websocketx.WebSocketFrameEncoder newWebSocketEncoder();

    public io.netty.channel.ChannelFuture close(io.netty.channel.Channel arg0, io.netty.handler.codec.http.websocketx.CloseWebSocketFrame arg1) {
        // Байткод инструкций: 15
        // Строковые константы: "channel"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.Channel.newPromise, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture close(io.netty.channel.Channel arg0, io.netty.handler.codec.http.websocketx.CloseWebSocketFrame arg1, io.netty.channel.ChannelPromise arg2) {
        // Байткод инструкций: 13
        // Строковые константы: "channel"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.channel.Channel.writeAndFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String rawPath(java.net.URI arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "/"
        // Вызовы методов: java.net.URI.getRawPath, java.net.URI.getRawQuery, java.lang.String.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.CharSequence websocketHostValue(java.net.URI arg0) {
        // Байткод инструкций: 69
        // Вызовы методов: java.net.URI.getPort, java.net.URI.getHost, io.netty.handler.codec.http.HttpScheme.port, io.netty.handler.codec.http.HttpScheme.name, java.net.URI.getScheme и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpScheme.HTTP, io.netty.handler.codec.http.websocketx.WebSocketScheme.WS, io.netty.handler.codec.http.HttpScheme.HTTPS, io.netty.handler.codec.http.websocketx.WebSocketScheme.WSS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.CharSequence websocketOriginValue(java.net.URI arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: java.net.URI.getScheme, java.net.URI.getPort, io.netty.handler.codec.http.websocketx.WebSocketScheme.name, io.netty.util.AsciiString.contentEquals, io.netty.handler.codec.http.HttpScheme.name и другие...
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketScheme.WSS, io.netty.handler.codec.http.HttpScheme.HTTPS, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.HTTPS_SCHEME_PREFIX, io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.HTTP_SCHEME_PREFIX, io.netty.handler.codec.http.websocketx.WebSocketScheme.WS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.nio.channels.ClosedChannelException access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker.CLOSED_CHANNEL_EXCEPTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketServerProtocolHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocketServerProtocolHandler extends io.netty.handler.codec.http.websocketx.WebSocketProtocolHandler {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.AttributeKey HANDSHAKER_ATTR_KEY;
    private final java.lang.String websocketPath;
    private final java.lang.String subprotocols;
    private final boolean allowExtensions;
    private final int maxFramePayloadLength;
    private final boolean allowMaskMismatch;
    private final boolean checkStartsWith;

    // ========== МЕТОДЫ ==========

    public WebSocketServerProtocolHandler(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketServerProtocolHandler(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Числовые константы: 65536
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketServerProtocolHandler(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketServerProtocolHandler(java.lang.String arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Числовые константы: 65536
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketServerProtocolHandler(java.lang.String arg0, java.lang.String arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketServerProtocolHandler(java.lang.String arg0, java.lang.String arg1, boolean arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketServerProtocolHandler(java.lang.String arg0, java.lang.String arg1, boolean arg2, int arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketProtocolHandler.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.websocketPath, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.subprotocols, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.allowExtensions, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.maxFramePayloadLength, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.allowMaskMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.get, io.netty.channel.ChannelHandlerContext.name, java.lang.Class.getName, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandshakeHandler.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.websocketPath, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.subprotocols, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.allowExtensions, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.maxFramePayloadLength, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.allowMaskMismatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.websocketx.WebSocketFrame arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.getHandshaker, io.netty.handler.codec.http.websocketx.WebSocketFrame.retain, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker.close, io.netty.channel.ChannelHandlerContext.writeAndFlush
        // Доступ к полям: io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.channel.ChannelFutureListener.CLOSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Throwable.getMessage, java.lang.String.getBytes, io.netty.buffer.Unpooled.wrappedBuffer, io.netty.handler.codec.http.DefaultFullHttpResponse.<init>, io.netty.channel.ChannelHandlerContext.channel
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http.HttpResponseStatus.BAD_REQUEST, io.netty.channel.ChannelFutureListener.CLOSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker getHandshaker(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.Channel.attr, io.netty.util.Attribute.get
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.HANDSHAKER_ATTR_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void setHandshaker(io.netty.channel.Channel arg0, io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.Channel.attr, io.netty.util.Attribute.set
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.HANDSHAKER_ATTR_KEY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.channel.ChannelHandler forbiddenHttpRequestResponder() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

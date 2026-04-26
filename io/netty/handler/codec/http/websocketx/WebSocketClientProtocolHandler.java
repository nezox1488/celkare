package io.netty.handler.codec.http.websocketx;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/websocketx/WebSocketClientProtocolHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WebSocketClientProtocolHandler extends io.netty.handler.codec.http.websocketx.WebSocketProtocolHandler {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker handshaker;
    private final boolean handleCloseFrames;

    // ========== МЕТОДЫ ==========

    public io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker handshaker() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandler.handshaker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public WebSocketClientProtocolHandler(java.net.URI arg0, io.netty.handler.codec.http.websocketx.WebSocketVersion arg1, java.lang.String arg2, boolean arg3, io.netty.handler.codec.http.HttpHeaders arg4, int arg5, boolean arg6, boolean arg7, boolean arg8) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientHandshakerFactory.newHandshaker, io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketClientProtocolHandler(java.net.URI arg0, io.netty.handler.codec.http.websocketx.WebSocketVersion arg1, java.lang.String arg2, boolean arg3, io.netty.handler.codec.http.HttpHeaders arg4, int arg5, boolean arg6) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketClientProtocolHandler(java.net.URI arg0, io.netty.handler.codec.http.websocketx.WebSocketVersion arg1, java.lang.String arg2, boolean arg3, io.netty.handler.codec.http.HttpHeaders arg4, int arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketClientProtocolHandler(io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker arg0, boolean arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketProtocolHandler.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandler.handshaker, io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandler.handleCloseFrames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WebSocketClientProtocolHandler(io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.websocketx.WebSocketFrame arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.close, io.netty.handler.codec.http.websocketx.WebSocketProtocolHandler.decode
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandler.handleCloseFrames
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.get, io.netty.channel.ChannelHandlerContext.name, java.lang.Class.getName, io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandshakeHandler.<init>
        // Доступ к полям: io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandler.handshaker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exceptionCaught(io.netty.channel.ChannelHandlerContext arg0, java.lang.Throwable arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketProtocolHandler.exceptionCaught
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.websocketx.WebSocketClientProtocolHandler.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

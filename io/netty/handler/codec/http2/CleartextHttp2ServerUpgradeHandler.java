package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/CleartextHttp2ServerUpgradeHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class CleartextHttp2ServerUpgradeHandler extends io.netty.channel.ChannelHandlerAdapter {

    // ========== ПОЛЯ ==========
    private static final io.netty.buffer.ByteBuf CONNECTION_PREFACE;
    private final io.netty.handler.codec.http.HttpServerCodec httpServerCodec;
    private final io.netty.handler.codec.http.HttpServerUpgradeHandler httpServerUpgradeHandler;
    private final io.netty.channel.ChannelHandler http2ServerHandler;

    // ========== МЕТОДЫ ==========

    public CleartextHttp2ServerUpgradeHandler(io.netty.handler.codec.http.HttpServerCodec arg0, io.netty.handler.codec.http.HttpServerUpgradeHandler arg1, io.netty.channel.ChannelHandler arg2) {
        // Байткод инструкций: 21
        // Строковые константы: "httpServerCodec", "httpServerUpgradeHandler", "http2ServerHandler"
        // Вызовы методов: io.netty.channel.ChannelHandlerAdapter.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler.httpServerCodec, io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler.httpServerUpgradeHandler, io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler.http2ServerHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelHandlerContext.name, io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler$PriorKnowledgeHandler.<init>, io.netty.channel.ChannelPipeline.addBefore, io.netty.channel.ChannelPipeline.replace
        // Доступ к полям: io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler.httpServerCodec, io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler.httpServerUpgradeHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.buffer.ByteBuf access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler.CONNECTION_PREFACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http.HttpServerUpgradeHandler access$200(io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler.httpServerUpgradeHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http.HttpServerCodec access$300(io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler.httpServerCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.channel.ChannelHandler access$400(io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.CleartextHttp2ServerUpgradeHandler.http2ServerHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

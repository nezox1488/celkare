package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2ChannelDuplexHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class Http2ChannelDuplexHandler extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private volatile io.netty.handler.codec.http2.Http2FrameCodec frameCodec;

    // ========== МЕТОДЫ ==========

    public Http2ChannelDuplexHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2ChannelDuplexHandler.requireHttp2FrameCodec, io.netty.handler.codec.http2.Http2ChannelDuplexHandler.handlerAdded0
        // Доступ к полям: io.netty.handler.codec.http2.Http2ChannelDuplexHandler.frameCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handlerAdded0(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void handlerRemoved(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http2.Http2ChannelDuplexHandler.handlerRemoved0
        // Доступ к полям: io.netty.handler.codec.http2.Http2ChannelDuplexHandler.frameCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void handlerRemoved0(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final io.netty.handler.codec.http2.Http2FrameStream newStream() {
        // Байткод инструкций: 22
        // Строковые константы: " not found. Has the handler be..."
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2ChannelDuplexHandler.frameCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void forEachActiveStream(io.netty.handler.codec.http2.Http2FrameStreamVisitor arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameCodec.forEachActiveStream
        // Доступ к полям: io.netty.handler.codec.http2.Http2ChannelDuplexHandler.frameCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.handler.codec.http2.Http2FrameCodec requireHttp2FrameCodec(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 25
        // Строковые константы: " was not found in the channel ..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.context, java.lang.StringBuilder.<init>, java.lang.Class.getSimpleName, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

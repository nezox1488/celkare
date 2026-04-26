package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2StreamChannelBootstrap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class Http2StreamChannelBootstrap {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final java.util.Map options;
    private final java.util.Map attrs;
    private final io.netty.channel.Channel channel;
    private volatile io.netty.channel.ChannelHandler handler;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public Http2StreamChannelBootstrap(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "channel"
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedHashMap.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.Http2StreamChannelBootstrap.options, io.netty.handler.codec.http2.Http2StreamChannelBootstrap.attrs, io.netty.handler.codec.http2.Http2StreamChannelBootstrap.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2StreamChannelBootstrap option(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "option"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Map.remove, java.util.Map.put и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2StreamChannelBootstrap.options
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2StreamChannelBootstrap attr(io.netty.util.AttributeKey arg0, java.lang.Object arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "key"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Map.remove, java.util.Map.put и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2StreamChannelBootstrap.attrs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2StreamChannelBootstrap handler(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "handler"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.Http2StreamChannelBootstrap.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future open() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.Channel.eventLoop, io.netty.channel.EventLoop.newPromise, io.netty.handler.codec.http2.Http2StreamChannelBootstrap.open
        // Доступ к полям: io.netty.handler.codec.http2.Http2StreamChannelBootstrap.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.util.concurrent.Future open(io.netty.util.concurrent.Promise arg0) {
        // Байткод инструкций: 63
        // Строковые константы: " must be in the ChannelPipelin..."
        // Вызовы методов: io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.context, io.netty.channel.Channel.isActive, java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2StreamChannelBootstrap.channel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void open0(io.netty.channel.ChannelHandlerContext arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.inEventLoop, java.lang.AssertionError.<init>, io.netty.channel.ChannelHandlerContext.handler, io.netty.handler.codec.http2.Http2MultiplexCodec.newOutboundStream
        // Доступ к полям: io.netty.handler.codec.http2.Http2StreamChannelBootstrap.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void init(io.netty.channel.Channel arg0) throws java.lang.Exception {
        // Байткод инструкций: 83
        // Вызовы методов: io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.addLast, io.netty.handler.codec.http2.Http2StreamChannelBootstrap.setChannelOptions, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2StreamChannelBootstrap.handler, io.netty.handler.codec.http2.Http2StreamChannelBootstrap.options, io.netty.handler.codec.http2.Http2StreamChannelBootstrap.logger, io.netty.handler.codec.http2.Http2StreamChannelBootstrap.attrs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void setChannelOptions(io.netty.channel.Channel arg0, java.util.Map arg1, io.netty.util.internal.logging.InternalLogger arg2) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void setChannelOption(io.netty.channel.Channel arg0, io.netty.channel.ChannelOption arg1, java.lang.Object arg2, io.netty.util.internal.logging.InternalLogger arg3) {
        // Байткод инструкций: 39
        // Строковые константы: "Unknown channel option '{}' fo...", "Failed to set channel option '..."
        // Вызовы методов: io.netty.channel.Channel.config, io.netty.channel.ChannelConfig.setOption, io.netty.util.internal.logging.InternalLogger.warn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

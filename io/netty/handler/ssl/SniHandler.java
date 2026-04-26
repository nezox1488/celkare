package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/SniHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SniHandler extends io.netty.handler.ssl.AbstractSniHandler {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.ssl.SniHandler$Selection EMPTY_SELECTION;
    protected final io.netty.util.AsyncMapping mapping;
    private volatile io.netty.handler.ssl.SniHandler$Selection selection;

    // ========== МЕТОДЫ ==========

    public SniHandler(io.netty.util.Mapping arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.ssl.SniHandler$AsyncMappingAdapter.<init>, io.netty.handler.ssl.SniHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SniHandler(io.netty.util.DomainNameMapping arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.ssl.SniHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SniHandler(io.netty.util.AsyncMapping arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "mapping"
        // Вызовы методов: io.netty.handler.ssl.AbstractSniHandler.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.ssl.SniHandler.EMPTY_SELECTION, io.netty.handler.ssl.SniHandler.selection, io.netty.handler.ssl.SniHandler.mapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String hostname() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.ssl.SniHandler.selection, io.netty.handler.ssl.SniHandler$Selection.hostname
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.ssl.SslContext sslContext() {
        // Байткод инструкций: 4
        // Доступ к полям: io.netty.handler.ssl.SniHandler.selection, io.netty.handler.ssl.SniHandler$Selection.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.util.concurrent.Future lookup(io.netty.channel.ChannelHandlerContext arg0, java.lang.String arg1) throws java.lang.Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.executor, io.netty.util.concurrent.EventExecutor.newPromise, io.netty.util.AsyncMapping.map
        // Доступ к полям: io.netty.handler.ssl.SniHandler.mapping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected final void onLookupComplete(io.netty.channel.ChannelHandlerContext arg0, java.lang.String arg1, io.netty.util.concurrent.Future arg2) throws java.lang.Exception {
        // Байткод инструкций: 55
        // Строковые константы: "failed to get the SslContext f..."
        // Вызовы методов: io.netty.util.concurrent.Future.isSuccess, io.netty.util.concurrent.Future.cause, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.ssl.SniHandler.selection, io.netty.handler.ssl.SniHandler.EMPTY_SELECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void replaceHandler(io.netty.channel.ChannelHandlerContext arg0, java.lang.String arg1, io.netty.handler.ssl.SslContext arg2) throws java.lang.Exception {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.handler.ssl.SslContext.newHandler, io.netty.channel.ChannelHandlerContext.pipeline, java.lang.Class.getName, io.netty.channel.ChannelPipeline.replace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

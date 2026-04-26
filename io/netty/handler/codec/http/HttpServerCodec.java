package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpServerCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class HttpServerCodec extends io.netty.channel.CombinedChannelDuplexHandler implements io.netty.handler.codec.http.HttpServerUpgradeHandler$SourceCodec {

    // ========== ПОЛЯ ==========
    private final java.util.Queue queue;

    // ========== МЕТОДЫ ==========

    public HttpServerCodec() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpServerCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpServerCodec(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.channel.CombinedChannelDuplexHandler.<init>, java.util.ArrayDeque.<init>, io.netty.handler.codec.http.HttpServerCodec$HttpServerRequestDecoder.<init>, io.netty.handler.codec.http.HttpServerCodec$HttpServerResponseEncoder.<init>, io.netty.handler.codec.http.HttpServerCodec.init
        // Доступ к полям: io.netty.handler.codec.http.HttpServerCodec.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpServerCodec(int arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.CombinedChannelDuplexHandler.<init>, java.util.ArrayDeque.<init>, io.netty.handler.codec.http.HttpServerCodec$HttpServerRequestDecoder.<init>, io.netty.handler.codec.http.HttpServerCodec$HttpServerResponseEncoder.<init>, io.netty.handler.codec.http.HttpServerCodec.init
        // Доступ к полям: io.netty.handler.codec.http.HttpServerCodec.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpServerCodec(int arg0, int arg1, int arg2, boolean arg3, int arg4) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.channel.CombinedChannelDuplexHandler.<init>, java.util.ArrayDeque.<init>, io.netty.handler.codec.http.HttpServerCodec$HttpServerRequestDecoder.<init>, io.netty.handler.codec.http.HttpServerCodec$HttpServerResponseEncoder.<init>, io.netty.handler.codec.http.HttpServerCodec.init
        // Доступ к полям: io.netty.handler.codec.http.HttpServerCodec.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void upgradeFrom(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelPipeline.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Queue access$100(io.netty.handler.codec.http.HttpServerCodec arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpServerCodec.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

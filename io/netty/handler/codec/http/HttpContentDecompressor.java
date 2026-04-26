package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpContentDecompressor.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpContentDecompressor extends io.netty.handler.codec.http.HttpContentDecoder {

    // ========== ПОЛЯ ==========
    private final boolean strict;

    // ========== МЕТОДЫ ==========

    public HttpContentDecompressor() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpContentDecompressor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpContentDecompressor(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpContentDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpContentDecompressor.strict
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.embedded.EmbeddedChannel newContentDecoder(java.lang.String arg0) throws java.lang.Exception {
        // Байткод инструкций: 79
        // Вызовы методов: io.netty.util.AsciiString.contentEqualsIgnoreCase, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.id, io.netty.channel.Channel.metadata, io.netty.channel.ChannelMetadata.hasDisconnect и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderValues.GZIP, io.netty.handler.codec.http.HttpHeaderValues.X_GZIP, io.netty.handler.codec.http.HttpContentDecompressor.ctx, io.netty.handler.codec.compression.ZlibWrapper.GZIP, io.netty.handler.codec.http.HttpHeaderValues.DEFLATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

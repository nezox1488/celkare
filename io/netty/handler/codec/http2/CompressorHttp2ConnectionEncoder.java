package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/CompressorHttp2ConnectionEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CompressorHttp2ConnectionEncoder extends io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_COMPRESSION_LEVEL = 6;
    public static final int DEFAULT_WINDOW_BITS = 15;
    public static final int DEFAULT_MEM_LEVEL = 8;
    private final int compressionLevel;
    private final int windowBits;
    private final int memLevel;
    private final io.netty.handler.codec.http2.Http2Connection$PropertyKey propertyKey;

    // ========== МЕТОДЫ ==========

    public CompressorHttp2ConnectionEncoder(io.netty.handler.codec.http2.Http2ConnectionEncoder arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CompressorHttp2ConnectionEncoder(io.netty.handler.codec.http2.Http2ConnectionEncoder arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 90
        // Строковые константы: "compressionLevel: ", " (expected: 0-9)", "windowBits: " и еще 3
        // Вызовы методов: io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.compressionLevel, io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.windowBits, io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.memLevel, io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.propertyKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.ChannelFuture writeData(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 194
        // Вызовы методов: io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.connection, io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.Http2Stream.getProperty, io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.writeData, io.netty.channel.embedded.EmbeddedChannel.writeOutbound и другие...
        // Доступ к полям: io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.propertyKey, io.netty.buffer.Unpooled.EMPTY_BUFFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeHeaders(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4, io.netty.channel.ChannelPromise arg5) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.newCompressor, io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.writeHeaders, io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.bindCompressorToStream, io.netty.channel.ChannelPromise.tryFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.ChannelFuture writeHeaders(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7, io.netty.channel.ChannelPromise arg8) {
        // Байткод инструкций: 34
        // Вызовы методов: io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.newCompressor, io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder.writeHeaders, io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.bindCompressorToStream, io.netty.channel.ChannelPromise.tryFailure
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected io.netty.channel.embedded.EmbeddedChannel newContentCompressor(io.netty.channel.ChannelHandlerContext arg0, java.lang.CharSequence arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 32
        // Вызовы методов: io.netty.util.AsciiString.contentEqualsIgnoreCase, io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.newCompressionChannel
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderValues.GZIP, io.netty.handler.codec.http.HttpHeaderValues.X_GZIP, io.netty.handler.codec.compression.ZlibWrapper.GZIP, io.netty.handler.codec.http.HttpHeaderValues.DEFLATE, io.netty.handler.codec.http.HttpHeaderValues.X_DEFLATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.CharSequence getTargetContentEncoding(java.lang.CharSequence arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.embedded.EmbeddedChannel newCompressionChannel(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.compression.ZlibWrapper arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.id, io.netty.channel.Channel.metadata, io.netty.channel.ChannelMetadata.hasDisconnect, io.netty.channel.Channel.config
        // Доступ к полям: io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.compressionLevel, io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.windowBits, io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.memLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.embedded.EmbeddedChannel newCompressor(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http2.Http2Headers arg1, boolean arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 49
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers.get, io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.newContentCompressor, io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.getTargetContentEncoding, io.netty.util.AsciiString.contentEqualsIgnoreCase, io.netty.handler.codec.http2.Http2Headers.remove
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONTENT_ENCODING, io.netty.handler.codec.http.HttpHeaderValues.IDENTITY, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void bindCompressorToStream(io.netty.channel.embedded.EmbeddedChannel arg0, int arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.connection, io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.Http2Stream.setProperty
        // Доступ к полям: io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.propertyKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void cleanup(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.channel.embedded.EmbeddedChannel arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.finish, io.netty.channel.embedded.EmbeddedChannel.readOutbound, io.netty.buffer.ByteBuf.release, io.netty.handler.codec.http2.Http2Stream.removeProperty
        // Доступ к полям: io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.propertyKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.buffer.ByteBuf nextReadableBuf(io.netty.channel.embedded.EmbeddedChannel arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.readOutbound, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.handler.codec.http2.Http2Connection$PropertyKey access$000(io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.CompressorHttp2ConnectionEncoder.propertyKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

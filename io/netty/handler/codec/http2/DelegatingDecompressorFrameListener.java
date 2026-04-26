package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DelegatingDecompressorFrameListener.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DelegatingDecompressorFrameListener extends io.netty.handler.codec.http2.Http2FrameListenerDecorator {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2Connection connection;
    private final boolean strict;
    private boolean flowControllerInitialized;
    private final io.netty.handler.codec.http2.Http2Connection$PropertyKey propertyKey;

    // ========== МЕТОДЫ ==========

    public DelegatingDecompressorFrameListener(io.netty.handler.codec.http2.Http2Connection arg0, io.netty.handler.codec.http2.Http2FrameListener arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DelegatingDecompressorFrameListener(io.netty.handler.codec.http2.Http2Connection arg0, io.netty.handler.codec.http2.Http2FrameListener arg1, boolean arg2) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http2.Http2FrameListenerDecorator.<init>, io.netty.handler.codec.http2.Http2Connection.newKey, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$1.<init>, io.netty.handler.codec.http2.Http2Connection.addListener
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.connection, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.strict, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.propertyKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int onDataRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.buffer.ByteBuf arg2, int arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 185
        // Строковые константы: "Decompressor error detected wh..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.decompressor, io.netty.handler.codec.http2.Http2FrameListener.onDataRead, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor.decompressor, io.netty.buffer.ByteBuf.readableBytes и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.connection, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.listener, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, boolean arg4) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.initDecompressor, io.netty.handler.codec.http2.Http2FrameListener.onHeadersRead
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void onHeadersRead(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, int arg3, short arg4, boolean arg5, int arg6, boolean arg7) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.initDecompressor, io.netty.handler.codec.http2.Http2FrameListener.onHeadersRead
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.channel.embedded.EmbeddedChannel newContentDecompressor(io.netty.channel.ChannelHandlerContext arg0, java.lang.CharSequence arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 73
        // Вызовы методов: io.netty.util.AsciiString.contentEqualsIgnoreCase, io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.id, io.netty.channel.Channel.metadata, io.netty.channel.ChannelMetadata.hasDisconnect и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderValues.GZIP, io.netty.handler.codec.http.HttpHeaderValues.X_GZIP, io.netty.handler.codec.compression.ZlibWrapper.GZIP, io.netty.handler.codec.http.HttpHeaderValues.DEFLATE, io.netty.handler.codec.http.HttpHeaderValues.X_DEFLATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.CharSequence getTargetContentEncoding(java.lang.CharSequence arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderValues.IDENTITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void initDecompressor(io.netty.channel.ChannelHandlerContext arg0, int arg1, io.netty.handler.codec.http2.Http2Headers arg2, boolean arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 92
        // Вызовы методов: io.netty.handler.codec.http2.Http2Connection.stream, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.decompressor, io.netty.handler.codec.http2.Http2Headers.get, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.newContentDecompressor, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.connection, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_ENCODING, io.netty.handler.codec.http.HttpHeaderValues.IDENTITY, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.propertyKey, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor decompressor(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.Http2Stream.getProperty
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.propertyKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void cleanup(io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor.decompressor, io.netty.channel.embedded.EmbeddedChannel.finishAndReleaseAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.buffer.ByteBuf nextReadableBuf(io.netty.channel.embedded.EmbeddedChannel arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.channel.embedded.EmbeddedChannel.readInbound, io.netty.buffer.ByteBuf.isReadable, io.netty.buffer.ByteBuf.release
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void access$000(io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.cleanup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

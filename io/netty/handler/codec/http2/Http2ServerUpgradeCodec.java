package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2ServerUpgradeCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2ServerUpgradeCodec implements io.netty.handler.codec.http.HttpServerUpgradeHandler$UpgradeCodec {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.util.List REQUIRED_UPGRADE_HEADERS;
    private static final io.netty.channel.ChannelHandler[] EMPTY_HANDLERS;
    private final java.lang.String handlerName;
    private final io.netty.handler.codec.http2.Http2ConnectionHandler connectionHandler;
    private final io.netty.channel.ChannelHandler[] handlers;
    private final io.netty.handler.codec.http2.Http2FrameReader frameReader;
    private io.netty.handler.codec.http2.Http2Settings settings;

    // ========== МЕТОДЫ ==========

    public Http2ServerUpgradeCodec(io.netty.handler.codec.http2.Http2ConnectionHandler arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.EMPTY_HANDLERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2ServerUpgradeCodec(io.netty.handler.codec.http2.Http2MultiplexCodec arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.EMPTY_HANDLERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2ServerUpgradeCodec(java.lang.String arg0, io.netty.handler.codec.http2.Http2ConnectionHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.EMPTY_HANDLERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2ServerUpgradeCodec(java.lang.String arg0, io.netty.handler.codec.http2.Http2MultiplexCodec arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.EMPTY_HANDLERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2ServerUpgradeCodec(io.netty.handler.codec.http2.Http2FrameCodec arg0, io.netty.channel.ChannelHandler[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Http2ServerUpgradeCodec(java.lang.String arg0, io.netty.handler.codec.http2.Http2ConnectionHandler arg1, io.netty.channel.ChannelHandler[] arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, io.netty.handler.codec.http2.DefaultHttp2FrameReader.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.handlerName, io.netty.handler.codec.http2.Http2ServerUpgradeCodec.connectionHandler, io.netty.handler.codec.http2.Http2ServerUpgradeCodec.handlers, io.netty.handler.codec.http2.Http2ServerUpgradeCodec.frameReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Collection requiredUpgradeHeaders() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.REQUIRED_UPGRADE_HEADERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean prepareUpgradeResponse(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.FullHttpRequest arg1, io.netty.handler.codec.http.HttpHeaders arg2) {
        // Байткод инструкций: 49
        // Строковые константы: "There must be 1 and only 1 ", " header.", "Error during upgrade to HTTP/2"
        // Вызовы методов: io.netty.handler.codec.http.FullHttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.getAll, java.util.List.isEmpty, java.util.List.size, java.lang.StringBuilder.<init>
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil.HTTP_UPGRADE_SETTINGS_HEADER, io.netty.handler.codec.http2.Http2ServerUpgradeCodec.settings, io.netty.handler.codec.http2.Http2ServerUpgradeCodec.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void upgradeTo(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.FullHttpRequest arg1) {
        // Байткод инструкций: 62
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelHandlerContext.name, io.netty.channel.ChannelPipeline.addAfter, io.netty.handler.codec.http2.Http2ConnectionHandler.onHttpServerUpgrade, io.netty.channel.ChannelHandlerContext.fireExceptionCaught и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.handlerName, io.netty.handler.codec.http2.Http2ServerUpgradeCodec.connectionHandler, io.netty.handler.codec.http2.Http2ServerUpgradeCodec.settings, io.netty.handler.codec.http2.Http2ServerUpgradeCodec.handlers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.http2.Http2Settings decodeSettingsHeader(io.netty.channel.ChannelHandlerContext arg0, java.lang.CharSequence arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, java.nio.CharBuffer.wrap, io.netty.buffer.ByteBufUtil.encodeString, io.netty.handler.codec.base64.Base64.decode, io.netty.handler.codec.http2.Http2ServerUpgradeCodec.createSettingsFrame
        // Доступ к полям: io.netty.util.CharsetUtil.UTF_8, io.netty.handler.codec.base64.Base64Dialect.URL_SAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.http2.Http2Settings decodeSettings(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.handler.codec.http2.Http2Settings.<init>, io.netty.handler.codec.http2.Http2ServerUpgradeCodec$1.<init>, io.netty.handler.codec.http2.Http2FrameReader.readFrame, io.netty.buffer.ByteBuf.release
        // Доступ к полям: io.netty.handler.codec.http2.Http2ServerUpgradeCodec.frameReader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.buffer.ByteBuf createSettingsFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBufAllocator.buffer, io.netty.handler.codec.http2.Http2Flags.<init>, io.netty.handler.codec.http2.Http2CodecUtil.writeFrameHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

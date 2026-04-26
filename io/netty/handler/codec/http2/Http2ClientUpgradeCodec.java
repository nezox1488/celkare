package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/Http2ClientUpgradeCodec.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Http2ClientUpgradeCodec implements io.netty.handler.codec.http.HttpClientUpgradeHandler$UpgradeCodec {

    // ========== ПОЛЯ ==========
    private static final java.util.List UPGRADE_HEADERS;
    private final java.lang.String handlerName;
    private final io.netty.handler.codec.http2.Http2ConnectionHandler connectionHandler;
    private final io.netty.channel.ChannelHandler upgradeToHandler;

    // ========== МЕТОДЫ ==========

    public Http2ClientUpgradeCodec(io.netty.handler.codec.http2.Http2FrameCodec arg0, io.netty.channel.ChannelHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2ClientUpgradeCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2ClientUpgradeCodec(java.lang.String arg0, io.netty.handler.codec.http2.Http2FrameCodec arg1, io.netty.channel.ChannelHandler arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2ClientUpgradeCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2ClientUpgradeCodec(io.netty.handler.codec.http2.Http2ConnectionHandler arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2ClientUpgradeCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Http2ClientUpgradeCodec(java.lang.String arg0, io.netty.handler.codec.http2.Http2ConnectionHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2ClientUpgradeCodec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Http2ClientUpgradeCodec(java.lang.String arg0, io.netty.handler.codec.http2.Http2ConnectionHandler arg1, io.netty.channel.ChannelHandler arg2) {
        // Байткод инструкций: 18
        // Строковые константы: "connectionHandler", "upgradeToHandler"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.Http2ClientUpgradeCodec.handlerName, io.netty.handler.codec.http2.Http2ClientUpgradeCodec.connectionHandler, io.netty.handler.codec.http2.Http2ClientUpgradeCodec.upgradeToHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.CharSequence protocol() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil.HTTP_UPGRADE_PROTOCOL_NAME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection setUpgradeHeaders(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpRequest arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.Http2ClientUpgradeCodec.getSettingsHeaderValue, io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.set
        // Доступ к полям: io.netty.handler.codec.http2.Http2CodecUtil.HTTP_UPGRADE_SETTINGS_HEADER, io.netty.handler.codec.http2.Http2ClientUpgradeCodec.UPGRADE_HEADERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void upgradeTo(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.FullHttpResponse arg1) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelHandlerContext.name, io.netty.channel.ChannelPipeline.addAfter, io.netty.handler.codec.http2.Http2ConnectionHandler.onHttpClientUpgrade
        // Доступ к полям: io.netty.handler.codec.http2.Http2ClientUpgradeCodec.handlerName, io.netty.handler.codec.http2.Http2ClientUpgradeCodec.upgradeToHandler, io.netty.handler.codec.http2.Http2ClientUpgradeCodec.connectionHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.CharSequence getSettingsHeaderValue(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: io.netty.handler.codec.http2.Http2ConnectionHandler.decoder, io.netty.handler.codec.http2.Http2ConnectionDecoder.localSettings, io.netty.handler.codec.http2.Http2Settings.size, io.netty.channel.ChannelHandlerContext.alloc, io.netty.buffer.ByteBufAllocator.buffer и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2ClientUpgradeCodec.connectionHandler, io.netty.handler.codec.base64.Base64Dialect.URL_SAFE, io.netty.util.CharsetUtil.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

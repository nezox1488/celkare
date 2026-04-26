package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpServerUpgradeHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpServerUpgradeHandler extends io.netty.handler.codec.http.HttpObjectAggregator {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http.HttpServerUpgradeHandler$SourceCodec sourceCodec;
    private final io.netty.handler.codec.http.HttpServerUpgradeHandler$UpgradeCodecFactory upgradeCodecFactory;
    private boolean handlingUpgrade;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public HttpServerUpgradeHandler(io.netty.handler.codec.http.HttpServerUpgradeHandler$SourceCodec arg0, io.netty.handler.codec.http.HttpServerUpgradeHandler$UpgradeCodecFactory arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpServerUpgradeHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpServerUpgradeHandler(io.netty.handler.codec.http.HttpServerUpgradeHandler$SourceCodec arg0, io.netty.handler.codec.http.HttpServerUpgradeHandler$UpgradeCodecFactory arg1, int arg2) {
        // Байткод инструкций: 16
        // Строковые константы: "sourceCodec", "upgradeCodecFactory"
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http.HttpServerUpgradeHandler.sourceCodec, io.netty.handler.codec.http.HttpServerUpgradeHandler.upgradeCodecFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpObject arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 73
        // Вызовы методов: io.netty.handler.codec.http.HttpServerUpgradeHandler.isUpgradeRequest, io.netty.util.ReferenceCountUtil.retain, java.util.List.add, io.netty.handler.codec.http.HttpObjectAggregator.decode, java.util.List.isEmpty и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpServerUpgradeHandler.handlingUpgrade, io.netty.handler.codec.http.HttpServerUpgradeHandler.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isUpgradeRequest(io.netty.handler.codec.http.HttpObject arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.get
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.UPGRADE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean upgrade(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.FullHttpRequest arg1) {
        // Байткод инструкций: 156
        // Вызовы методов: io.netty.handler.codec.http.FullHttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.get, io.netty.handler.codec.http.HttpServerUpgradeHandler.splitHeader, java.util.List.size, java.util.List.get и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.UPGRADE, io.netty.handler.codec.http.HttpServerUpgradeHandler.upgradeCodecFactory, io.netty.handler.codec.http.HttpHeaderNames.CONNECTION, io.netty.handler.codec.http.HttpServerUpgradeHandler.sourceCodec, io.netty.channel.ChannelFutureListener.CLOSE_ON_FAILURE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static io.netty.handler.codec.http.FullHttpResponse createUpgradeResponse(java.lang.CharSequence arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.http.DefaultFullHttpResponse.<init>, io.netty.handler.codec.http.DefaultFullHttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.add
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http.HttpResponseStatus.SWITCHING_PROTOCOLS, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.handler.codec.http.HttpHeaderNames.CONNECTION, io.netty.handler.codec.http.HttpHeaderValues.UPGRADE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.List splitHeader(java.lang.CharSequence arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: java.lang.CharSequence.length, java.lang.StringBuilder.<init>, java.util.ArrayList.<init>, java.lang.CharSequence.charAt, java.lang.Character.isWhitespace и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpServerUpgradeHandler.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

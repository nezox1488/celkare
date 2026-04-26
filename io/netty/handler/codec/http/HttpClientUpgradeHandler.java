package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpClientUpgradeHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpClientUpgradeHandler extends io.netty.handler.codec.http.HttpObjectAggregator implements io.netty.channel.ChannelOutboundHandler {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http.HttpClientUpgradeHandler$SourceCodec sourceCodec;
    private final io.netty.handler.codec.http.HttpClientUpgradeHandler$UpgradeCodec upgradeCodec;
    private boolean upgradeRequested;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public HttpClientUpgradeHandler(io.netty.handler.codec.http.HttpClientUpgradeHandler$SourceCodec arg0, io.netty.handler.codec.http.HttpClientUpgradeHandler$UpgradeCodec arg1, int arg2) {
        // Байткод инструкций: 26
        // Строковые константы: "sourceCodec", "upgradeCodec"
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectAggregator.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpClientUpgradeHandler.sourceCodec, io.netty.handler.codec.http.HttpClientUpgradeHandler.upgradeCodec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void bind(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.bind
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void connect(io.netty.channel.ChannelHandlerContext arg0, java.net.SocketAddress arg1, java.net.SocketAddress arg2, io.netty.channel.ChannelPromise arg3) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.connect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void disconnect(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.disconnect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void deregister(io.netty.channel.ChannelHandlerContext arg0, io.netty.channel.ChannelPromise arg1) throws java.lang.Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.deregister
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 40
        // Строковые константы: "Attempting to write HTTP reque..."
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.write, java.lang.IllegalStateException.<init>, io.netty.channel.ChannelPromise.setFailure, io.netty.handler.codec.http.HttpClientUpgradeHandler.setUpgradeRequestHeaders, io.netty.channel.ChannelHandlerContext.fireUserEventTriggered
        // Доступ к полям: io.netty.handler.codec.http.HttpClientUpgradeHandler.upgradeRequested, io.netty.handler.codec.http.HttpClientUpgradeHandler$UpgradeEvent.UPGRADE_ISSUED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.flush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpObject arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 144
        // Строковые константы: "Read HTTP response without req...", "Switching Protocols response w..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.equals, io.netty.channel.ChannelHandlerContext.fireUserEventTriggered, io.netty.handler.codec.http.HttpClientUpgradeHandler.removeThisHandler и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpClientUpgradeHandler.upgradeRequested, io.netty.handler.codec.http.HttpResponseStatus.SWITCHING_PROTOCOLS, io.netty.handler.codec.http.HttpClientUpgradeHandler$UpgradeEvent.UPGRADE_REJECTED, io.netty.handler.codec.http.HttpClientUpgradeHandler.$assertionsDisabled, io.netty.handler.codec.http.HttpHeaderNames.UPGRADE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void removeThisHandler(io.netty.channel.ChannelHandlerContext arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelHandlerContext.name, io.netty.channel.ChannelPipeline.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setUpgradeRequestHeaders(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpRequest arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpClientUpgradeHandler$UpgradeCodec.protocol, io.netty.handler.codec.http.HttpHeaders.set, java.util.LinkedHashSet.<init>, io.netty.handler.codec.http.HttpClientUpgradeHandler$UpgradeCodec.setUpgradeHeaders и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.UPGRADE, io.netty.handler.codec.http.HttpClientUpgradeHandler.upgradeCodec, io.netty.handler.codec.http.HttpHeaderValues.UPGRADE, io.netty.handler.codec.http.HttpHeaderNames.CONNECTION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpClientUpgradeHandler.decode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

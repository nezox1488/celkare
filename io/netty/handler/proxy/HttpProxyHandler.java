package io.netty.handler.proxy;

// Декомпилировано с демаппингом из: io/netty/handler/proxy/HttpProxyHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class HttpProxyHandler extends io.netty.handler.proxy.ProxyHandler {

    // ========== ПОЛЯ ==========
    private static final java.lang.String PROTOCOL = "http";
    private static final java.lang.String AUTH_BASIC = "basic";
    private final io.netty.handler.codec.http.HttpClientCodec codec;
    private final java.lang.String username;
    private final java.lang.String password;
    private final java.lang.CharSequence authorization;
    private final boolean ignoreDefaultPortsInConnectHostHeader;
    private io.netty.handler.codec.http.HttpResponseStatus status;
    private io.netty.handler.codec.http.HttpHeaders headers;

    // ========== МЕТОДЫ ==========

    public HttpProxyHandler(java.net.SocketAddress arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.proxy.HttpProxyHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpProxyHandler(java.net.SocketAddress arg0, io.netty.handler.codec.http.HttpHeaders arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.proxy.HttpProxyHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpProxyHandler(java.net.SocketAddress arg0, io.netty.handler.codec.http.HttpHeaders arg1, boolean arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.<init>, io.netty.handler.codec.http.HttpClientCodec.<init>
        // Доступ к полям: io.netty.handler.proxy.HttpProxyHandler.codec, io.netty.handler.proxy.HttpProxyHandler.username, io.netty.handler.proxy.HttpProxyHandler.password, io.netty.handler.proxy.HttpProxyHandler.authorization, io.netty.handler.proxy.HttpProxyHandler.headers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpProxyHandler(java.net.SocketAddress arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.proxy.HttpProxyHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpProxyHandler(java.net.SocketAddress arg0, java.lang.String arg1, java.lang.String arg2, io.netty.handler.codec.http.HttpHeaders arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.proxy.HttpProxyHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpProxyHandler(java.net.SocketAddress arg0, java.lang.String arg1, java.lang.String arg2, io.netty.handler.codec.http.HttpHeaders arg3, boolean arg4) {
        // Байткод инструкций: 75
        // Строковые константы: "username", "password", "Basic "
        // Вызовы методов: io.netty.handler.proxy.ProxyHandler.<init>, io.netty.handler.codec.http.HttpClientCodec.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.proxy.HttpProxyHandler.codec, io.netty.handler.proxy.HttpProxyHandler.username, io.netty.handler.proxy.HttpProxyHandler.password, io.netty.util.CharsetUtil.UTF_8, io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String protocol() {
        // Байткод инструкций: 2
        // Строковые константы: "http"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String authScheme() {
        // Байткод инструкций: 9
        // Строковые константы: "basic", "none"
        // Доступ к полям: io.netty.handler.proxy.HttpProxyHandler.authorization
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String username() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.proxy.HttpProxyHandler.username
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String password() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.proxy.HttpProxyHandler.password
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void addCodec(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.pipeline, io.netty.channel.ChannelHandlerContext.name, io.netty.channel.ChannelPipeline.addBefore
        // Доступ к полям: io.netty.handler.proxy.HttpProxyHandler.codec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void removeEncoder(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpClientCodec.removeOutboundHandler
        // Доступ к полям: io.netty.handler.proxy.HttpProxyHandler.codec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void removeDecoder(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpClientCodec.removeInboundHandler
        // Доступ к полям: io.netty.handler.proxy.HttpProxyHandler.codec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object newInitialMessage(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 75
        // Строковые константы: ":"
        // Вызовы методов: io.netty.handler.proxy.HttpProxyHandler.destinationAddress, io.netty.handler.codec.http.HttpUtil.formatHostnameForHttp, java.net.InetSocketAddress.getPort, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: io.netty.handler.proxy.HttpProxyHandler.ignoreDefaultPortsInConnectHostHeader, io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http.HttpMethod.CONNECT, io.netty.buffer.Unpooled.EMPTY_BUFFER, io.netty.handler.codec.http.HttpHeaderNames.HOST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean handleResponse(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 59
        // Строковые константы: "too many responses", "missing response", "status: "
        // Вызовы методов: io.netty.handler.proxy.HttpProxyHandler.exceptionMessage, io.netty.handler.proxy.ProxyConnectException.<init>, io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.code, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.proxy.HttpProxyHandler.status
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

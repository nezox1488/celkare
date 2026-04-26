package io.netty.handler.codec.http.cors;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/cors/CorsHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CorsHandler extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private static final java.lang.String ANY_ORIGIN = "*";
    private static final java.lang.String NULL_ORIGIN = "null";
    private io.netty.handler.codec.http.cors.CorsConfig config;
    private io.netty.handler.codec.http.HttpRequest request;
    private final java.util.List configList;
    private boolean isShortCircuit;

    // ========== МЕТОДЫ ==========

    public CorsHandler(io.netty.handler.codec.http.cors.CorsConfig arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "config"
        // Вызовы методов: io.netty.util.internal.ObjectUtil.checkNotNull, java.util.Collections.singletonList, io.netty.handler.codec.http.cors.CorsConfig.isShortCircuit, io.netty.handler.codec.http.cors.CorsHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CorsHandler(java.util.List arg0, boolean arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "configList"
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>, io.netty.util.internal.ObjectUtil.checkNonEmpty
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsHandler.configList, io.netty.handler.codec.http.cors.CorsHandler.isShortCircuit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 48
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.get, io.netty.handler.codec.http.cors.CorsHandler.getForOrigin, io.netty.handler.codec.http.cors.CorsHandler.isPreflightRequest, io.netty.handler.codec.http.cors.CorsHandler.handlePreflight
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsHandler.request, io.netty.handler.codec.http.HttpHeaderNames.ORIGIN, io.netty.handler.codec.http.cors.CorsHandler.config, io.netty.handler.codec.http.cors.CorsHandler.isShortCircuit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handlePreflight(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpRequest arg1) {
        // Байткод инструкций: 49
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.protocolVersion, io.netty.handler.codec.http.DefaultFullHttpResponse.<init>, io.netty.handler.codec.http.cors.CorsHandler.setOrigin, io.netty.handler.codec.http.cors.CorsHandler.setAllowMethods, io.netty.handler.codec.http.cors.CorsHandler.setAllowHeaders
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.OK, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH, io.netty.handler.codec.http.HttpHeaderValues.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setPreflightHeaders(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.cors.CorsConfig.preflightResponseHeaders, io.netty.handler.codec.http.HttpHeaders.add
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsHandler.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.http.cors.CorsConfig getForOrigin(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "null"
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.handler.codec.http.cors.CorsConfig.isAnyOriginSupported, io.netty.handler.codec.http.cors.CorsConfig.origins
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsHandler.configList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean setOrigin(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "null", "Request origin [{}]] was not a..."
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.get, java.lang.String.equals, io.netty.handler.codec.http.cors.CorsConfig.isNullOriginAllowed, io.netty.handler.codec.http.cors.CorsHandler.setNullOrigin и другие...
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsHandler.request, io.netty.handler.codec.http.HttpHeaderNames.ORIGIN, io.netty.handler.codec.http.cors.CorsHandler.config, io.netty.handler.codec.http.cors.CorsHandler.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void echoRequestOrigin(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.get, io.netty.handler.codec.http.cors.CorsHandler.setOrigin
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsHandler.request, io.netty.handler.codec.http.HttpHeaderNames.ORIGIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void setVaryHeader(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.set
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.VARY, io.netty.handler.codec.http.HttpHeaderNames.ORIGIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void setAnyOrigin(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "*"
        // Вызовы методов: io.netty.handler.codec.http.cors.CorsHandler.setOrigin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void setNullOrigin(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "null"
        // Вызовы методов: io.netty.handler.codec.http.cors.CorsHandler.setOrigin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void setOrigin(io.netty.handler.codec.http.HttpResponse arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.set
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.ACCESS_CONTROL_ALLOW_ORIGIN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setAllowCredentials(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "*", "true"
        // Вызовы методов: io.netty.handler.codec.http.cors.CorsConfig.isCredentialsAllowed, io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.get, java.lang.String.equals, io.netty.handler.codec.http.HttpHeaders.set
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsHandler.config, io.netty.handler.codec.http.HttpHeaderNames.ACCESS_CONTROL_ALLOW_ORIGIN, io.netty.handler.codec.http.HttpHeaderNames.ACCESS_CONTROL_ALLOW_CREDENTIALS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean isPreflightRequest(io.netty.handler.codec.http.HttpRequest arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpRequest.method, io.netty.handler.codec.http.HttpMethod.equals, io.netty.handler.codec.http.HttpHeaders.contains
        // Доступ к полям: io.netty.handler.codec.http.HttpMethod.OPTIONS, io.netty.handler.codec.http.HttpHeaderNames.ORIGIN, io.netty.handler.codec.http.HttpHeaderNames.ACCESS_CONTROL_REQUEST_METHOD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void setExposeHeaders(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.cors.CorsConfig.exposedHeaders, java.util.Set.isEmpty, io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.set
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsHandler.config, io.netty.handler.codec.http.HttpHeaderNames.ACCESS_CONTROL_EXPOSE_HEADERS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setAllowMethods(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.cors.CorsConfig.allowedRequestMethods, io.netty.handler.codec.http.HttpHeaders.set
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.ACCESS_CONTROL_ALLOW_METHODS, io.netty.handler.codec.http.cors.CorsHandler.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setAllowHeaders(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.cors.CorsConfig.allowedRequestHeaders, io.netty.handler.codec.http.HttpHeaders.set
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.ACCESS_CONTROL_ALLOW_HEADERS, io.netty.handler.codec.http.cors.CorsHandler.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setMaxAge(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.cors.CorsConfig.maxAge, java.lang.Long.valueOf, io.netty.handler.codec.http.HttpHeaders.set
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.ACCESS_CONTROL_MAX_AGE, io.netty.handler.codec.http.cors.CorsHandler.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.handler.codec.http.cors.CorsConfig.isCorsSupportEnabled, io.netty.handler.codec.http.cors.CorsHandler.setOrigin, io.netty.handler.codec.http.cors.CorsHandler.setAllowCredentials, io.netty.handler.codec.http.cors.CorsHandler.setExposeHeaders, io.netty.channel.ChannelHandlerContext.write
        // Доступ к полям: io.netty.handler.codec.http.cors.CorsHandler.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void forbidden(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpRequest arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.protocolVersion, io.netty.handler.codec.http.DefaultFullHttpResponse.<init>, io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.set, io.netty.util.ReferenceCountUtil.release
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.FORBIDDEN, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH, io.netty.handler.codec.http.HttpHeaderValues.ZERO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void respond(io.netty.channel.ChannelHandlerContext arg0, io.netty.handler.codec.http.HttpRequest arg1, io.netty.handler.codec.http.HttpResponse arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.isKeepAlive, io.netty.handler.codec.http.HttpUtil.setKeepAlive, io.netty.channel.ChannelHandlerContext.writeAndFlush, io.netty.channel.ChannelFuture.addListener
        // Доступ к полям: io.netty.channel.ChannelFutureListener.CLOSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

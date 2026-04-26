package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpServerKeepAliveHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpServerKeepAliveHandler extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private static final java.lang.String MULTIPART_PREFIX = "multipart";
    private boolean persistentConnection;
    private int pendingResponses;

    // ========== МЕТОДЫ ==========

    public HttpServerKeepAliveHandler() {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpServerKeepAliveHandler.persistentConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.isKeepAlive, io.netty.channel.ChannelDuplexHandler.channelRead
        // Доступ к полям: io.netty.handler.codec.http.HttpServerKeepAliveHandler.persistentConnection, io.netty.handler.codec.http.HttpServerKeepAliveHandler.pendingResponses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1, io.netty.channel.ChannelPromise arg2) throws java.lang.Exception {
        // Байткод инструкций: 48
        // Вызовы методов: io.netty.handler.codec.http.HttpServerKeepAliveHandler.trackResponse, io.netty.handler.codec.http.HttpUtil.isKeepAlive, io.netty.handler.codec.http.HttpServerKeepAliveHandler.isSelfDefinedMessageLength, io.netty.handler.codec.http.HttpServerKeepAliveHandler.shouldKeepAlive, io.netty.handler.codec.http.HttpUtil.setKeepAlive
        // Доступ к полям: io.netty.handler.codec.http.HttpServerKeepAliveHandler.pendingResponses, io.netty.handler.codec.http.HttpServerKeepAliveHandler.persistentConnection, io.netty.channel.ChannelFutureListener.CLOSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void trackResponse(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http.HttpServerKeepAliveHandler.isInformational
        // Доступ к полям: io.netty.handler.codec.http.HttpServerKeepAliveHandler.pendingResponses
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean shouldKeepAlive() {
        // Байткод инструкций: 13
        // Доступ к полям: io.netty.handler.codec.http.HttpServerKeepAliveHandler.pendingResponses, io.netty.handler.codec.http.HttpServerKeepAliveHandler.persistentConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isSelfDefinedMessageLength(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.isContentLengthSet, io.netty.handler.codec.http.HttpUtil.isTransferEncodingChunked, io.netty.handler.codec.http.HttpServerKeepAliveHandler.isMultipart, io.netty.handler.codec.http.HttpServerKeepAliveHandler.isInformational, io.netty.handler.codec.http.HttpResponse.status
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.NO_CONTENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isInformational(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.codeClass
        // Доступ к полям: io.netty.handler.codec.http.HttpStatusClass.INFORMATIONAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isMultipart(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "multipart", "multipart"
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.get, java.lang.String.length, java.lang.String.regionMatches
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONTENT_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpServerCodec$HttpServerResponseEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HttpServerCodec$HttpServerResponseEncoder extends io.netty.handler.codec.http.HttpResponseEncoder {

    // ========== ПОЛЯ ==========
    private io.netty.handler.codec.http.HttpMethod method;
    final io.netty.handler.codec.http.HttpServerCodec this$0;

    // ========== МЕТОДЫ ==========

    private HttpServerCodec$HttpServerResponseEncoder(io.netty.handler.codec.http.HttpServerCodec arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseEncoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpServerCodec$HttpServerResponseEncoder.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void sanitizeHeadersBeforeEncode(io.netty.handler.codec.http.HttpResponse arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.codeClass, io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.remove, io.netty.handler.codec.http.HttpResponseEncoder.sanitizeHeadersBeforeEncode
        // Доступ к полям: io.netty.handler.codec.http.HttpServerCodec$HttpServerResponseEncoder.method, io.netty.handler.codec.http.HttpMethod.CONNECT, io.netty.handler.codec.http.HttpStatusClass.SUCCESS, io.netty.handler.codec.http.HttpHeaderNames.TRANSFER_ENCODING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isContentAlwaysEmpty(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.http.HttpServerCodec.access$100, java.util.Queue.poll, io.netty.handler.codec.http.HttpMethod.equals, io.netty.handler.codec.http.HttpResponseEncoder.isContentAlwaysEmpty
        // Доступ к полям: io.netty.handler.codec.http.HttpServerCodec$HttpServerResponseEncoder.this$0, io.netty.handler.codec.http.HttpServerCodec$HttpServerResponseEncoder.method, io.netty.handler.codec.http.HttpMethod.HEAD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean isContentAlwaysEmpty(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpServerCodec$HttpServerResponseEncoder.isContentAlwaysEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void sanitizeHeadersBeforeEncode(io.netty.handler.codec.http.HttpMessage arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpServerCodec$HttpServerResponseEncoder.sanitizeHeadersBeforeEncode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    HttpServerCodec$HttpServerResponseEncoder(io.netty.handler.codec.http.HttpServerCodec arg0, io.netty.handler.codec.http.HttpServerCodec$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpServerCodec$HttpServerResponseEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

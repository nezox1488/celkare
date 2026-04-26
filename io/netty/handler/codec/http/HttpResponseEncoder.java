package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpResponseEncoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpResponseEncoder extends io.netty.handler.codec.http.HttpObjectEncoder {

    // ========== МЕТОДЫ ==========

    public HttpResponseEncoder() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectEncoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean acceptOutboundMessage(java.lang.Object arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.HttpObjectEncoder.acceptOutboundMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void encodeInitialLine(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.http.HttpResponse arg1) throws java.lang.Exception {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.protocolVersion, io.netty.handler.codec.http.HttpVersion.encode, io.netty.buffer.ByteBuf.writeByte, io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void sanitizeHeadersBeforeEncode(io.netty.handler.codec.http.HttpResponse arg0, boolean arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.codeClass, io.netty.handler.codec.http.HttpResponseStatus.code, io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.remove
        // Доступ к полям: io.netty.handler.codec.http.HttpStatusClass.INFORMATIONAL, io.netty.handler.codec.http.HttpResponseStatus.NO_CONTENT, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH, io.netty.handler.codec.http.HttpHeaderNames.TRANSFER_ENCODING, io.netty.handler.codec.http.HttpResponseStatus.RESET_CONTENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isContentAlwaysEmpty(io.netty.handler.codec.http.HttpResponse arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.codeClass, io.netty.handler.codec.http.HttpResponseStatus.code, io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpHeaders.contains
        // Доступ к полям: io.netty.handler.codec.http.HttpStatusClass.INFORMATIONAL, io.netty.handler.codec.http.HttpResponseStatus.SWITCHING_PROTOCOLS, io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_VERSION, io.netty.handler.codec.http.HttpResponseStatus.NO_CONTENT, io.netty.handler.codec.http.HttpResponseStatus.NOT_MODIFIED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void encodeInitialLine(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.http.HttpMessage arg1) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseEncoder.encodeInitialLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isContentAlwaysEmpty(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseEncoder.isContentAlwaysEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void sanitizeHeadersBeforeEncode(io.netty.handler.codec.http.HttpMessage arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseEncoder.sanitizeHeadersBeforeEncode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

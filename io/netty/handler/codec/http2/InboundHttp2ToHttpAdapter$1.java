package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/InboundHttp2ToHttpAdapter$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class InboundHttp2ToHttpAdapter$1 implements io.netty.handler.codec.http2.InboundHttp2ToHttpAdapter$ImmediateSendDetector {

    // ========== МЕТОДЫ ==========

    InboundHttp2ToHttpAdapter$1() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean mustSendImmediately(io.netty.handler.codec.http.FullHttpMessage arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http.FullHttpResponse.status, io.netty.handler.codec.http.HttpResponseStatus.codeClass, io.netty.handler.codec.http.FullHttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.contains
        // Доступ к полям: io.netty.handler.codec.http.HttpStatusClass.INFORMATIONAL, io.netty.handler.codec.http.HttpHeaderNames.EXPECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public io.netty.handler.codec.http.FullHttpMessage copyIfNeeded(io.netty.handler.codec.http.FullHttpMessage arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.Unpooled.buffer, io.netty.handler.codec.http.FullHttpRequest.replace, io.netty.handler.codec.http.FullHttpRequest.headers, io.netty.handler.codec.http.HttpHeaders.remove
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.EXPECT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

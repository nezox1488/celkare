package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpMessageUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HttpMessageUtil {

    // ========== МЕТОДЫ ==========

    static java.lang.StringBuilder appendRequest(java.lang.StringBuilder arg0, io.netty.handler.codec.http.HttpRequest arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.HttpMessageUtil.appendCommon, io.netty.handler.codec.http.HttpMessageUtil.appendInitialLine, io.netty.handler.codec.http.HttpRequest.headers, io.netty.handler.codec.http.HttpMessageUtil.appendHeaders, io.netty.handler.codec.http.HttpMessageUtil.removeLastNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.StringBuilder appendResponse(java.lang.StringBuilder arg0, io.netty.handler.codec.http.HttpResponse arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.HttpMessageUtil.appendCommon, io.netty.handler.codec.http.HttpMessageUtil.appendInitialLine, io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpMessageUtil.appendHeaders, io.netty.handler.codec.http.HttpMessageUtil.removeLastNewLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void appendCommon(java.lang.StringBuilder arg0, io.netty.handler.codec.http.HttpMessage arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "(decodeResult: ", ", version: "
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.http.HttpMessage.decoderResult, io.netty.handler.codec.http.HttpMessage.protocolVersion
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.StringBuilder appendFullRequest(java.lang.StringBuilder arg0, io.netty.handler.codec.http.FullHttpRequest arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http.HttpMessageUtil.appendFullCommon, io.netty.handler.codec.http.HttpMessageUtil.appendInitialLine, io.netty.handler.codec.http.FullHttpRequest.headers, io.netty.handler.codec.http.HttpMessageUtil.appendHeaders, io.netty.handler.codec.http.FullHttpRequest.trailingHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.StringBuilder appendFullResponse(java.lang.StringBuilder arg0, io.netty.handler.codec.http.FullHttpResponse arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http.HttpMessageUtil.appendFullCommon, io.netty.handler.codec.http.HttpMessageUtil.appendInitialLine, io.netty.handler.codec.http.FullHttpResponse.headers, io.netty.handler.codec.http.HttpMessageUtil.appendHeaders, io.netty.handler.codec.http.FullHttpResponse.trailingHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void appendFullCommon(java.lang.StringBuilder arg0, io.netty.handler.codec.http.FullHttpMessage arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "(decodeResult: ", ", version: ", ", content: "
        // Вызовы методов: io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, io.netty.handler.codec.http.FullHttpMessage.decoderResult, io.netty.handler.codec.http.FullHttpMessage.protocolVersion, io.netty.handler.codec.http.FullHttpMessage.content
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendInitialLine(java.lang.StringBuilder arg0, io.netty.handler.codec.http.HttpRequest arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: io.netty.handler.codec.http.HttpRequest.method, java.lang.StringBuilder.append, io.netty.handler.codec.http.HttpRequest.uri, io.netty.handler.codec.http.HttpRequest.protocolVersion
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendInitialLine(java.lang.StringBuilder arg0, io.netty.handler.codec.http.HttpResponse arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http.HttpResponse.protocolVersion, java.lang.StringBuilder.append, io.netty.handler.codec.http.HttpResponse.status
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void appendHeaders(java.lang.StringBuilder arg0, io.netty.handler.codec.http.HttpHeaders arg1) {
        // Байткод инструкций: 34
        // Строковые константы: ": "
        // Вызовы методов: io.netty.handler.codec.http.HttpHeaders.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void removeLastNewLine(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.String.length, java.lang.StringBuilder.setLength
        // Доступ к полям: io.netty.util.internal.StringUtil.NEWLINE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private HttpMessageUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

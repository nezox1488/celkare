package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HttpConversionUtil$Http2ToHttpHeaderTranslator.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class HttpConversionUtil$Http2ToHttpHeaderTranslator {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.http2.CharSequenceMap REQUEST_HEADER_TRANSLATIONS;
    private static final io.netty.handler.codec.http2.CharSequenceMap RESPONSE_HEADER_TRANSLATIONS;
    private final int streamId;
    private final io.netty.handler.codec.http.HttpHeaders output;
    private final io.netty.handler.codec.http2.CharSequenceMap translations;

    // ========== МЕТОДЫ ==========

    HttpConversionUtil$Http2ToHttpHeaderTranslator(int arg0, io.netty.handler.codec.http.HttpHeaders arg1, boolean arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.HttpConversionUtil$Http2ToHttpHeaderTranslator.streamId, io.netty.handler.codec.http2.HttpConversionUtil$Http2ToHttpHeaderTranslator.output, io.netty.handler.codec.http2.HttpConversionUtil$Http2ToHttpHeaderTranslator.REQUEST_HEADER_TRANSLATIONS, io.netty.handler.codec.http2.HttpConversionUtil$Http2ToHttpHeaderTranslator.RESPONSE_HEADER_TRANSLATIONS, io.netty.handler.codec.http2.HttpConversionUtil$Http2ToHttpHeaderTranslator.translations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void translate(java.util.Map$Entry arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 90
        // Строковые константы: "Invalid HTTP/2 header '%s' enc...", "; "
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue, io.netty.handler.codec.http2.CharSequenceMap.get, io.netty.util.AsciiString.of, io.netty.handler.codec.http.HttpHeaders.add и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HttpConversionUtil$Http2ToHttpHeaderTranslator.translations, io.netty.handler.codec.http2.HttpConversionUtil$Http2ToHttpHeaderTranslator.output, io.netty.handler.codec.http2.HttpConversionUtil$Http2ToHttpHeaderTranslator.streamId, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http.HttpHeaderNames.COOKIE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

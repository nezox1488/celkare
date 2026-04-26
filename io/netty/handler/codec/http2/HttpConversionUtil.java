package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/HttpConversionUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class HttpConversionUtil {

    // ========== ПОЛЯ ==========
    private static final io.netty.handler.codec.http2.CharSequenceMap HTTP_TO_HTTP2_HEADER_BLACKLIST;
    public static final io.netty.handler.codec.http.HttpMethod OUT_OF_MESSAGE_SEQUENCE_METHOD;
    public static final java.lang.String OUT_OF_MESSAGE_SEQUENCE_PATH = "";
    public static final io.netty.handler.codec.http.HttpResponseStatus OUT_OF_MESSAGE_SEQUENCE_RETURN_CODE;
    private static final io.netty.util.AsciiString EMPTY_REQUEST_PATH;

    // ========== МЕТОДЫ ==========

    private HttpConversionUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.handler.codec.http.HttpResponseStatus parseStatus(java.lang.CharSequence arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 41
        // Строковые константы: "Invalid HTTP/2 status code '%d...", "Unrecognized HTTP status code ..."
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseStatus.parseLine, io.netty.handler.codec.http.HttpResponseStatus.code, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.SWITCHING_PROTOCOLS, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.FullHttpResponse toFullHttpResponse(int arg0, io.netty.handler.codec.http2.Http2Headers arg1, io.netty.buffer.ByteBufAllocator arg2, boolean arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 44
        // Строковые константы: "HTTP/2 to HTTP/1.x headers con..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers.status, io.netty.handler.codec.http2.HttpConversionUtil.parseStatus, io.netty.buffer.ByteBufAllocator.buffer, io.netty.handler.codec.http.DefaultFullHttpResponse.<init>, io.netty.handler.codec.http2.HttpConversionUtil.addHttp2ToHttpHeaders
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.FullHttpRequest toFullHttpRequest(int arg0, io.netty.handler.codec.http2.Http2Headers arg1, io.netty.buffer.ByteBufAllocator arg2, boolean arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 56
        // Строковые константы: "method header cannot be null i...", "path header cannot be null in ...", "HTTP/2 to HTTP/1.x headers con..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers.method, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.Http2Headers.path, java.lang.CharSequence.toString, io.netty.handler.codec.http.HttpMethod.valueOf и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.HttpRequest toHttpRequest(int arg0, io.netty.handler.codec.http2.Http2Headers arg1, boolean arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 52
        // Строковые константы: "method header cannot be null i...", "path header cannot be null in ...", "HTTP/2 to HTTP/1.x headers con..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers.method, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.handler.codec.http2.Http2Headers.path, java.lang.CharSequence.toString, io.netty.handler.codec.http.HttpMethod.valueOf и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.HttpResponse toHttpResponse(int arg0, io.netty.handler.codec.http2.Http2Headers arg1, boolean arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 40
        // Строковые константы: "HTTP/2 to HTTP/1.x headers con..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2Headers.status, io.netty.handler.codec.http2.HttpConversionUtil.parseStatus, io.netty.handler.codec.http.DefaultHttpResponse.<init>, io.netty.handler.codec.http.HttpResponse.headers, io.netty.handler.codec.http.HttpResponse.protocolVersion
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.HTTP_1_1, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void addHttp2ToHttpHeaders(int arg0, io.netty.handler.codec.http2.Http2Headers arg1, io.netty.handler.codec.http.FullHttpMessage arg2, boolean arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http.FullHttpMessage.trailingHeaders, io.netty.handler.codec.http.FullHttpMessage.headers, io.netty.handler.codec.http.FullHttpMessage.protocolVersion, io.netty.handler.codec.http2.HttpConversionUtil.addHttp2ToHttpHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void addHttp2ToHttpHeaders(int arg0, io.netty.handler.codec.http2.Http2Headers arg1, io.netty.handler.codec.http.HttpHeaders arg2, io.netty.handler.codec.http.HttpVersion arg3, boolean arg4, boolean arg5) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 62
        // Строковые константы: "HTTP/2 to HTTP/1.x headers con..."
        // Вызовы методов: io.netty.handler.codec.http2.HttpConversionUtil$Http2ToHttpHeaderTranslator.<init>, io.netty.handler.codec.http2.Http2Headers.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.handler.codec.http2.HttpConversionUtil$Http2ToHttpHeaderTranslator.translate и другие...
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http.HttpHeaderNames.TRANSFER_ENCODING, io.netty.handler.codec.http.HttpHeaderNames.TRAILER, io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.STREAM_ID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static io.netty.handler.codec.http2.Http2Headers toHttp2Headers(io.netty.handler.codec.http.HttpMessage arg0, boolean arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.size, io.netty.handler.codec.http2.DefaultHttp2Headers.<init>, io.netty.handler.codec.http.HttpRequest.uri, java.net.URI.create и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.HOST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http2.Http2Headers toHttp2Headers(io.netty.handler.codec.http.HttpHeaders arg0, boolean arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http.HttpHeaders.isEmpty, io.netty.handler.codec.http.HttpHeaders.size, io.netty.handler.codec.http2.DefaultHttp2Headers.<init>, io.netty.handler.codec.http2.HttpConversionUtil.toHttp2Headers
        // Доступ к полям: io.netty.handler.codec.http2.EmptyHttp2Headers.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.http2.CharSequenceMap toLowercaseMap(java.util.Iterator arg0, int arg1) {
        // Байткод инструкций: 94
        // Вызовы методов: io.netty.handler.codec.UnsupportedValueConverter.instance, io.netty.handler.codec.http2.CharSequenceMap.<init>, java.util.Iterator.hasNext, java.util.Iterator.next, io.netty.util.AsciiString.of и другие...
        // Доступ к полям: io.netty.util.ByteProcessor.FIND_COMMA, io.netty.util.AsciiString.EMPTY_STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void toHttp2HeadersFilterTE(java.util.Map$Entry arg0, io.netty.handler.codec.http2.Http2Headers arg1) {
        // Байткод инструкций: 53
        // Вызовы методов: java.util.Map$Entry.getValue, io.netty.util.AsciiString.indexOf, io.netty.util.AsciiString.trim, io.netty.util.AsciiString.contentEqualsIgnoreCase, io.netty.handler.codec.http2.Http2Headers.add и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderValues.TRAILERS, io.netty.handler.codec.http.HttpHeaderNames.TE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void toHttp2Headers(io.netty.handler.codec.http.HttpHeaders arg0, io.netty.handler.codec.http2.Http2Headers arg1) {
        // Байткод инструкций: 146
        // Строковые константы: "cookie value is of unexpected ..."
        // Вызовы методов: io.netty.handler.codec.http.HttpHeaders.iteratorCharSequence, io.netty.handler.codec.http.HttpHeaders.valueCharSequenceIterator, io.netty.handler.codec.http2.HttpConversionUtil.toLowercaseMap, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONNECTION, io.netty.handler.codec.http2.HttpConversionUtil.HTTP_TO_HTTP2_HEADER_BLACKLIST, io.netty.handler.codec.http.HttpHeaderNames.TE, io.netty.handler.codec.http.HttpHeaderNames.COOKIE, io.netty.util.ByteProcessor.FIND_SEMI_COLON
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static io.netty.util.AsciiString toHttp2Path(java.net.URI arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: java.net.URI.getRawPath, io.netty.util.internal.StringUtil.length, java.net.URI.getRawQuery, java.net.URI.getRawFragment, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HttpConversionUtil.EMPTY_REQUEST_PATH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void setHttp2Authority(java.lang.String arg0, io.netty.handler.codec.http2.Http2Headers arg1) {
        // Байткод инструкций: 48
        // Строковые константы: "authority: "
        // Вызовы методов: java.lang.String.isEmpty, io.netty.handler.codec.http2.Http2Headers.authority, java.lang.String.indexOf, java.lang.String.length, java.lang.StringBuilder.<init>
        // Доступ к полям: io.netty.util.AsciiString.EMPTY_STRING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void setHttp2Scheme(io.netty.handler.codec.http.HttpHeaders arg0, java.net.URI arg1, io.netty.handler.codec.http2.Http2Headers arg2) {
        // Байткод инструкций: 59
        // Строковые константы: ":scheme must be specified. see..."
        // Вызовы методов: java.net.URI.getScheme, io.netty.util.AsciiString.<init>, io.netty.handler.codec.http2.Http2Headers.scheme, io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.text, io.netty.handler.codec.http.HttpHeaders.get и другие...
        // Доступ к полям: io.netty.handler.codec.http2.HttpConversionUtil$ExtensionHeaderNames.SCHEME, io.netty.handler.codec.http.HttpScheme.HTTPS, io.netty.handler.codec.http.HttpScheme.HTTP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpUtil.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class HttpUtil {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.AsciiString CHARSET_EQUALS;
    private static final io.netty.util.AsciiString SEMICOLON;

    // ========== МЕТОДЫ ==========

    private HttpUtil() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isOriginForm(java.net.URI arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.net.URI.getScheme, java.net.URI.getSchemeSpecificPart, java.net.URI.getHost, java.net.URI.getAuthority
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isAsteriskForm(java.net.URI arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "*"
        // Вызовы методов: java.net.URI.getPath, java.lang.String.equals, java.net.URI.getScheme, java.net.URI.getSchemeSpecificPart, java.net.URI.getHost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isKeepAlive(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.get, io.netty.util.AsciiString.contentEqualsIgnoreCase, io.netty.handler.codec.http.HttpMessage.protocolVersion, io.netty.handler.codec.http.HttpVersion.isKeepAliveDefault
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONNECTION, io.netty.handler.codec.http.HttpHeaderValues.CLOSE, io.netty.handler.codec.http.HttpHeaderValues.KEEP_ALIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setKeepAlive(io.netty.handler.codec.http.HttpMessage arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpMessage.protocolVersion, io.netty.handler.codec.http.HttpUtil.setKeepAlive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setKeepAlive(io.netty.handler.codec.http.HttpHeaders arg0, io.netty.handler.codec.http.HttpVersion arg1, boolean arg2) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.codec.http.HttpVersion.isKeepAliveDefault, io.netty.handler.codec.http.HttpHeaders.remove, io.netty.handler.codec.http.HttpHeaders.set
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONNECTION, io.netty.handler.codec.http.HttpHeaderValues.CLOSE, io.netty.handler.codec.http.HttpHeaderValues.KEEP_ALIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static long getContentLength(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "header not found: "
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.get, java.lang.Long.parseLong, io.netty.handler.codec.http.HttpUtil.getWebSocketContentLength, java.lang.StringBuilder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long getContentLength(io.netty.handler.codec.http.HttpMessage arg0, long arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.get, java.lang.Long.parseLong, io.netty.handler.codec.http.HttpUtil.getWebSocketContentLength
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static int getContentLength(io.netty.handler.codec.http.HttpMessage arg0, int arg1) {
        // Байткод инструкций: 8
        // Числовые константы: 2147483647
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.getContentLength, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getWebSocketContentLength(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpRequest.method, io.netty.handler.codec.http.HttpMethod.equals, io.netty.handler.codec.http.HttpHeaders.contains, io.netty.handler.codec.http.HttpResponse.status и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpMethod.GET, io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_KEY1, io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_KEY2, io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_ORIGIN, io.netty.handler.codec.http.HttpHeaderNames.SEC_WEBSOCKET_LOCATION
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void setContentLength(io.netty.handler.codec.http.HttpMessage arg0, long arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, java.lang.Long.valueOf, io.netty.handler.codec.http.HttpHeaders.set
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isContentLengthSet(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.contains
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean is100ContinueExpected(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.isExpectHeaderValid, io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.get, io.netty.util.AsciiString.toString, java.lang.String.equalsIgnoreCase
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.EXPECT, io.netty.handler.codec.http.HttpHeaderValues.CONTINUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isUnsupportedExpectation(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.isExpectHeaderValid, io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.get, io.netty.util.AsciiString.toString, java.lang.String.equalsIgnoreCase
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.EXPECT, io.netty.handler.codec.http.HttpHeaderValues.CONTINUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isExpectHeaderValid(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.protocolVersion, io.netty.handler.codec.http.HttpVersion.compareTo
        // Доступ к полям: io.netty.handler.codec.http.HttpVersion.HTTP_1_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void set100ContinueExpected(io.netty.handler.codec.http.HttpMessage arg0, boolean arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.set, io.netty.handler.codec.http.HttpHeaders.remove
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.EXPECT, io.netty.handler.codec.http.HttpHeaderValues.CONTINUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isTransferEncodingChunked(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.contains
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.TRANSFER_ENCODING, io.netty.handler.codec.http.HttpHeaderValues.CHUNKED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void setTransferEncodingChunked(io.netty.handler.codec.http.HttpMessage arg0, boolean arg1) {
        // Байткод инструкций: 68
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.set, io.netty.handler.codec.http.HttpHeaders.remove, io.netty.handler.codec.http.HttpHeaders.getAll, java.util.List.isEmpty и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.TRANSFER_ENCODING, io.netty.handler.codec.http.HttpHeaderValues.CHUNKED, io.netty.handler.codec.http.HttpHeaderNames.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.nio.charset.Charset getCharset(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.getCharset
        // Доступ к полям: io.netty.util.CharsetUtil.ISO_8859_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.charset.Charset getCharset(java.lang.CharSequence arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.getCharset
        // Доступ к полям: io.netty.util.CharsetUtil.ISO_8859_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.charset.Charset getCharset(io.netty.handler.codec.http.HttpMessage arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.get, io.netty.handler.codec.http.HttpUtil.getCharset
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONTENT_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.charset.Charset getCharset(java.lang.CharSequence arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 23
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.getCharsetAsSequence, java.lang.CharSequence.toString, java.nio.charset.Charset.forName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence getCharsetAsString(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpUtil.getCharsetAsSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence getCharsetAsSequence(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.get, io.netty.handler.codec.http.HttpUtil.getCharsetAsSequence
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONTENT_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence getCharsetAsSequence(java.lang.CharSequence arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "contentTypeValue"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.AsciiString.indexOfIgnoreCaseAscii, io.netty.util.AsciiString.length, java.lang.CharSequence.length, java.lang.CharSequence.subSequence
        // Доступ к полям: io.netty.handler.codec.http.HttpUtil.CHARSET_EQUALS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence getMimeType(io.netty.handler.codec.http.HttpMessage arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.HttpMessage.headers, io.netty.handler.codec.http.HttpHeaders.get, io.netty.handler.codec.http.HttpUtil.getMimeType
        // Доступ к полям: io.netty.handler.codec.http.HttpHeaderNames.CONTENT_TYPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.CharSequence getMimeType(java.lang.CharSequence arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "contentTypeValue"
        // Вызовы методов: java.lang.NullPointerException.<init>, io.netty.util.AsciiString.indexOfIgnoreCaseAscii, java.lang.CharSequence.subSequence, java.lang.CharSequence.length
        // Доступ к полям: io.netty.handler.codec.http.HttpUtil.SEMICOLON
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String formatHostnameForHttp(java.net.InetSocketAddress arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "[", "]"
        // Вызовы методов: io.netty.util.NetUtil.getHostname, io.netty.util.NetUtil.isValidIpV6Address, java.net.InetSocketAddress.isUnresolved, java.net.InetSocketAddress.getAddress, io.netty.util.NetUtil.toAddressString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

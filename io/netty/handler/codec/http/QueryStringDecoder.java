package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/QueryStringDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class QueryStringDecoder {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_MAX_PARAMS = 1024;
    private final java.nio.charset.Charset charset;
    private final java.lang.String uri;
    private final int maxParams;
    private int pathEndIdx;
    private java.lang.String path;
    private java.util.Map params;

    // ========== МЕТОДЫ ==========

    public QueryStringDecoder(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QueryStringDecoder(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QueryStringDecoder(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QueryStringDecoder(java.lang.String arg0, java.nio.charset.Charset arg1, boolean arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QueryStringDecoder(java.lang.String arg0, java.nio.charset.Charset arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 29
        // Строковые константы: "uri", "charset", "maxParams"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull, io.netty.util.internal.ObjectUtil.checkPositive
        // Доступ к полям: io.netty.handler.codec.http.QueryStringDecoder.uri, io.netty.handler.codec.http.QueryStringDecoder.charset, io.netty.handler.codec.http.QueryStringDecoder.maxParams, io.netty.handler.codec.http.QueryStringDecoder.pathEndIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QueryStringDecoder(java.net.URI arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.<init>
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QueryStringDecoder(java.net.URI arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public QueryStringDecoder(java.net.URI arg0, java.nio.charset.Charset arg1, int arg2) {
        // Байткод инструкций: 47
        // Строковые константы: "", "charset", "maxParams"
        // Вызовы методов: java.lang.Object.<init>, java.net.URI.getRawPath, java.net.URI.getRawQuery, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // Доступ к полям: io.netty.handler.codec.http.QueryStringDecoder.uri, io.netty.handler.codec.http.QueryStringDecoder.charset, io.netty.handler.codec.http.QueryStringDecoder.maxParams, io.netty.handler.codec.http.QueryStringDecoder.pathEndIdx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String uri() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.QueryStringDecoder.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String path() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.pathEndIdx, io.netty.handler.codec.http.QueryStringDecoder.decodeComponent
        // Доступ к полям: io.netty.handler.codec.http.QueryStringDecoder.path, io.netty.handler.codec.http.QueryStringDecoder.uri, io.netty.handler.codec.http.QueryStringDecoder.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map parameters() {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.pathEndIdx, io.netty.handler.codec.http.QueryStringDecoder.decodeParams
        // Доступ к полям: io.netty.handler.codec.http.QueryStringDecoder.params, io.netty.handler.codec.http.QueryStringDecoder.uri, io.netty.handler.codec.http.QueryStringDecoder.charset, io.netty.handler.codec.http.QueryStringDecoder.maxParams
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String rawPath() {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.pathEndIdx, java.lang.String.substring
        // Доступ к полям: io.netty.handler.codec.http.QueryStringDecoder.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String rawQuery() {
        // Байткод инструкций: 19
        // Строковые константы: ""
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.pathEndIdx, java.lang.String.length, java.lang.String.substring
        // Доступ к полям: io.netty.handler.codec.http.QueryStringDecoder.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int pathEndIdx() {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.findPathEndIndex
        // Доступ к полям: io.netty.handler.codec.http.QueryStringDecoder.pathEndIdx, io.netty.handler.codec.http.QueryStringDecoder.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.util.Map decodeParams(java.lang.String arg0, int arg1, java.nio.charset.Charset arg2, int arg3) {
        // Байткод инструкций: 88
        // Вызовы методов: java.lang.String.length, java.util.Collections.emptyMap, java.lang.String.charAt, java.util.LinkedHashMap.<init>, io.netty.handler.codec.http.QueryStringDecoder.addParam и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean addParam(java.lang.String arg0, int arg1, int arg2, int arg3, java.util.Map arg4, java.nio.charset.Charset arg5) {
        // Байткод инструкций: 54
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.decodeComponent, java.util.Map.get, java.util.ArrayList.<init>, java.util.Map.put, java.util.List.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static java.lang.String decodeComponent(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.QueryStringDecoder.decodeComponent
        // Доступ к полям: io.netty.handler.codec.http.HttpConstants.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String decodeComponent(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 13
        // Строковые константы: ""
        // Вызовы методов: java.lang.String.length, io.netty.handler.codec.http.QueryStringDecoder.decodeComponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String decodeComponent(java.lang.String arg0, int arg1, int arg2, java.nio.charset.Charset arg3, boolean arg4) {
        // Байткод инструкций: 197
        // Строковые константы: "", "unterminated escape sequence a...", " of: "
        // Вызовы методов: java.lang.String.charAt, java.lang.String.substring, io.netty.util.CharsetUtil.decoder, java.nio.ByteBuffer.allocate, java.nio.CharBuffer.allocate и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int findPathEndIndex(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

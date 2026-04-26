package org.apache.http.client.utils;

// Декомпилировано с демаппингом из: org/apache/http/client/utils/URLEncodedUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class URLEncodedUtils {

    // ========== ПОЛЯ ==========
    public static final java.lang.String CONTENT_TYPE = "application/x-www-form-urlencoded";
    private static final char QP_SEP_A = 38;
    private static final char QP_SEP_S = 59;
    private static final java.lang.String NAME_VALUE_SEPARATOR = "=";
    private static final char[] QP_SEPS;
    private static final java.lang.String QP_SEP_PATTERN;
    private static final java.util.BitSet UNRESERVED;
    private static final java.util.BitSet PUNCT;
    private static final java.util.BitSet USERINFO;
    private static final java.util.BitSet PATHSAFE;
    private static final java.util.BitSet URIC;
    private static final java.util.BitSet RESERVED;
    private static final java.util.BitSet URLENCODER;
    private static final int RADIX = 16;

    // ========== МЕТОДЫ ==========

    public URLEncodedUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List parse(java.net.URI arg0, java.lang.String arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.net.URI.getRawQuery, java.lang.String.length, java.util.ArrayList.<init>, java.util.Scanner.<init>, org.apache.http.client.utils.URLEncodedUtils.parse
        // Доступ к полям: org.apache.http.client.utils.URLEncodedUtils.QP_SEP_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List parse(org.apache.http.HttpEntity arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "application/x-www-form-urlenco..."
        // Вызовы методов: org.apache.http.entity.ContentType.get, org.apache.http.entity.ContentType.getMimeType, java.lang.String.equalsIgnoreCase, org.apache.http.util.EntityUtils.toString, java.lang.String.length
        // Доступ к полям: org.apache.http.Consts.ASCII, org.apache.http.protocol.HTTP.DEF_CONTENT_CHARSET, org.apache.http.client.utils.URLEncodedUtils.QP_SEPS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static boolean isEncoded(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "application/x-www-form-urlenco..."
        // Вызовы методов: org.apache.http.HttpEntity.getContentType, org.apache.http.Header.getElements, org.apache.http.HeaderElement.getName, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void parse(java.util.List arg0, java.util.Scanner arg1, java.lang.String arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.parse
        // Доступ к полям: org.apache.http.client.utils.URLEncodedUtils.QP_SEP_PATTERN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void parse(java.util.List arg0, java.util.Scanner arg1, java.lang.String arg2, java.lang.String arg3) {
        // Байткод инструкций: 58
        // Строковые константы: "="
        // Вызовы методов: java.util.Scanner.useDelimiter, java.util.Scanner.hasNext, java.util.Scanner.next, java.lang.String.indexOf, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List parse(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.parse
        // Доступ к полям: org.apache.http.client.utils.URLEncodedUtils.QP_SEPS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List parse(java.lang.String arg0, java.nio.charset.Charset arg1, char[] arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.util.Collections.emptyList, java.lang.String.length, org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, org.apache.http.util.CharArrayBuffer.length и другие...
        // Доступ к полям: org.apache.http.message.BasicHeaderValueParser.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String format(java.util.List arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String format(java.util.List arg0, char arg1, java.lang.String arg2) {
        // Байткод инструкций: 53
        // Строковые константы: "="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.NameValuePair.getName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String format(java.lang.Iterable arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String format(java.lang.Iterable arg0, char arg1, java.nio.charset.Charset arg2) {
        // Байткод инструкций: 53
        // Строковые константы: "="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.Iterable.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.NameValuePair.getName и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String urlEncode(java.lang.String arg0, java.nio.charset.Charset arg1, java.util.BitSet arg2, boolean arg3) {
        // Байткод инструкций: 78
        // Строковые константы: "%"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.nio.charset.Charset.encode, java.nio.ByteBuffer.hasRemaining, java.nio.ByteBuffer.get, java.util.BitSet.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String urlDecode(java.lang.String arg0, java.nio.charset.Charset arg1, boolean arg2) {
        // Байткод инструкций: 101
        // Вызовы методов: java.lang.String.length, java.nio.ByteBuffer.allocate, java.nio.CharBuffer.wrap, java.nio.CharBuffer.hasRemaining, java.nio.CharBuffer.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String decodeFormFields(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.http.client.utils.URLEncodedUtils.urlDecode
        // Доступ к полям: org.apache.http.Consts.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String decodeFormFields(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.urlDecode
        // Доступ к полям: org.apache.http.Consts.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String encodeFormFields(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.charset.Charset.forName, org.apache.http.client.utils.URLEncodedUtils.urlEncode
        // Доступ к полям: org.apache.http.Consts.UTF_8, org.apache.http.client.utils.URLEncodedUtils.URLENCODER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String encodeFormFields(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.urlEncode
        // Доступ к полям: org.apache.http.Consts.UTF_8, org.apache.http.client.utils.URLEncodedUtils.URLENCODER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String encUserInfo(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.urlEncode
        // Доступ к полям: org.apache.http.client.utils.URLEncodedUtils.USERINFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String encUric(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.urlEncode
        // Доступ к полям: org.apache.http.client.utils.URLEncodedUtils.URIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String encPath(java.lang.String arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.utils.URLEncodedUtils.urlEncode
        // Доступ к полям: org.apache.http.client.utils.URLEncodedUtils.PATHSAFE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

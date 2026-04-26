package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/HttpResponseStatus.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class HttpResponseStatus implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    public static final io.netty.handler.codec.http.HttpResponseStatus CONTINUE;
    public static final io.netty.handler.codec.http.HttpResponseStatus SWITCHING_PROTOCOLS;
    public static final io.netty.handler.codec.http.HttpResponseStatus PROCESSING;
    public static final io.netty.handler.codec.http.HttpResponseStatus OK;
    public static final io.netty.handler.codec.http.HttpResponseStatus CREATED;
    public static final io.netty.handler.codec.http.HttpResponseStatus ACCEPTED;
    public static final io.netty.handler.codec.http.HttpResponseStatus NON_AUTHORITATIVE_INFORMATION;
    public static final io.netty.handler.codec.http.HttpResponseStatus NO_CONTENT;
    public static final io.netty.handler.codec.http.HttpResponseStatus RESET_CONTENT;
    public static final io.netty.handler.codec.http.HttpResponseStatus PARTIAL_CONTENT;
    public static final io.netty.handler.codec.http.HttpResponseStatus MULTI_STATUS;
    public static final io.netty.handler.codec.http.HttpResponseStatus MULTIPLE_CHOICES;
    public static final io.netty.handler.codec.http.HttpResponseStatus MOVED_PERMANENTLY;
    public static final io.netty.handler.codec.http.HttpResponseStatus FOUND;
    public static final io.netty.handler.codec.http.HttpResponseStatus SEE_OTHER;
    public static final io.netty.handler.codec.http.HttpResponseStatus NOT_MODIFIED;
    public static final io.netty.handler.codec.http.HttpResponseStatus USE_PROXY;
    public static final io.netty.handler.codec.http.HttpResponseStatus TEMPORARY_REDIRECT;
    public static final io.netty.handler.codec.http.HttpResponseStatus PERMANENT_REDIRECT;
    public static final io.netty.handler.codec.http.HttpResponseStatus BAD_REQUEST;
    public static final io.netty.handler.codec.http.HttpResponseStatus UNAUTHORIZED;
    public static final io.netty.handler.codec.http.HttpResponseStatus PAYMENT_REQUIRED;
    public static final io.netty.handler.codec.http.HttpResponseStatus FORBIDDEN;
    public static final io.netty.handler.codec.http.HttpResponseStatus NOT_FOUND;
    public static final io.netty.handler.codec.http.HttpResponseStatus METHOD_NOT_ALLOWED;
    public static final io.netty.handler.codec.http.HttpResponseStatus NOT_ACCEPTABLE;
    public static final io.netty.handler.codec.http.HttpResponseStatus PROXY_AUTHENTICATION_REQUIRED;
    public static final io.netty.handler.codec.http.HttpResponseStatus REQUEST_TIMEOUT;
    public static final io.netty.handler.codec.http.HttpResponseStatus CONFLICT;
    public static final io.netty.handler.codec.http.HttpResponseStatus GONE;
    public static final io.netty.handler.codec.http.HttpResponseStatus LENGTH_REQUIRED;
    public static final io.netty.handler.codec.http.HttpResponseStatus PRECONDITION_FAILED;
    public static final io.netty.handler.codec.http.HttpResponseStatus REQUEST_ENTITY_TOO_LARGE;
    public static final io.netty.handler.codec.http.HttpResponseStatus REQUEST_URI_TOO_LONG;
    public static final io.netty.handler.codec.http.HttpResponseStatus UNSUPPORTED_MEDIA_TYPE;
    public static final io.netty.handler.codec.http.HttpResponseStatus REQUESTED_RANGE_NOT_SATISFIABLE;
    public static final io.netty.handler.codec.http.HttpResponseStatus EXPECTATION_FAILED;
    public static final io.netty.handler.codec.http.HttpResponseStatus MISDIRECTED_REQUEST;
    public static final io.netty.handler.codec.http.HttpResponseStatus UNPROCESSABLE_ENTITY;
    public static final io.netty.handler.codec.http.HttpResponseStatus LOCKED;
    public static final io.netty.handler.codec.http.HttpResponseStatus FAILED_DEPENDENCY;
    public static final io.netty.handler.codec.http.HttpResponseStatus UNORDERED_COLLECTION;
    public static final io.netty.handler.codec.http.HttpResponseStatus UPGRADE_REQUIRED;
    public static final io.netty.handler.codec.http.HttpResponseStatus PRECONDITION_REQUIRED;
    public static final io.netty.handler.codec.http.HttpResponseStatus TOO_MANY_REQUESTS;
    public static final io.netty.handler.codec.http.HttpResponseStatus REQUEST_HEADER_FIELDS_TOO_LARGE;
    public static final io.netty.handler.codec.http.HttpResponseStatus INTERNAL_SERVER_ERROR;
    public static final io.netty.handler.codec.http.HttpResponseStatus NOT_IMPLEMENTED;
    public static final io.netty.handler.codec.http.HttpResponseStatus BAD_GATEWAY;
    public static final io.netty.handler.codec.http.HttpResponseStatus SERVICE_UNAVAILABLE;
    public static final io.netty.handler.codec.http.HttpResponseStatus GATEWAY_TIMEOUT;
    public static final io.netty.handler.codec.http.HttpResponseStatus HTTP_VERSION_NOT_SUPPORTED;
    public static final io.netty.handler.codec.http.HttpResponseStatus VARIANT_ALSO_NEGOTIATES;
    public static final io.netty.handler.codec.http.HttpResponseStatus INSUFFICIENT_STORAGE;
    public static final io.netty.handler.codec.http.HttpResponseStatus NOT_EXTENDED;
    public static final io.netty.handler.codec.http.HttpResponseStatus NETWORK_AUTHENTICATION_REQUIRED;
    private final int code;
    private final io.netty.util.AsciiString codeAsText;
    private io.netty.handler.codec.http.HttpStatusClass codeClass;
    private final java.lang.String reasonPhrase;
    private final byte[] bytes;

    // ========== МЕТОДЫ ==========

    private static io.netty.handler.codec.http.HttpResponseStatus newStatus(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseStatus.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.HttpResponseStatus valueOf(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseStatus.valueOf0, io.netty.handler.codec.http.HttpResponseStatus.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static io.netty.handler.codec.http.HttpResponseStatus valueOf0(int arg0) {
        // Байткод инструкций: 173
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.CONTINUE, io.netty.handler.codec.http.HttpResponseStatus.SWITCHING_PROTOCOLS, io.netty.handler.codec.http.HttpResponseStatus.PROCESSING, io.netty.handler.codec.http.HttpResponseStatus.OK, io.netty.handler.codec.http.HttpResponseStatus.CREATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.HttpResponseStatus valueOf(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseStatus.valueOf0, io.netty.handler.codec.http.HttpResponseStatus.reasonPhrase, java.lang.String.contentEquals, io.netty.handler.codec.http.HttpResponseStatus.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.HttpResponseStatus parseLine(java.lang.CharSequence arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseStatus.parseLine, java.lang.CharSequence.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.HttpResponseStatus parseLine(java.lang.String arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "malformed status line: "
        // Вызовы методов: java.lang.String.indexOf, java.lang.Integer.parseInt, io.netty.handler.codec.http.HttpResponseStatus.valueOf, java.lang.String.substring, java.lang.StringBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static io.netty.handler.codec.http.HttpResponseStatus parseLine(io.netty.util.AsciiString arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "malformed status line: "
        // Вызовы методов: io.netty.util.AsciiString.forEachByte, io.netty.util.AsciiString.parseInt, io.netty.handler.codec.http.HttpResponseStatus.valueOf, io.netty.util.AsciiString.toString, java.lang.StringBuilder.<init>
        // Доступ к полям: io.netty.util.ByteProcessor.FIND_ASCII_SPACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private HttpResponseStatus(int arg0) {
        // Байткод инструкций: 19
        // Строковые константы: " ("
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.handler.codec.http.HttpStatusClass.valueOf, io.netty.handler.codec.http.HttpStatusClass.defaultReasonPhrase, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpResponseStatus(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseStatus.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private HttpResponseStatus(int arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 95
        // Строковые константы: "code: ", " (expected: 0+)", "reasonPhrase" и еще 1
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.code, io.netty.handler.codec.http.HttpResponseStatus.codeAsText, io.netty.handler.codec.http.HttpResponseStatus.reasonPhrase, io.netty.util.CharsetUtil.US_ASCII, io.netty.handler.codec.http.HttpResponseStatus.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int code() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public io.netty.util.AsciiString codeAsText() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.codeAsText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String reasonPhrase() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.reasonPhrase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpStatusClass codeClass() {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.handler.codec.http.HttpStatusClass.valueOf
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.codeClass, io.netty.handler.codec.http.HttpResponseStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareTo(io.netty.handler.codec.http.HttpResponseStatus arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseStatus.code
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.reasonPhrase, io.netty.handler.codec.http.HttpResponseStatus.codeAsText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void encode(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.ByteBufUtil.copy, io.netty.buffer.ByteBuf.writeByte, io.netty.buffer.ByteBuf.writeCharSequence, io.netty.buffer.ByteBuf.writeBytes
        // Доступ к полям: io.netty.handler.codec.http.HttpResponseStatus.bytes, io.netty.handler.codec.http.HttpResponseStatus.codeAsText, io.netty.handler.codec.http.HttpResponseStatus.reasonPhrase, io.netty.util.CharsetUtil.US_ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http.HttpResponseStatus.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

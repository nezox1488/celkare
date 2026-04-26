package io.netty.handler.codec.http;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/DefaultHttpRequest.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttpRequest extends io.netty.handler.codec.http.DefaultHttpMessage implements io.netty.handler.codec.http.HttpRequest {

    // ========== ПОЛЯ ==========
    private static final int HASH_CODE_PRIME = 31;
    private io.netty.handler.codec.http.HttpMethod method;
    private java.lang.String uri;

    // ========== МЕТОДЫ ==========

    public DefaultHttpRequest(io.netty.handler.codec.http.HttpVersion arg0, io.netty.handler.codec.http.HttpMethod arg1, java.lang.String arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpRequest.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpRequest(io.netty.handler.codec.http.HttpVersion arg0, io.netty.handler.codec.http.HttpMethod arg1, java.lang.String arg2, boolean arg3) {
        // Байткод инструкций: 18
        // Строковые константы: "method", "uri"
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpMessage.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpRequest.method, io.netty.handler.codec.http.DefaultHttpRequest.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttpRequest(io.netty.handler.codec.http.HttpVersion arg0, io.netty.handler.codec.http.HttpMethod arg1, java.lang.String arg2, io.netty.handler.codec.http.HttpHeaders arg3) {
        // Байткод инструкций: 17
        // Строковые константы: "method", "uri"
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpMessage.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpRequest.method, io.netty.handler.codec.http.DefaultHttpRequest.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http.HttpMethod getMethod() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpRequest.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpMethod method() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpRequest.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getUri() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpRequest.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String uri() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpRequest.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpRequest setMethod(io.netty.handler.codec.http.HttpMethod arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "method"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpRequest.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpRequest setUri(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "uri"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpRequest.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpRequest setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpMessage.setProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 27
        // Вызовы методов: io.netty.handler.codec.http.HttpMethod.hashCode, java.lang.String.hashCode, io.netty.handler.codec.http.DefaultHttpMessage.hashCode
        // Доступ к полям: io.netty.handler.codec.http.DefaultHttpRequest.method, io.netty.handler.codec.http.DefaultHttpRequest.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpRequest.method, io.netty.handler.codec.http.HttpMethod.equals, io.netty.handler.codec.http.DefaultHttpRequest.uri, java.lang.String.equalsIgnoreCase, io.netty.handler.codec.http.DefaultHttpMessage.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.handler.codec.http.HttpMessageUtil.appendRequest, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http.HttpMessage setProtocolVersion(io.netty.handler.codec.http.HttpVersion arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http.DefaultHttpRequest.setProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

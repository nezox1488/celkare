package org.apache.http.client.methods;

// Декомпилировано с демаппингом из: org/apache/http/client/methods/HttpRequestWrapper.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpRequestWrapper extends org.apache.http.message.AbstractHttpMessage implements org.apache.http.client.methods.HttpUriRequest {

    // ========== ПОЛЯ ==========
    private final org.apache.http.HttpRequest original;
    private final java.lang.String method;
    private org.apache.http.ProtocolVersion version;
    private java.net.URI uri;

    // ========== МЕТОДЫ ==========

    private HttpRequestWrapper(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.http.message.AbstractHttpMessage.<init>, org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getProtocolVersion, org.apache.http.RequestLine.getMethod, org.apache.http.client.methods.HttpUriRequest.getURI
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper.original, org.apache.http.client.methods.HttpRequestWrapper.version, org.apache.http.client.methods.HttpRequestWrapper.method, org.apache.http.client.methods.HttpRequestWrapper.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.ProtocolVersion getProtocolVersion() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.HttpRequest.getProtocolVersion
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper.version, org.apache.http.client.methods.HttpRequestWrapper.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setProtocolVersion(org.apache.http.ProtocolVersion arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.URI getURI() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setURI(java.net.URI arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getMethod() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void abort() throws java.lang.UnsupportedOperationException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAborted() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.RequestLine getRequestLine() {
        // Байткод инструкций: 35
        // Строковые константы: "/"
        // Вызовы методов: java.net.URI.toASCIIString, org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getUri, java.lang.String.length, org.apache.http.client.methods.HttpRequestWrapper.getProtocolVersion
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper.uri, org.apache.http.client.methods.HttpRequestWrapper.original, org.apache.http.client.methods.HttpRequestWrapper.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpRequest getOriginal() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: " "
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.http.client.methods.HttpRequestWrapper.getRequestLine, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.methods.HttpRequestWrapper wrap(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.http.client.methods.HttpRequestWrapper$HttpEntityEnclosingRequestWrapper.<init>, org.apache.http.client.methods.HttpRequestWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.params.HttpParams getParams() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.HttpRequest.getParams, org.apache.http.params.HttpParams.copy
        // Доступ к полям: org.apache.http.client.methods.HttpRequestWrapper.params, org.apache.http.client.methods.HttpRequestWrapper.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    HttpRequestWrapper(org.apache.http.HttpRequest arg0, org.apache.http.client.methods.HttpRequestWrapper$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.client.methods.HttpRequestWrapper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

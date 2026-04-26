package org.apache.http.client.methods;

// Декомпилировано с демаппингом из: org/apache/http/client/methods/RequestBuilder.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RequestBuilder {

    // ========== ПОЛЯ ==========
    private java.lang.String method;
    private org.apache.http.ProtocolVersion version;
    private java.net.URI uri;
    private org.apache.http.message.HeaderGroup headergroup;
    private org.apache.http.HttpEntity entity;
    private java.util.LinkedList parameters;
    private org.apache.http.client.config.RequestConfig config;

    // ========== МЕТОДЫ ==========

    RequestBuilder(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    RequestBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.client.methods.RequestBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.http.client.methods.RequestBuilder create(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "HTTP method"
        // Вызовы методов: org.apache.http.util.Args.notBlank, org.apache.http.client.methods.RequestBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.methods.RequestBuilder get() {
        // Байткод инструкций: 5
        // Строковые константы: "GET"
        // Вызовы методов: org.apache.http.client.methods.RequestBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.methods.RequestBuilder head() {
        // Байткод инструкций: 5
        // Строковые константы: "HEAD"
        // Вызовы методов: org.apache.http.client.methods.RequestBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.methods.RequestBuilder post() {
        // Байткод инструкций: 5
        // Строковые константы: "POST"
        // Вызовы методов: org.apache.http.client.methods.RequestBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.methods.RequestBuilder put() {
        // Байткод инструкций: 5
        // Строковые константы: "PUT"
        // Вызовы методов: org.apache.http.client.methods.RequestBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.methods.RequestBuilder delete() {
        // Байткод инструкций: 5
        // Строковые константы: "DELETE"
        // Вызовы методов: org.apache.http.client.methods.RequestBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.methods.RequestBuilder trace() {
        // Байткод инструкций: 5
        // Строковые константы: "TRACE"
        // Вызовы методов: org.apache.http.client.methods.RequestBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.methods.RequestBuilder options() {
        // Байткод инструкций: 5
        // Строковые константы: "OPTIONS"
        // Вызовы методов: org.apache.http.client.methods.RequestBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.client.methods.RequestBuilder copy(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "HTTP request"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.methods.RequestBuilder.<init>, org.apache.http.client.methods.RequestBuilder.doCopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.http.client.methods.RequestBuilder doCopy(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getMethod, org.apache.http.RequestLine.getProtocolVersion, org.apache.http.client.methods.HttpUriRequest.getURI, java.net.URI.create и другие...
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.method, org.apache.http.client.methods.RequestBuilder.version, org.apache.http.client.methods.RequestBuilder.uri, org.apache.http.client.methods.RequestBuilder.headergroup, org.apache.http.client.methods.RequestBuilder.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getMethod() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.ProtocolVersion getVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder setVersion(org.apache.http.ProtocolVersion arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.URI getUri() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder setUri(java.net.URI arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder setUri(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.net.URI.create
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header getFirstHeader(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.message.HeaderGroup.getFirstHeader
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header getLastHeader(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.message.HeaderGroup.getLastHeader
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header[] getHeaders(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.message.HeaderGroup.getHeaders
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder addHeader(org.apache.http.Header arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.message.HeaderGroup.<init>, org.apache.http.message.HeaderGroup.addHeader
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder addHeader(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.http.message.HeaderGroup.<init>, org.apache.http.message.BasicHeader.<init>, org.apache.http.message.HeaderGroup.addHeader
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder removeHeader(org.apache.http.Header arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.message.HeaderGroup.<init>, org.apache.http.message.HeaderGroup.removeHeader
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder removeHeaders(java.lang.String arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.http.message.HeaderGroup.iterator, org.apache.http.HeaderIterator.hasNext, org.apache.http.HeaderIterator.nextHeader, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder setHeader(org.apache.http.Header arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.message.HeaderGroup.<init>, org.apache.http.message.HeaderGroup.updateHeader
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder setHeader(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.http.message.HeaderGroup.<init>, org.apache.http.message.BasicHeader.<init>, org.apache.http.message.HeaderGroup.updateHeader
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpEntity getEntity() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder setEntity(org.apache.http.HttpEntity arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.entity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getParameters() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.ArrayList.<init>
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder addParameter(org.apache.http.NameValuePair arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "Name value pair"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.LinkedList.<init>, java.util.LinkedList.add
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder addParameter(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.message.BasicNameValuePair.<init>, org.apache.http.client.methods.RequestBuilder.addParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder addParameters(org.apache.http.NameValuePair[] arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.client.methods.RequestBuilder.addParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.config.RequestConfig getConfig() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.RequestBuilder setConfig(org.apache.http.client.config.RequestConfig arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.methods.HttpUriRequest build() {
        // Байткод инструкций: 101
        // Строковые константы: "/", "POST", "PUT"
        // Вызовы методов: java.net.URI.create, java.util.LinkedList.isEmpty, java.lang.String.equalsIgnoreCase, org.apache.http.client.entity.UrlEncodedFormEntity.<init>, org.apache.http.client.utils.URIBuilder.<init> и другие...
        // Доступ к полям: org.apache.http.client.methods.RequestBuilder.uri, org.apache.http.client.methods.RequestBuilder.entity, org.apache.http.client.methods.RequestBuilder.parameters, org.apache.http.client.methods.RequestBuilder.method, org.apache.http.protocol.HTTP.DEF_CONTENT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

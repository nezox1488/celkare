package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/RequestWrapper.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RequestWrapper extends org.apache.http.message.AbstractHttpMessage implements org.apache.http.client.methods.HttpUriRequest {

    // ========== ПОЛЯ ==========
    private final org.apache.http.HttpRequest original;
    private java.net.URI uri;
    private java.lang.String method;
    private org.apache.http.ProtocolVersion version;
    private int execCount;

    // ========== МЕТОДЫ ==========

    public RequestWrapper(org.apache.http.HttpRequest arg0) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 78
        // Строковые константы: "HTTP request", "Invalid request URI: "
        // Вызовы методов: org.apache.http.message.AbstractHttpMessage.<init>, org.apache.http.util.Args.notNull, org.apache.http.HttpRequest.getParams, org.apache.http.impl.client.RequestWrapper.setParams, org.apache.http.HttpRequest.getAllHeaders и другие...
        // Доступ к полям: org.apache.http.impl.client.RequestWrapper.original, org.apache.http.impl.client.RequestWrapper.uri, org.apache.http.impl.client.RequestWrapper.method, org.apache.http.impl.client.RequestWrapper.version, org.apache.http.impl.client.RequestWrapper.execCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void resetHeaders() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.message.HeaderGroup.clear, org.apache.http.HttpRequest.getAllHeaders, org.apache.http.impl.client.RequestWrapper.setHeaders
        // Доступ к полям: org.apache.http.impl.client.RequestWrapper.headergroup, org.apache.http.impl.client.RequestWrapper.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getMethod() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.RequestWrapper.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMethod(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "Method name"
        // Вызовы методов: org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.client.RequestWrapper.method
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.ProtocolVersion getProtocolVersion() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.client.RequestWrapper.getParams, org.apache.http.params.HttpProtocolParams.getVersion
        // Доступ к полям: org.apache.http.impl.client.RequestWrapper.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setProtocolVersion(org.apache.http.ProtocolVersion arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.RequestWrapper.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.net.URI getURI() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.RequestWrapper.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setURI(java.net.URI arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.impl.client.RequestWrapper.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.RequestLine getRequestLine() {
        // Байткод инструкций: 32
        // Строковые константы: "/"
        // Вызовы методов: org.apache.http.impl.client.RequestWrapper.getMethod, org.apache.http.impl.client.RequestWrapper.getProtocolVersion, java.net.URI.toASCIIString, java.lang.String.length, org.apache.http.message.BasicRequestLine.<init>
        // Доступ к полям: org.apache.http.impl.client.RequestWrapper.uri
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

    public org.apache.http.HttpRequest getOriginal() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.RequestWrapper.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRepeatable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getExecCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.RequestWrapper.execCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void incrementExecCount() {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.http.impl.client.RequestWrapper.execCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

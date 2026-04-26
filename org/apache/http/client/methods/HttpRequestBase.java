package org.apache.http.client.methods;

// Декомпилировано с демаппингом из: org/apache/http/client/methods/HttpRequestBase.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class HttpRequestBase extends org.apache.http.client.methods.AbstractExecutionAwareRequest implements org.apache.http.client.methods.HttpUriRequest, org.apache.http.client.methods.Configurable {

    // ========== ПОЛЯ ==========
    private org.apache.http.ProtocolVersion version;
    private java.net.URI uri;
    private org.apache.http.client.config.RequestConfig config;

    // ========== МЕТОДЫ ==========

    public HttpRequestBase() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.client.methods.AbstractExecutionAwareRequest.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.String getMethod();

    public void setProtocolVersion(org.apache.http.ProtocolVersion arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.client.methods.HttpRequestBase.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.ProtocolVersion getProtocolVersion() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.client.methods.HttpRequestBase.getParams, org.apache.http.params.HttpProtocolParams.getVersion
        // Доступ к полям: org.apache.http.client.methods.HttpRequestBase.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.net.URI getURI() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.HttpRequestBase.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.RequestLine getRequestLine() {
        // Байткод инструкций: 33
        // Строковые константы: "/"
        // Вызовы методов: org.apache.http.client.methods.HttpRequestBase.getMethod, org.apache.http.client.methods.HttpRequestBase.getProtocolVersion, org.apache.http.client.methods.HttpRequestBase.getURI, java.net.URI.toASCIIString, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.config.RequestConfig getConfig() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.client.methods.HttpRequestBase.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setConfig(org.apache.http.client.config.RequestConfig arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.client.methods.HttpRequestBase.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setURI(java.net.URI arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.client.methods.HttpRequestBase.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void started() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseConnection() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.client.methods.HttpRequestBase.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 18
        // Строковые константы: " ", " "
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.http.client.methods.HttpRequestBase.getMethod, java.lang.StringBuilder.append, org.apache.http.client.methods.HttpRequestBase.getURI, org.apache.http.client.methods.HttpRequestBase.getProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

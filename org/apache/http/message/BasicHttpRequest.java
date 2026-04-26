package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/BasicHttpRequest.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicHttpRequest extends org.apache.http.message.AbstractHttpMessage implements org.apache.http.HttpRequest {

    // ========== ПОЛЯ ==========
    private final java.lang.String method;
    private final java.lang.String uri;
    private org.apache.http.RequestLine requestline;

    // ========== МЕТОДЫ ==========

    public BasicHttpRequest(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "Method name", "Request URI"
        // Вызовы методов: org.apache.http.message.AbstractHttpMessage.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.message.BasicHttpRequest.method, org.apache.http.message.BasicHttpRequest.uri, org.apache.http.message.BasicHttpRequest.requestline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicHttpRequest(java.lang.String arg0, java.lang.String arg1, org.apache.http.ProtocolVersion arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.http.message.BasicRequestLine.<init>, org.apache.http.message.BasicHttpRequest.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicHttpRequest(org.apache.http.RequestLine arg0) {
        // Байткод инструкций: 17
        // Строковые константы: "Request line"
        // Вызовы методов: org.apache.http.message.AbstractHttpMessage.<init>, org.apache.http.util.Args.notNull, org.apache.http.RequestLine.getMethod, org.apache.http.RequestLine.getUri
        // Доступ к полям: org.apache.http.message.BasicHttpRequest.requestline, org.apache.http.message.BasicHttpRequest.method, org.apache.http.message.BasicHttpRequest.uri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.ProtocolVersion getProtocolVersion() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.message.BasicHttpRequest.getRequestLine, org.apache.http.RequestLine.getProtocolVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.RequestLine getRequestLine() {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.message.BasicRequestLine.<init>
        // Доступ к полям: org.apache.http.message.BasicHttpRequest.requestline, org.apache.http.message.BasicHttpRequest.method, org.apache.http.message.BasicHttpRequest.uri, org.apache.http.HttpVersion.HTTP_1_1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 18
        // Строковые константы: " ", " "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.message.BasicHttpRequest.method, org.apache.http.message.BasicHttpRequest.uri, org.apache.http.message.BasicHttpRequest.headergroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

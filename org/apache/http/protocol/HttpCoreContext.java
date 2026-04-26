package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/HttpCoreContext.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpCoreContext implements org.apache.http.protocol.HttpContext {

    // ========== ПОЛЯ ==========
    public static final java.lang.String HTTP_CONNECTION = "http.connection";
    public static final java.lang.String HTTP_REQUEST = "http.request";
    public static final java.lang.String HTTP_RESPONSE = "http.response";
    public static final java.lang.String HTTP_TARGET_HOST = "http.target_host";
    public static final java.lang.String HTTP_REQ_SENT = "http.request_sent";
    private final org.apache.http.protocol.HttpContext context;

    // ========== МЕТОДЫ ==========

    public static org.apache.http.protocol.HttpCoreContext create() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.protocol.BasicHttpContext.<init>, org.apache.http.protocol.HttpCoreContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.protocol.HttpCoreContext adapt(org.apache.http.protocol.HttpContext arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "HTTP context"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.protocol.HttpCoreContext.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public HttpCoreContext(org.apache.http.protocol.HttpContext arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.protocol.HttpCoreContext.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpCoreContext() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.protocol.BasicHttpContext.<init>
        // Доступ к полям: org.apache.http.protocol.HttpCoreContext.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAttribute(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.protocol.HttpContext.getAttribute
        // Доступ к полям: org.apache.http.protocol.HttpCoreContext.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAttribute(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.protocol.HttpContext.setAttribute
        // Доступ к полям: org.apache.http.protocol.HttpCoreContext.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object removeAttribute(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.protocol.HttpContext.removeAttribute
        // Доступ к полям: org.apache.http.protocol.HttpCoreContext.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getAttribute(java.lang.String arg0, java.lang.Class arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "Attribute class"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.protocol.HttpCoreContext.getAttribute, java.lang.Class.cast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpConnection getConnection(java.lang.Class arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "http.connection"
        // Вызовы методов: org.apache.http.protocol.HttpCoreContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpConnection getConnection() {
        // Байткод инструкций: 6
        // Строковые константы: "http.connection"
        // Вызовы методов: org.apache.http.protocol.HttpCoreContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.HttpRequest getRequest() {
        // Байткод инструкций: 6
        // Строковые константы: "http.request"
        // Вызовы методов: org.apache.http.protocol.HttpCoreContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isRequestSent() {
        // Байткод инструкций: 17
        // Строковые константы: "http.request_sent"
        // Вызовы методов: org.apache.http.protocol.HttpCoreContext.getAttribute, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.HttpResponse getResponse() {
        // Байткод инструкций: 6
        // Строковые константы: "http.response"
        // Вызовы методов: org.apache.http.protocol.HttpCoreContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTargetHost(org.apache.http.HttpHost arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "http.target_host"
        // Вызовы методов: org.apache.http.protocol.HttpCoreContext.setAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.HttpHost getTargetHost() {
        // Байткод инструкций: 6
        // Строковые константы: "http.target_host"
        // Вызовы методов: org.apache.http.protocol.HttpCoreContext.getAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

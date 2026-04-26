package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/DefaultRedirectHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultRedirectHandler implements org.apache.http.client.RedirectHandler {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private static final java.lang.String REDIRECT_LOCATIONS = "http.protocol.redirect-locations";

    // ========== МЕТОДЫ ==========

    public DefaultRedirectHandler() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.impl.client.DefaultRedirectHandler.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRedirectRequested(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) {
        // Байткод инструкций: 41
        // Строковые константы: "HTTP response", "http.request", "GET" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getStatusCode, org.apache.http.protocol.HttpContext.getAttribute, org.apache.http.HttpRequest.getRequestLine
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.net.URI getLocationURI(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 216
        // Строковые константы: "HTTP response", "location", "Received redirect response " и еще 15
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.getFirstHeader, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.HttpResponse.getStatusLine и другие...
        // Доступ к полям: org.apache.http.impl.client.DefaultRedirectHandler.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

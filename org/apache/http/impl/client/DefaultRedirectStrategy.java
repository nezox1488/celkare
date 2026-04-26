package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/DefaultRedirectStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultRedirectStrategy implements org.apache.http.client.RedirectStrategy {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    public static final java.lang.String REDIRECT_LOCATIONS = "http.protocol.redirect-locations";
    public static final org.apache.http.impl.client.DefaultRedirectStrategy INSTANCE;
    private static final java.lang.String[] REDIRECT_METHODS;

    // ========== МЕТОДЫ ==========

    public DefaultRedirectStrategy() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.impl.client.DefaultRedirectStrategy.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRedirected(org.apache.http.HttpRequest arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 46
        // Строковые константы: "HTTP request", "HTTP response", "location"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getStatusCode, org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getMethod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.net.URI getLocationURI(org.apache.http.HttpRequest arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 164
        // Строковые константы: "HTTP request", "HTTP response", "HTTP context" и еще 12
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.protocol.HttpClientContext.adapt, org.apache.http.HttpResponse.getFirstHeader, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.client.DefaultRedirectStrategy.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.net.URI createLocationURI(java.lang.String arg0) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 52
        // Строковые константы: "/", "Invalid redirect URI: "
        // Вызовы методов: java.net.URI.<init>, java.net.URI.normalize, org.apache.http.client.utils.URIBuilder.<init>, org.apache.http.client.utils.URIBuilder.getHost, java.lang.String.toLowerCase и другие...
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isRedirectable(java.lang.String arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.http.impl.client.DefaultRedirectStrategy.REDIRECT_METHODS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.client.methods.HttpUriRequest getRedirect(org.apache.http.HttpRequest arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 49
        // Строковые константы: "HEAD", "GET"
        // Вызовы методов: org.apache.http.impl.client.DefaultRedirectStrategy.getLocationURI, org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getMethod, java.lang.String.equalsIgnoreCase, org.apache.http.client.methods.HttpHead.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

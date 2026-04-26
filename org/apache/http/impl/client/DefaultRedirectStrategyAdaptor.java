package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/DefaultRedirectStrategyAdaptor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class DefaultRedirectStrategyAdaptor implements org.apache.http.client.RedirectStrategy {

    // ========== ПОЛЯ ==========
    private final org.apache.http.client.RedirectHandler handler;

    // ========== МЕТОДЫ ==========

    public DefaultRedirectStrategyAdaptor(org.apache.http.client.RedirectHandler arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.client.DefaultRedirectStrategyAdaptor.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRedirected(org.apache.http.HttpRequest arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.RedirectHandler.isRedirectRequested
        // Доступ к полям: org.apache.http.impl.client.DefaultRedirectStrategyAdaptor.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.client.methods.HttpUriRequest getRedirect(org.apache.http.HttpRequest arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.ProtocolException {
        // Байткод инструкций: 25
        // Строковые константы: "HEAD"
        // Вызовы методов: org.apache.http.client.RedirectHandler.getLocationURI, org.apache.http.HttpRequest.getRequestLine, org.apache.http.RequestLine.getMethod, java.lang.String.equalsIgnoreCase, org.apache.http.client.methods.HttpHead.<init>
        // Доступ к полям: org.apache.http.impl.client.DefaultRedirectStrategyAdaptor.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.client.RedirectHandler getHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.DefaultRedirectStrategyAdaptor.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

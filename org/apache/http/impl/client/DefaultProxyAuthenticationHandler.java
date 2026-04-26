package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/DefaultProxyAuthenticationHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultProxyAuthenticationHandler extends org.apache.http.impl.client.AbstractAuthenticationHandler {

    // ========== МЕТОДЫ ==========

    public DefaultProxyAuthenticationHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.client.AbstractAuthenticationHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAuthenticationRequested(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) {
        // Байткод инструкций: 17
        // Строковые константы: "HTTP response"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getStatusCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map getChallenges(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 12
        // Строковые константы: "HTTP response", "Proxy-Authenticate"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.getHeaders, org.apache.http.impl.client.DefaultProxyAuthenticationHandler.parseChallenges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List getAuthPreferences(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "http.auth.proxy-scheme-pref"
        // Вызовы методов: org.apache.http.HttpResponse.getParams, org.apache.http.params.HttpParams.getParameter, org.apache.http.impl.client.AbstractAuthenticationHandler.getAuthPreferences
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

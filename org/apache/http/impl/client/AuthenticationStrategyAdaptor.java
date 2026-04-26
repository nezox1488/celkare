package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/AuthenticationStrategyAdaptor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class AuthenticationStrategyAdaptor implements org.apache.http.client.AuthenticationStrategy {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.http.client.AuthenticationHandler handler;

    // ========== МЕТОДЫ ==========

    public AuthenticationStrategyAdaptor(org.apache.http.client.AuthenticationHandler arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyAdaptor.log, org.apache.http.impl.client.AuthenticationStrategyAdaptor.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAuthenticationRequested(org.apache.http.HttpHost arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.AuthenticationHandler.isAuthenticationRequested
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyAdaptor.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map getChallenges(org.apache.http.HttpHost arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.client.AuthenticationHandler.getChallenges
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyAdaptor.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Queue select(java.util.Map arg0, org.apache.http.HttpHost arg1, org.apache.http.HttpResponse arg2, org.apache.http.protocol.HttpContext arg3) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 101
        // Строковые константы: "Map of auth challenges", "Host", "HTTP response" и еще 3
        // Вызовы методов: org.apache.http.util.Args.notNull, java.util.LinkedList.<init>, org.apache.http.protocol.HttpContext.getAttribute, org.apache.commons.logging.Log.debug, org.apache.http.client.AuthenticationHandler.selectScheme и другие...
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyAdaptor.log, org.apache.http.impl.client.AuthenticationStrategyAdaptor.handler, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void authSucceeded(org.apache.http.HttpHost arg0, org.apache.http.auth.AuthScheme arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 47
        // Строковые константы: "http.auth.auth-cache", "http.auth.auth-cache", "Caching '" и еще 1
        // Вызовы методов: org.apache.http.protocol.HttpContext.getAttribute, org.apache.http.impl.client.AuthenticationStrategyAdaptor.isCachable, org.apache.http.impl.client.BasicAuthCache.<init>, org.apache.http.protocol.HttpContext.setAttribute, org.apache.commons.logging.Log.isDebugEnabled
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyAdaptor.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void authFailed(org.apache.http.HttpHost arg0, org.apache.http.auth.AuthScheme arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 34
        // Строковые константы: "http.auth.auth-cache", "Removing from cache '", "' auth scheme for "
        // Вызовы методов: org.apache.http.protocol.HttpContext.getAttribute, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.auth.AuthScheme.getSchemeName
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyAdaptor.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isCachable(org.apache.http.auth.AuthScheme arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Basic", "Digest"
        // Вызовы методов: org.apache.http.auth.AuthScheme.isComplete, org.apache.http.auth.AuthScheme.getSchemeName, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.client.AuthenticationHandler getHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyAdaptor.handler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

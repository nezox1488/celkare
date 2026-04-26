package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/AuthenticationStrategyImpl.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

abstract class AuthenticationStrategyImpl implements org.apache.http.client.AuthenticationStrategy {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private static final java.util.List DEFAULT_SCHEME_PRIORITY;
    private final int challengeCode;
    private final java.lang.String headerName;

    // ========== МЕТОДЫ ==========

    AuthenticationStrategyImpl(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyImpl.log, org.apache.http.impl.client.AuthenticationStrategyImpl.challengeCode, org.apache.http.impl.client.AuthenticationStrategyImpl.headerName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAuthenticationRequested(org.apache.http.HttpHost arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 18
        // Строковые константы: "HTTP response"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.getStatusLine, org.apache.http.StatusLine.getStatusCode
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyImpl.challengeCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map getChallenges(org.apache.http.HttpHost arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 112
        // Строковые константы: "HTTP response", "Header value is null"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.HttpResponse.getHeaders, java.util.HashMap.<init>, org.apache.http.FormattedHeader.getBuffer, org.apache.http.FormattedHeader.getValuePos и другие...
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyImpl.headerName, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    abstract java.util.Collection getPreferredAuthSchemes(org.apache.http.client.config.RequestConfig arg0);

    public java.util.Queue select(java.util.Map arg0, org.apache.http.HttpHost arg1, org.apache.http.HttpResponse arg2, org.apache.http.protocol.HttpContext arg3) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 179
        // Строковые константы: "Map of auth challenges", "Host", "HTTP response" и еще 8
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.protocol.HttpClientContext.adapt, java.util.LinkedList.<init>, org.apache.http.client.protocol.HttpClientContext.getAuthSchemeRegistry, org.apache.commons.logging.Log.debug и другие...
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyImpl.log, org.apache.http.impl.client.AuthenticationStrategyImpl.DEFAULT_SCHEME_PRIORITY, java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void authSucceeded(org.apache.http.HttpHost arg0, org.apache.http.auth.AuthScheme arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "Host", "Auth scheme", "HTTP context" и еще 2
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.protocol.HttpClientContext.adapt, org.apache.http.impl.client.AuthenticationStrategyImpl.isCachable, org.apache.http.client.protocol.HttpClientContext.getAuthCache, org.apache.http.impl.client.BasicAuthCache.<init> и другие...
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyImpl.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isCachable(org.apache.http.auth.AuthScheme arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "Basic", "Digest"
        // Вызовы методов: org.apache.http.auth.AuthScheme.isComplete, org.apache.http.auth.AuthScheme.getSchemeName, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void authFailed(org.apache.http.HttpHost arg0, org.apache.http.auth.AuthScheme arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 37
        // Строковые константы: "Host", "HTTP context", "Clearing cached auth scheme fo..."
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.protocol.HttpClientContext.adapt, org.apache.http.client.protocol.HttpClientContext.getAuthCache, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>
        // Доступ к полям: org.apache.http.impl.client.AuthenticationStrategyImpl.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

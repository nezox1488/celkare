package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/AbstractAuthenticationHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractAuthenticationHandler implements org.apache.http.client.AuthenticationHandler {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private static final java.util.List DEFAULT_SCHEME_PRIORITY;

    // ========== МЕТОДЫ ==========

    public AbstractAuthenticationHandler() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.impl.client.AbstractAuthenticationHandler.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Map parseChallenges(org.apache.http.Header[] arg0) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 103
        // Строковые константы: "Header value is null"
        // Вызовы методов: java.util.HashMap.<init>, org.apache.http.FormattedHeader.getBuffer, org.apache.http.FormattedHeader.getValuePos, org.apache.http.Header.getValue, org.apache.http.auth.MalformedChallengeException.<init> и другие...
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List getAuthPreferences() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.http.impl.client.AbstractAuthenticationHandler.DEFAULT_SCHEME_PRIORITY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List getAuthPreferences(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.impl.client.AbstractAuthenticationHandler.getAuthPreferences
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.auth.AuthScheme selectScheme(java.util.Map arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 139
        // Строковые константы: "http.authscheme-registry", "AuthScheme registry", "Authentication schemes in the ..." и еще 6
        // Вызовы методов: org.apache.http.protocol.HttpContext.getAttribute, org.apache.http.util.Asserts.notNull, org.apache.http.impl.client.AbstractAuthenticationHandler.getAuthPreferences, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.http.impl.client.AbstractAuthenticationHandler.DEFAULT_SCHEME_PRIORITY, org.apache.http.impl.client.AbstractAuthenticationHandler.log, java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

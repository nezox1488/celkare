package org.apache.http.client.protocol;

// Декомпилировано с демаппингом из: org/apache/http/client/protocol/RequestAuthCache.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RequestAuthCache implements org.apache.http.HttpRequestInterceptor {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;

    // ========== МЕТОДЫ ==========

    public RequestAuthCache() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.client.protocol.RequestAuthCache.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 104
        // Строковые константы: "HTTP request", "HTTP context", "Auth cache not set in the cont..." и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.client.protocol.HttpClientContext.adapt, org.apache.http.client.protocol.HttpClientContext.getAuthCache, org.apache.commons.logging.Log.debug, org.apache.http.client.protocol.HttpClientContext.getCredentialsProvider и другие...
        // Доступ к полям: org.apache.http.client.protocol.RequestAuthCache.log, org.apache.http.auth.AuthProtocolState.UNCHALLENGED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doPreemptiveAuth(org.apache.http.HttpHost arg0, org.apache.http.auth.AuthScheme arg1, org.apache.http.auth.AuthState arg2, org.apache.http.client.CredentialsProvider arg3) {
        // Байткод инструкций: 62
        // Строковые константы: "Re-using cached '", "' auth scheme for ", "BASIC" и еще 1
        // Вызовы методов: org.apache.http.auth.AuthScheme.getSchemeName, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.client.protocol.RequestAuthCache.log, org.apache.http.auth.AuthScope.ANY_REALM, org.apache.http.auth.AuthProtocolState.CHALLENGED, org.apache.http.auth.AuthProtocolState.SUCCESS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

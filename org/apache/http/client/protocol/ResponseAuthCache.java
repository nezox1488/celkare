package org.apache.http.client.protocol;

// Декомпилировано с демаппингом из: org/apache/http/client/protocol/ResponseAuthCache.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ResponseAuthCache implements org.apache.http.HttpResponseInterceptor {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;

    // ========== МЕТОДЫ ==========

    public ResponseAuthCache() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.client.protocol.ResponseAuthCache.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void process(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 175
        // Строковые константы: "HTTP request", "HTTP context", "http.auth.auth-cache" и еще 9
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.protocol.HttpContext.getAttribute, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.client.protocol.ResponseAuthCache.log, org.apache.http.client.protocol.ResponseAuthCache$1.$SwitchMap$org$apache$http$auth$AuthProtocolState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isCachable(org.apache.http.auth.AuthState arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "Basic", "Digest"
        // Вызовы методов: org.apache.http.auth.AuthState.getAuthScheme, org.apache.http.auth.AuthScheme.isComplete, org.apache.http.auth.AuthScheme.getSchemeName, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void cache(org.apache.http.client.AuthCache arg0, org.apache.http.HttpHost arg1, org.apache.http.auth.AuthScheme arg2) {
        // Байткод инструкций: 26
        // Строковые константы: "Caching '", "' auth scheme for "
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.auth.AuthScheme.getSchemeName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.client.protocol.ResponseAuthCache.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void uncache(org.apache.http.client.AuthCache arg0, org.apache.http.HttpHost arg1, org.apache.http.auth.AuthScheme arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "Removing from cache '", "' auth scheme for "
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.auth.AuthScheme.getSchemeName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.client.protocol.ResponseAuthCache.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

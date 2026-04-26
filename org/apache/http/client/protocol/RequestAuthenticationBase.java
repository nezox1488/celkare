package org.apache.http.client.protocol;

// Декомпилировано с демаппингом из: org/apache/http/client/protocol/RequestAuthenticationBase.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

abstract class RequestAuthenticationBase implements org.apache.http.HttpRequestInterceptor {

    // ========== ПОЛЯ ==========
    final org.apache.commons.logging.Log log;

    // ========== МЕТОДЫ ==========

    public RequestAuthenticationBase() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.client.protocol.RequestAuthenticationBase.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void process(org.apache.http.auth.AuthState arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) {
        // Байткод инструкций: 143
        // Строковые константы: "Generating response to an auth...", " scheme", " authentication error: " и еще 1
        // Вызовы методов: org.apache.http.auth.AuthState.getAuthScheme, org.apache.http.auth.AuthState.getCredentials, org.apache.http.auth.AuthState.getState, org.apache.http.auth.AuthProtocolState.ordinal, org.apache.http.client.protocol.RequestAuthenticationBase.ensureAuthScheme и другие...
        // Доступ к полям: org.apache.http.client.protocol.RequestAuthenticationBase$1.$SwitchMap$org$apache$http$auth$AuthProtocolState, org.apache.http.client.protocol.RequestAuthenticationBase.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureAuthScheme(org.apache.http.auth.AuthScheme arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "Auth scheme"
        // Вызовы методов: org.apache.http.util.Asserts.notNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private org.apache.http.Header authenticate(org.apache.http.auth.AuthScheme arg0, org.apache.http.auth.Credentials arg1, org.apache.http.HttpRequest arg2, org.apache.http.protocol.HttpContext arg3) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 19
        // Строковые константы: "Auth scheme"
        // Вызовы методов: org.apache.http.util.Asserts.notNull, org.apache.http.auth.ContextAwareAuthScheme.authenticate, org.apache.http.auth.AuthScheme.authenticate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

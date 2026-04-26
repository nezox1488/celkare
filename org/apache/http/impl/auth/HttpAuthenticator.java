package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/HttpAuthenticator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class HttpAuthenticator {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;

    // ========== МЕТОДЫ ==========

    public HttpAuthenticator(org.apache.commons.logging.Log arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog
        // Доступ к полям: org.apache.http.impl.auth.HttpAuthenticator.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public HttpAuthenticator() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.HttpAuthenticator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isAuthenticationRequested(org.apache.http.HttpHost arg0, org.apache.http.HttpResponse arg1, org.apache.http.client.AuthenticationStrategy arg2, org.apache.http.auth.AuthState arg3, org.apache.http.protocol.HttpContext arg4) {
        // Байткод инструкций: 54
        // Строковые константы: "Authentication required", "Authentication succeeded"
        // Вызовы методов: org.apache.http.client.AuthenticationStrategy.isAuthenticationRequested, org.apache.commons.logging.Log.debug, org.apache.http.auth.AuthState.getState, org.apache.http.auth.AuthState.getAuthScheme, org.apache.http.client.AuthenticationStrategy.authFailed и другие...
        // Доступ к полям: org.apache.http.impl.auth.HttpAuthenticator.log, org.apache.http.auth.AuthProtocolState.SUCCESS, org.apache.http.impl.auth.HttpAuthenticator$1.$SwitchMap$org$apache$http$auth$AuthProtocolState, org.apache.http.auth.AuthProtocolState.UNCHALLENGED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean handleAuthChallenge(org.apache.http.HttpHost arg0, org.apache.http.HttpResponse arg1, org.apache.http.client.AuthenticationStrategy arg2, org.apache.http.auth.AuthState arg3, org.apache.http.protocol.HttpContext arg4) {
        // Байткод инструкций: 190
        // Строковые константы: " requested authentication", "Response contains no authentic...", "Auth scheme is null" и еще 4
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, org.apache.http.HttpHost.toHostString, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.auth.HttpAuthenticator.log, org.apache.http.impl.auth.HttpAuthenticator$1.$SwitchMap$org$apache$http$auth$AuthProtocolState, org.apache.http.auth.AuthProtocolState.FAILURE, java.util.Locale.US, org.apache.http.auth.AuthProtocolState.HANDSHAKE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void generateAuthResponse(org.apache.http.HttpRequest arg0, org.apache.http.auth.AuthState arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException, java.io.IOException {
        // Байткод инструкций: 143
        // Строковые константы: "Generating response to an auth...", " scheme", " authentication error: " и еще 1
        // Вызовы методов: org.apache.http.auth.AuthState.getAuthScheme, org.apache.http.auth.AuthState.getCredentials, org.apache.http.auth.AuthState.getState, org.apache.http.auth.AuthProtocolState.ordinal, org.apache.http.impl.auth.HttpAuthenticator.ensureAuthScheme и другие...
        // Доступ к полям: org.apache.http.impl.auth.HttpAuthenticator$1.$SwitchMap$org$apache$http$auth$AuthProtocolState, org.apache.http.impl.auth.HttpAuthenticator.log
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

    private org.apache.http.Header doAuth(org.apache.http.auth.AuthScheme arg0, org.apache.http.auth.Credentials arg1, org.apache.http.HttpRequest arg2, org.apache.http.protocol.HttpContext arg3) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.http.auth.ContextAwareAuthScheme.authenticate, org.apache.http.auth.AuthScheme.authenticate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

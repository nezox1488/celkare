package org.apache.http.impl.client;

// Декомпилировано с демаппингом из: org/apache/http/impl/client/DefaultUserTokenHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DefaultUserTokenHandler implements org.apache.http.client.UserTokenHandler {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.impl.client.DefaultUserTokenHandler INSTANCE;

    // ========== МЕТОДЫ ==========

    public DefaultUserTokenHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getUserToken(org.apache.http.protocol.HttpContext arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.http.client.protocol.HttpClientContext.adapt, org.apache.http.client.protocol.HttpClientContext.getTargetAuthState, org.apache.http.impl.client.DefaultUserTokenHandler.getAuthPrincipal, org.apache.http.client.protocol.HttpClientContext.getProxyAuthState, org.apache.http.client.protocol.HttpClientContext.getConnection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.security.Principal getAuthPrincipal(org.apache.http.auth.AuthState arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.http.auth.AuthState.getAuthScheme, org.apache.http.auth.AuthScheme.isComplete, org.apache.http.auth.AuthScheme.isConnectionBased, org.apache.http.auth.AuthState.getCredentials, org.apache.http.auth.Credentials.getUserPrincipal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

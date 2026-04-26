package org.apache.http.auth;

// Декомпилировано с демаппингом из: org/apache/http/auth/AuthState.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class AuthState {

    // ========== ПОЛЯ ==========
    private org.apache.http.auth.AuthProtocolState state;
    private org.apache.http.auth.AuthScheme authScheme;
    private org.apache.http.auth.AuthScope authScope;
    private org.apache.http.auth.Credentials credentials;
    private java.util.Queue authOptions;

    // ========== МЕТОДЫ ==========

    public AuthState() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.auth.AuthProtocolState.UNCHALLENGED, org.apache.http.auth.AuthState.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset() {
        // Байткод инструкций: 16
        // Доступ к полям: org.apache.http.auth.AuthProtocolState.UNCHALLENGED, org.apache.http.auth.AuthState.state, org.apache.http.auth.AuthState.authOptions, org.apache.http.auth.AuthState.authScheme, org.apache.http.auth.AuthState.authScope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.auth.AuthProtocolState getState() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.AuthState.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setState(org.apache.http.auth.AuthProtocolState arg0) {
        // Байткод инструкций: 10
        // Доступ к полям: org.apache.http.auth.AuthProtocolState.UNCHALLENGED, org.apache.http.auth.AuthState.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.auth.AuthScheme getAuthScheme() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.AuthState.authScheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.auth.Credentials getCredentials() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.AuthState.credentials
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void update(org.apache.http.auth.AuthScheme arg0, org.apache.http.auth.Credentials arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "Auth scheme", "Credentials"
        // Вызовы методов: org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.auth.AuthState.authScheme, org.apache.http.auth.AuthState.credentials, org.apache.http.auth.AuthState.authOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Queue getAuthOptions() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.AuthState.authOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasAuthOptions() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Queue.isEmpty
        // Доступ к полям: org.apache.http.auth.AuthState.authOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void update(java.util.Queue arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Queue of auth options"
        // Вызовы методов: org.apache.http.util.Args.notEmpty
        // Доступ к полям: org.apache.http.auth.AuthState.authOptions, org.apache.http.auth.AuthState.authScheme, org.apache.http.auth.AuthState.credentials
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invalidate() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.auth.AuthState.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isValid() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.auth.AuthState.authScheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setAuthScheme(org.apache.http.auth.AuthScheme arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.auth.AuthState.reset
        // Доступ к полям: org.apache.http.auth.AuthState.authScheme
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setCredentials(org.apache.http.auth.Credentials arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.auth.AuthState.credentials
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.auth.AuthScope getAuthScope() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.auth.AuthState.authScope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setAuthScope(org.apache.http.auth.AuthScope arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.http.auth.AuthState.authScope
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 38
        // Строковые константы: "state:", ";", "auth scheme:" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.http.auth.AuthScheme.getSchemeName, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.auth.AuthState.state, org.apache.http.auth.AuthState.authScheme, org.apache.http.auth.AuthState.credentials
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

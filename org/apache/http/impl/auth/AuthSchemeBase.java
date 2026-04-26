package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/AuthSchemeBase.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AuthSchemeBase implements org.apache.http.auth.ContextAwareAuthScheme {

    // ========== ПОЛЯ ==========
    private org.apache.http.auth.ChallengeState challengeState;

    // ========== МЕТОДЫ ==========

    public AuthSchemeBase(org.apache.http.auth.ChallengeState arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.auth.AuthSchemeBase.challengeState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AuthSchemeBase() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void processChallenge(org.apache.http.Header arg0) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 133
        // Строковые константы: "Header", "WWW-Authenticate", "Proxy-Authenticate" и еще 3
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.auth.ChallengeState.TARGET, org.apache.http.impl.auth.AuthSchemeBase.challengeState, org.apache.http.auth.ChallengeState.PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.AuthSchemeBase.authenticate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract void parseChallenge(org.apache.http.util.CharArrayBuffer arg0, int arg1, int arg2) throws org.apache.http.auth.MalformedChallengeException;

    public boolean isProxy() {
        // Байткод инструкций: 13
        // Доступ к полям: org.apache.http.impl.auth.AuthSchemeBase.challengeState, org.apache.http.auth.ChallengeState.PROXY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.auth.ChallengeState getChallengeState() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.AuthSchemeBase.challengeState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.auth.AuthSchemeBase.getSchemeName, java.lang.String.toUpperCase, java.lang.Object.toString
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

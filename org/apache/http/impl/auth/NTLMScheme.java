package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/NTLMScheme.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class NTLMScheme extends org.apache.http.impl.auth.AuthSchemeBase {

    // ========== ПОЛЯ ==========
    private final org.apache.http.impl.auth.NTLMEngine engine;
    private org.apache.http.impl.auth.NTLMScheme$State state;
    private java.lang.String challenge;

    // ========== МЕТОДЫ ==========

    public NTLMScheme(org.apache.http.impl.auth.NTLMEngine arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "NTLM engine"
        // Вызовы методов: org.apache.http.impl.auth.AuthSchemeBase.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.impl.auth.NTLMScheme.engine, org.apache.http.impl.auth.NTLMScheme$State.UNINITIATED, org.apache.http.impl.auth.NTLMScheme.state, org.apache.http.impl.auth.NTLMScheme.challenge
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NTLMScheme() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.<init>, org.apache.http.impl.auth.NTLMScheme.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getSchemeName() {
        // Байткод инструкций: 2
        // Строковые константы: "ntlm"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getParameter(java.lang.String arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRealm() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isConnectionBased() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void parseChallenge(org.apache.http.util.CharArrayBuffer arg0, int arg1, int arg2) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 47
        // Строковые константы: "Out of sequence NTLM response ..."
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.substringTrimmed, java.lang.String.length, org.apache.http.impl.auth.NTLMScheme$State.compareTo, org.apache.http.auth.MalformedChallengeException.<init>
        // Доступ к полям: org.apache.http.impl.auth.NTLMScheme.challenge, org.apache.http.impl.auth.NTLMScheme.state, org.apache.http.impl.auth.NTLMScheme$State.UNINITIATED, org.apache.http.impl.auth.NTLMScheme$State.CHALLENGE_RECEIVED, org.apache.http.impl.auth.NTLMScheme$State.FAILED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 119
        // Строковые константы: "Credentials cannot be used for...", "NTLM authentication failed", "Unexpected state: " и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMScheme.state, org.apache.http.impl.auth.NTLMScheme$State.FAILED, org.apache.http.impl.auth.NTLMScheme$State.CHALLENGE_RECEIVED, org.apache.http.impl.auth.NTLMScheme.engine, org.apache.http.impl.auth.NTLMScheme$State.MSG_TYPE1_GENERATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isComplete() {
        // Байткод инструкций: 15
        // Доступ к полям: org.apache.http.impl.auth.NTLMScheme.state, org.apache.http.impl.auth.NTLMScheme$State.MSG_TYPE3_GENERATED, org.apache.http.impl.auth.NTLMScheme$State.FAILED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

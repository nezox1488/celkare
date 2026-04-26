package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/GGSSchemeBase.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class GGSSchemeBase extends org.apache.http.impl.auth.AuthSchemeBase {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final org.apache.commons.codec.binary.Base64 base64codec;
    private final boolean stripPort;
    private org.apache.http.impl.auth.GGSSchemeBase$State state;
    private byte[] token;

    // ========== МЕТОДЫ ==========

    GGSSchemeBase(boolean arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.http.impl.auth.AuthSchemeBase.<init>, java.lang.Object.getClass, org.apache.commons.logging.LogFactory.getLog, org.apache.commons.codec.binary.Base64.<init>
        // Доступ к полям: org.apache.http.impl.auth.GGSSchemeBase.log, org.apache.http.impl.auth.GGSSchemeBase.base64codec, org.apache.http.impl.auth.GGSSchemeBase.stripPort, org.apache.http.impl.auth.GGSSchemeBase$State.UNINITIATED, org.apache.http.impl.auth.GGSSchemeBase.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    GGSSchemeBase() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.GGSSchemeBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected org.ietf.jgss.GSSManager getManager() {
        // Байткод инструкций: 2
        // Вызовы методов: org.ietf.jgss.GSSManager.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected byte[] generateGSSToken(byte[] arg0, org.ietf.jgss.Oid arg1, java.lang.String arg2) throws org.ietf.jgss.GSSException {
        // Байткод инструкций: 45
        // Строковые константы: "HTTP@"
        // Вызовы методов: org.apache.http.impl.auth.GGSSchemeBase.getManager, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.ietf.jgss.GSSManager.createName
        // Доступ к полям: org.ietf.jgss.GSSName.NT_HOSTBASED_SERVICE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract byte[] generateToken(byte[] arg0, java.lang.String arg1) throws org.ietf.jgss.GSSException;

    public boolean isComplete() {
        // Байткод инструкций: 15
        // Доступ к полям: org.apache.http.impl.auth.GGSSchemeBase.state, org.apache.http.impl.auth.GGSSchemeBase$State.TOKEN_GENERATED, org.apache.http.impl.auth.GGSSchemeBase$State.FAILED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.auth.GGSSchemeBase.authenticate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 243
        // Строковые константы: "HTTP request", " authentication has not been i...", " authentication has failed" и еще 9
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.auth.GGSSchemeBase$State.ordinal, java.lang.StringBuilder.<init>, org.apache.http.impl.auth.GGSSchemeBase.getSchemeName, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.auth.GGSSchemeBase$1.$SwitchMap$org$apache$http$impl$auth$GGSSchemeBase$State, org.apache.http.impl.auth.GGSSchemeBase.state, org.apache.http.impl.auth.GGSSchemeBase.stripPort, org.apache.http.impl.auth.GGSSchemeBase.log, org.apache.http.impl.auth.GGSSchemeBase.token
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void parseChallenge(org.apache.http.util.CharArrayBuffer arg0, int arg1, int arg2) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 46
        // Строковые константы: "Received challenge '", "' from the auth server", "Authentication already attempt..."
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.substringTrimmed, org.apache.commons.logging.Log.isDebugEnabled, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.auth.GGSSchemeBase.log, org.apache.http.impl.auth.GGSSchemeBase.state, org.apache.http.impl.auth.GGSSchemeBase$State.UNINITIATED, org.apache.http.impl.auth.GGSSchemeBase.token, org.apache.http.impl.auth.GGSSchemeBase$State.CHALLENGE_RECEIVED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

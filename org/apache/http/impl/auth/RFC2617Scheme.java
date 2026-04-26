package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/RFC2617Scheme.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class RFC2617Scheme extends org.apache.http.impl.auth.AuthSchemeBase {

    // ========== ПОЛЯ ==========
    private final java.util.Map params;
    private final java.nio.charset.Charset credentialsCharset;

    // ========== МЕТОДЫ ==========

    public RFC2617Scheme(org.apache.http.auth.ChallengeState arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.http.impl.auth.AuthSchemeBase.<init>, java.util.HashMap.<init>
        // Доступ к полям: org.apache.http.impl.auth.RFC2617Scheme.params, org.apache.http.Consts.ASCII, org.apache.http.impl.auth.RFC2617Scheme.credentialsCharset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RFC2617Scheme(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.http.impl.auth.AuthSchemeBase.<init>, java.util.HashMap.<init>
        // Доступ к полям: org.apache.http.impl.auth.RFC2617Scheme.params, org.apache.http.Consts.ASCII, org.apache.http.impl.auth.RFC2617Scheme.credentialsCharset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RFC2617Scheme() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.RFC2617Scheme.<init>
        // Доступ к полям: org.apache.http.Consts.ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.charset.Charset getCredentialsCharset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.RFC2617Scheme.credentialsCharset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getCredentialsCharset(org.apache.http.HttpRequest arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "http.auth.credential-charset"
        // Вызовы методов: org.apache.http.HttpRequest.getParams, org.apache.http.params.HttpParams.getParameter, org.apache.http.impl.auth.RFC2617Scheme.getCredentialsCharset, java.nio.charset.Charset.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void parseChallenge(org.apache.http.util.CharArrayBuffer arg0, int arg1, int arg2) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 53
        // Строковые константы: "Authentication challenge is em..."
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.length, org.apache.http.message.ParserCursor.<init>, org.apache.http.message.HeaderValueParser.parseElements, org.apache.http.auth.MalformedChallengeException.<init>, java.util.Map.clear и другие...
        // Доступ к полям: org.apache.http.message.BasicHeaderValueParser.INSTANCE, org.apache.http.impl.auth.RFC2617Scheme.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.util.Map getParameters() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.RFC2617Scheme.params
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getParameter(java.lang.String arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.toLowerCase, java.util.Map.get
        // Доступ к полям: org.apache.http.impl.auth.RFC2617Scheme.params, java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRealm() {
        // Байткод инструкций: 4
        // Строковые константы: "realm"
        // Вызовы методов: org.apache.http.impl.auth.RFC2617Scheme.getParameter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

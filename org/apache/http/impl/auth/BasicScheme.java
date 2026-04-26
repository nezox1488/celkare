package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/BasicScheme.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class BasicScheme extends org.apache.http.impl.auth.RFC2617Scheme {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.codec.binary.Base64 base64codec;
    private boolean complete;

    // ========== МЕТОДЫ ==========

    public BasicScheme(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.http.impl.auth.RFC2617Scheme.<init>, org.apache.commons.codec.binary.Base64.<init>
        // Доступ к полям: org.apache.http.impl.auth.BasicScheme.base64codec, org.apache.http.impl.auth.BasicScheme.complete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicScheme(org.apache.http.auth.ChallengeState arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.auth.RFC2617Scheme.<init>, org.apache.commons.codec.binary.Base64.<init>
        // Доступ к полям: org.apache.http.impl.auth.BasicScheme.base64codec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public BasicScheme() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.BasicScheme.<init>
        // Доступ к полям: org.apache.http.Consts.ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getSchemeName() {
        // Байткод инструкций: 2
        // Строковые константы: "basic"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void processChallenge(org.apache.http.Header arg0) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.auth.RFC2617Scheme.processChallenge
        // Доступ к полям: org.apache.http.impl.auth.BasicScheme.complete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isComplete() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.BasicScheme.complete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isConnectionBased() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.protocol.BasicHttpContext.<init>, org.apache.http.impl.auth.BasicScheme.authenticate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 75
        // Строковые константы: "Credentials", "HTTP request", ":" и еще 4
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.StringBuilder.<init>, org.apache.http.auth.Credentials.getUserPrincipal, java.security.Principal.getName, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.http.impl.auth.BasicScheme.base64codec
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 71
        // Строковые константы: "Credentials", "charset", ":" и еще 4
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.StringBuilder.<init>, org.apache.http.auth.Credentials.getUserPrincipal, java.security.Principal.getName, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

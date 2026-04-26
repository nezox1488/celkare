package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/DigestScheme.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class DigestScheme extends org.apache.http.impl.auth.RFC2617Scheme {

    // ========== ПОЛЯ ==========
    private static final char[] HEXADECIMAL;
    private boolean complete;
    private static final int QOP_UNKNOWN = -1;
    private static final int QOP_MISSING = 0;
    private static final int QOP_AUTH_INT = 1;
    private static final int QOP_AUTH = 2;
    private java.lang.String lastNonce;
    private long nounceCount;
    private java.lang.String cnonce;
    private java.lang.String field226;
    private java.lang.String field108;

    // ========== МЕТОДЫ ==========

    public DigestScheme(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.auth.RFC2617Scheme.<init>
        // Доступ к полям: org.apache.http.impl.auth.DigestScheme.complete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DigestScheme(org.apache.http.auth.ChallengeState arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.RFC2617Scheme.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DigestScheme() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.impl.auth.DigestScheme.<init>
        // Доступ к полям: org.apache.http.Consts.ASCII
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void processChallenge(org.apache.http.Header arg0) throws org.apache.http.auth.MalformedChallengeException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.auth.RFC2617Scheme.processChallenge
        // Доступ к полям: org.apache.http.impl.auth.DigestScheme.complete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isComplete() {
        // Байткод инструкций: 14
        // Строковые константы: "stale", "true"
        // Вызовы методов: org.apache.http.impl.auth.DigestScheme.getParameter, java.lang.String.equalsIgnoreCase
        // Доступ к полям: org.apache.http.impl.auth.DigestScheme.complete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getSchemeName() {
        // Байткод инструкций: 2
        // Строковые константы: "digest"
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

    public void overrideParamter(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.impl.auth.DigestScheme.getParameters, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.http.protocol.BasicHttpContext.<init>, org.apache.http.impl.auth.DigestScheme.authenticate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 64
        // Строковые константы: "Credentials", "HTTP request", "realm" и еще 7
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.auth.DigestScheme.getParameter, org.apache.http.auth.AuthenticationException.<init>, org.apache.http.impl.auth.DigestScheme.getParameters, org.apache.http.HttpRequest.getRequestLine и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.security.MessageDigest createMessageDigest(java.lang.String arg0) throws org.apache.http.impl.auth.UnsupportedDigestAlgorithmException {
        // Байткод инструкций: 19
        // Строковые константы: "Unsupported algorithm in HTTP ..."
        // Вызовы методов: java.security.MessageDigest.getInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.http.impl.auth.UnsupportedDigestAlgorithmException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.http.Header createDigestHeader(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1) throws org.apache.http.auth.AuthenticationException {
        // Байткод инструкций: 663
        // Строковые константы: "uri", "realm", "nonce" и еще 40
        // Вызовы методов: org.apache.http.impl.auth.DigestScheme.getParameter, java.util.HashSet.<init>, java.util.StringTokenizer.<init>, java.util.StringTokenizer.hasMoreTokens, java.util.StringTokenizer.nextToken и другие...
        // Доступ к полям: java.util.Locale.US, org.apache.http.impl.auth.DigestScheme.lastNonce, org.apache.http.impl.auth.DigestScheme.nounceCount, org.apache.http.impl.auth.DigestScheme.cnonce, org.apache.http.impl.auth.DigestScheme.a1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getCnonce() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.DigestScheme.cnonce
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getA1() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.DigestScheme.a1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.String getA2() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.DigestScheme.a2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String encode(byte[] arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: java.lang.String.<init> и другие...
        // Доступ к полям: org.apache.http.impl.auth.DigestScheme.HEXADECIMAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String createCnonce() {
        // Байткод инструкций: 13
        // Вызовы методов: java.security.SecureRandom.<init>, java.security.SecureRandom.nextBytes, org.apache.http.impl.auth.DigestScheme.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: "DIGEST [complete=", ", nonce=", ", nc=" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.impl.auth.DigestScheme.complete, org.apache.http.impl.auth.DigestScheme.lastNonce, org.apache.http.impl.auth.DigestScheme.nounceCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

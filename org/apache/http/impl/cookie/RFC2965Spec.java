package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/RFC2965Spec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RFC2965Spec extends org.apache.http.impl.cookie.RFC2109Spec {

    // ========== МЕТОДЫ ==========

    public RFC2965Spec() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.cookie.RFC2965Spec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RFC2965Spec(java.lang.String[] arg0, boolean arg1) {
        // Байткод инструкций: 35
        // Строковые константы: "domain", "port", "commenturl" и еще 2
        // Вызовы методов: org.apache.http.impl.cookie.RFC2109Spec.<init>, org.apache.http.impl.cookie.RFC2965DomainAttributeHandler.<init>, org.apache.http.impl.cookie.RFC2965Spec.registerAttribHandler, org.apache.http.impl.cookie.RFC2965PortAttributeHandler.<init>, org.apache.http.impl.cookie.RFC2965CommentUrlAttributeHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List parse(org.apache.http.Header arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 38
        // Строковые константы: "Header", "Cookie origin", "Set-Cookie2" и еще 2
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.util.List parse(org.apache.http.HeaderElement[] arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.impl.cookie.RFC2965Spec.adjustEffectiveHost, org.apache.http.impl.cookie.RFC2965Spec.createCookies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List createCookies(org.apache.http.HeaderElement[] arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 143
        // Строковые константы: "Cookie name may not be empty"
        // Вызовы методов: java.util.ArrayList.<init>, org.apache.http.HeaderElement.getName, org.apache.http.HeaderElement.getValue, java.lang.String.length, org.apache.http.cookie.MalformedCookieException.<init> и другие...
        // Доступ к полям: java.util.Locale.ENGLISH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 14
        // Строковые константы: "Cookie", "Cookie origin"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.cookie.RFC2965Spec.adjustEffectiveHost, org.apache.http.impl.cookie.RFC2109Spec.validate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) {
        // Байткод инструкций: 14
        // Строковые константы: "Cookie", "Cookie origin"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.cookie.RFC2965Spec.adjustEffectiveHost, org.apache.http.impl.cookie.RFC2109Spec.match
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected void formatCookieAsVer(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.cookie.Cookie arg1, int arg2) {
        // Байткод инструкций: 59
        // Строковые константы: "port", "; $Port", "="" и еще 2
        // Вызовы методов: org.apache.http.impl.cookie.RFC2109Spec.formatCookieAsVer, org.apache.http.cookie.ClientCookie.getAttribute, org.apache.http.util.CharArrayBuffer.append, java.lang.String.trim, java.lang.String.length и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static org.apache.http.cookie.CookieOrigin adjustEffectiveHost(org.apache.http.cookie.CookieOrigin arg0) {
        // Байткод инструкций: 55
        // Строковые константы: ".local"
        // Вызовы методов: org.apache.http.cookie.CookieOrigin.getHost, java.lang.String.length, java.lang.String.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getVersion() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.Header getVersionHeader() {
        // Байткод инструкций: 24
        // Строковые константы: "Cookie2", ": ", "$Version="
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.<init>, org.apache.http.util.CharArrayBuffer.append, org.apache.http.impl.cookie.RFC2965Spec.getVersion, java.lang.Integer.toString, org.apache.http.message.BufferedHeader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "rfc2965"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

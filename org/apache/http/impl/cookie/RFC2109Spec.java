package org.apache.http.impl.cookie;

// Декомпилировано с демаппингом из: org/apache/http/impl/cookie/RFC2109Spec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RFC2109Spec extends org.apache.http.impl.cookie.CookieSpecBase {

    // ========== ПОЛЯ ==========
    private static final org.apache.http.cookie.CookiePathComparator PATH_COMPARATOR;
    private static final java.lang.String[] DATE_PATTERNS;
    private final java.lang.String[] datepatterns;
    private final boolean oneHeader;

    // ========== МЕТОДЫ ==========

    public RFC2109Spec(java.lang.String[] arg0, boolean arg1) {
        // Байткод инструкций: 63
        // Строковые константы: "version", "path", "domain" и еще 4
        // Вызовы методов: org.apache.http.impl.cookie.CookieSpecBase.<init>, [Ljava.lang.String;.clone, org.apache.http.impl.cookie.RFC2109VersionHandler.<init>, org.apache.http.impl.cookie.RFC2109Spec.registerAttribHandler, org.apache.http.impl.cookie.BasicPathHandler.<init> и другие...
        // Доступ к полям: org.apache.http.impl.cookie.RFC2109Spec.datepatterns, org.apache.http.impl.cookie.RFC2109Spec.DATE_PATTERNS, org.apache.http.impl.cookie.RFC2109Spec.oneHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public RFC2109Spec() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.cookie.RFC2109Spec.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List parse(org.apache.http.Header arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 37
        // Строковые константы: "Header", "Cookie origin", "Set-Cookie" и еще 2
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.Header.getName, java.lang.String.equalsIgnoreCase, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException {
        // Байткод инструкций: 33
        // Строковые константы: "Cookie", "Cookie name may not contain bl...", "$" и еще 1
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.cookie.Cookie.getName, java.lang.String.indexOf, org.apache.http.cookie.CookieRestrictionViolationException.<init>, java.lang.String.startsWith
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List formatCookies(java.util.List arg0) {
        // Байткод инструкций: 33
        // Строковые константы: "List of cookies"
        // Вызовы методов: org.apache.http.util.Args.notEmpty, java.util.List.size, java.util.ArrayList.<init>, java.util.Collections.sort, org.apache.http.impl.cookie.RFC2109Spec.doFormatOneHeader
        // Доступ к полям: org.apache.http.impl.cookie.RFC2109Spec.PATH_COMPARATOR, org.apache.http.impl.cookie.RFC2109Spec.oneHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List doFormatOneHeader(java.util.List arg0) {
        // Байткод инструкций: 81
        // Строковые константы: "Cookie", ": ", "$Version=" и еще 1
        // Числовые константы: 2147483647
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.http.cookie.Cookie.getVersion, java.util.List.size и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.util.List doFormatManyHeaders(java.util.List arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "Cookie: ", "$Version=", "; "
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void formatParamAsVer(org.apache.http.util.CharArrayBuffer arg0, java.lang.String arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 26
        // Строковые константы: "="
        // Вызовы методов: org.apache.http.util.CharArrayBuffer.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void formatCookieAsVer(org.apache.http.util.CharArrayBuffer arg0, org.apache.http.cookie.Cookie arg1, int arg2) {
        // Байткод инструкций: 53
        // Строковые константы: "path", "; ", "$Path" и еще 3
        // Вызовы методов: org.apache.http.cookie.Cookie.getName, org.apache.http.cookie.Cookie.getValue, org.apache.http.impl.cookie.RFC2109Spec.formatParamAsVer, org.apache.http.cookie.Cookie.getPath, org.apache.http.cookie.ClientCookie.containsAttribute и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getVersion() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.Header getVersionHeader() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "rfc2109"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

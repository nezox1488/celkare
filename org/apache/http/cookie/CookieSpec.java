package org.apache.http.cookie;

// Декомпилировано с демаппингом из: org/apache/http/cookie/CookieSpec.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface CookieSpec {

    // ========== МЕТОДЫ ==========

    public abstract int getVersion();

    public abstract java.util.List parse(org.apache.http.Header arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException;

    public abstract void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException;

    public abstract boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1);

    public abstract java.util.List formatCookies(java.util.List arg0);

    public abstract org.apache.http.Header getVersionHeader();

}

package org.apache.http.cookie;

// Декомпилировано с демаппингом из: org/apache/http/cookie/CookieAttributeHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface CookieAttributeHandler {

    // ========== МЕТОДЫ ==========

    public abstract void parse(org.apache.http.cookie.SetCookie arg0, java.lang.String arg1) throws org.apache.http.cookie.MalformedCookieException;

    public abstract void validate(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1) throws org.apache.http.cookie.MalformedCookieException;

    public abstract boolean match(org.apache.http.cookie.Cookie arg0, org.apache.http.cookie.CookieOrigin arg1);

}

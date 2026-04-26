package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/CookieStore.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface CookieStore {

    // ========== МЕТОДЫ ==========

    public abstract void addCookie(org.apache.http.cookie.Cookie arg0);

    public abstract java.util.List getCookies();

    public abstract boolean clearExpired(java.util.Date arg0);

    public abstract void clear();

}

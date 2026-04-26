package org.apache.http.cookie;

// Декомпилировано с демаппингом из: org/apache/http/cookie/ClientCookie.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ClientCookie implements org.apache.http.cookie.Cookie {

    // ========== ПОЛЯ ==========
    public static final java.lang.String VERSION_ATTR = "version";
    public static final java.lang.String PATH_ATTR = "path";
    public static final java.lang.String DOMAIN_ATTR = "domain";
    public static final java.lang.String MAX_AGE_ATTR = "max-age";
    public static final java.lang.String SECURE_ATTR = "secure";
    public static final java.lang.String COMMENT_ATTR = "comment";
    public static final java.lang.String EXPIRES_ATTR = "expires";
    public static final java.lang.String PORT_ATTR = "port";
    public static final java.lang.String COMMENTURL_ATTR = "commenturl";
    public static final java.lang.String DISCARD_ATTR = "discard";

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getAttribute(java.lang.String arg0);

    public abstract boolean containsAttribute(java.lang.String arg0);

}

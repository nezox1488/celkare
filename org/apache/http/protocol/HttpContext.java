package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/HttpContext.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpContext {

    // ========== ПОЛЯ ==========
    public static final java.lang.String RESERVED_PREFIX = "http.";

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object getAttribute(java.lang.String arg0);

    public abstract void setAttribute(java.lang.String arg0, java.lang.Object arg1);

    public abstract java.lang.Object removeAttribute(java.lang.String arg0);

}

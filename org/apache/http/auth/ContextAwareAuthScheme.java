package org.apache.http.auth;

// Декомпилировано с демаппингом из: org/apache/http/auth/ContextAwareAuthScheme.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface ContextAwareAuthScheme implements org.apache.http.auth.AuthScheme {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.auth.AuthenticationException;

}

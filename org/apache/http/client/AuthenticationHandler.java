package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/AuthenticationHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface AuthenticationHandler {

    // ========== МЕТОДЫ ==========

    public abstract boolean isAuthenticationRequested(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1);

    public abstract java.util.Map getChallenges(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.auth.MalformedChallengeException;

    public abstract org.apache.http.auth.AuthScheme selectScheme(java.util.Map arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.auth.AuthenticationException;

}

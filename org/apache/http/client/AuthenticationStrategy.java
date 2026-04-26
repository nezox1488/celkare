package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/AuthenticationStrategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface AuthenticationStrategy {

    // ========== МЕТОДЫ ==========

    public abstract boolean isAuthenticationRequested(org.apache.http.HttpHost arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2);

    public abstract java.util.Map getChallenges(org.apache.http.HttpHost arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.auth.MalformedChallengeException;

    public abstract java.util.Queue select(java.util.Map arg0, org.apache.http.HttpHost arg1, org.apache.http.HttpResponse arg2, org.apache.http.protocol.HttpContext arg3) throws org.apache.http.auth.MalformedChallengeException;

    public abstract void authSucceeded(org.apache.http.HttpHost arg0, org.apache.http.auth.AuthScheme arg1, org.apache.http.protocol.HttpContext arg2);

    public abstract void authFailed(org.apache.http.HttpHost arg0, org.apache.http.auth.AuthScheme arg1, org.apache.http.protocol.HttpContext arg2);

}

package org.apache.http.auth;

// Декомпилировано с демаппингом из: org/apache/http/auth/AuthScheme.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface AuthScheme {

    // ========== МЕТОДЫ ==========

    public abstract void processChallenge(org.apache.http.Header arg0) throws org.apache.http.auth.MalformedChallengeException;

    public abstract java.lang.String getSchemeName();

    public abstract java.lang.String getParameter(java.lang.String arg0);

    public abstract java.lang.String getRealm();

    public abstract boolean isConnectionBased();

    public abstract boolean isComplete();

    public abstract org.apache.http.Header authenticate(org.apache.http.auth.Credentials arg0, org.apache.http.HttpRequest arg1) throws org.apache.http.auth.AuthenticationException;

}

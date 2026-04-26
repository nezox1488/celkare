package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/CredentialsProvider.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface CredentialsProvider {

    // ========== МЕТОДЫ ==========

    public abstract void setCredentials(org.apache.http.auth.AuthScope arg0, org.apache.http.auth.Credentials arg1);

    public abstract org.apache.http.auth.Credentials getCredentials(org.apache.http.auth.AuthScope arg0);

    public abstract void clear();

}

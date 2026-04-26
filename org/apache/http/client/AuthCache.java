package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/AuthCache.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface AuthCache {

    // ========== МЕТОДЫ ==========

    public abstract void put(org.apache.http.HttpHost arg0, org.apache.http.auth.AuthScheme arg1);

    public abstract org.apache.http.auth.AuthScheme get(org.apache.http.HttpHost arg0);

    public abstract void remove(org.apache.http.HttpHost arg0);

    public abstract void clear();

}

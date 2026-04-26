package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/HttpRequestInterceptorList.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpRequestInterceptorList {

    // ========== МЕТОДЫ ==========

    public abstract void addRequestInterceptor(org.apache.http.HttpRequestInterceptor arg0);

    public abstract void addRequestInterceptor(org.apache.http.HttpRequestInterceptor arg0, int arg1);

    public abstract int getRequestInterceptorCount();

    public abstract org.apache.http.HttpRequestInterceptor getRequestInterceptor(int arg0);

    public abstract void clearRequestInterceptors();

    public abstract void removeRequestInterceptorByClass(java.lang.Class arg0);

    public abstract void setInterceptors(java.util.List arg0);

}

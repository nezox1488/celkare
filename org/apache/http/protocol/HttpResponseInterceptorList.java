package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/HttpResponseInterceptorList.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpResponseInterceptorList {

    // ========== МЕТОДЫ ==========

    public abstract void addResponseInterceptor(org.apache.http.HttpResponseInterceptor arg0);

    public abstract void addResponseInterceptor(org.apache.http.HttpResponseInterceptor arg0, int arg1);

    public abstract int getResponseInterceptorCount();

    public abstract org.apache.http.HttpResponseInterceptor getResponseInterceptor(int arg0);

    public abstract void clearResponseInterceptors();

    public abstract void removeResponseInterceptorByClass(java.lang.Class arg0);

    public abstract void setInterceptors(java.util.List arg0);

}

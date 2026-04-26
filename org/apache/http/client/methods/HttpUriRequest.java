package org.apache.http.client.methods;

// Декомпилировано с демаппингом из: org/apache/http/client/methods/HttpUriRequest.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpUriRequest implements org.apache.http.HttpRequest {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getMethod();

    public abstract java.net.URI getURI();

    public abstract void abort() throws java.lang.UnsupportedOperationException;

    public abstract boolean isAborted();

}

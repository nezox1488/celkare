package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpRequestFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpRequestFactory {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.HttpRequest newHttpRequest(org.apache.http.RequestLine arg0) throws org.apache.http.MethodNotSupportedException;

    public abstract org.apache.http.HttpRequest newHttpRequest(java.lang.String arg0, java.lang.String arg1) throws org.apache.http.MethodNotSupportedException;

}

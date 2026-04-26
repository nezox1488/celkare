package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpResponseFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpResponseFactory {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.HttpResponse newHttpResponse(org.apache.http.ProtocolVersion arg0, int arg1, org.apache.http.protocol.HttpContext arg2);

    public abstract org.apache.http.HttpResponse newHttpResponse(org.apache.http.StatusLine arg0, org.apache.http.protocol.HttpContext arg1);

}

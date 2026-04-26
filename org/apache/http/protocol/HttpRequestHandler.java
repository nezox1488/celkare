package org.apache.http.protocol;

// Декомпилировано с демаппингом из: org/apache/http/protocol/HttpRequestHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpRequestHandler {

    // ========== МЕТОДЫ ==========

    public abstract void handle(org.apache.http.HttpRequest arg0, org.apache.http.HttpResponse arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException, java.io.IOException;

}

package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/RequestDirector.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface RequestDirector {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.HttpResponse execute(org.apache.http.HttpHost arg0, org.apache.http.HttpRequest arg1, org.apache.http.protocol.HttpContext arg2) throws org.apache.http.HttpException, java.io.IOException;

}

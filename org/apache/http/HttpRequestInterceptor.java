package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpRequestInterceptor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpRequestInterceptor {

    // ========== МЕТОДЫ ==========

    public abstract void process(org.apache.http.HttpRequest arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException;

}

package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpResponseInterceptor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpResponseInterceptor {

    // ========== МЕТОДЫ ==========

    public abstract void process(org.apache.http.HttpResponse arg0, org.apache.http.protocol.HttpContext arg1) throws org.apache.http.HttpException, java.io.IOException;

}

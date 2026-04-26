package org.apache.http.client;

// Декомпилировано с демаппингом из: org/apache/http/client/HttpRequestRetryHandler.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpRequestRetryHandler {

    // ========== МЕТОДЫ ==========

    public abstract boolean retryRequest(java.io.IOException arg0, int arg1, org.apache.http.protocol.HttpContext arg2);

}

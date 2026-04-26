package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpConnectionFactory.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpConnectionFactory {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.HttpConnection createConnection(java.net.Socket arg0) throws java.io.IOException;

}

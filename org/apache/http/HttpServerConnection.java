package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/HttpServerConnection.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract interface HttpServerConnection implements org.apache.http.HttpConnection {

    // ========== МЕТОДЫ ==========

    public abstract org.apache.http.HttpRequest receiveRequestHeader() throws org.apache.http.HttpException, java.io.IOException;

    public abstract void receiveRequestEntity(org.apache.http.HttpEntityEnclosingRequest arg0) throws org.apache.http.HttpException, java.io.IOException;

    public abstract void sendResponseHeader(org.apache.http.HttpResponse arg0) throws org.apache.http.HttpException, java.io.IOException;

    public abstract void sendResponseEntity(org.apache.http.HttpResponse arg0) throws org.apache.http.HttpException, java.io.IOException;

    public abstract void flush() throws java.io.IOException;

}
